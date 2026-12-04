package es.jccm.sescam.silvia.infraestructure.web.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Smoke test parametrizado de los recursos CRUD que no necesitan relaciones.
 *
 * Los recursos con claves foraneas obligatorias (framework, persona, acceso,
 * asignacion y proyecto) se cubren en {@link RelacionesControllerIntegrationTest}.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ControllersSmokeIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private record Recurso(String path,
                           Function<String, Map<String, Object>> cuerpoCreacion,
                           Function<String, Map<String, Object>> cuerpoActualizacion,
                           boolean verificarContenido) {
    }

    /** Cuerpos construidos con los nombres de campo reales de cada clase de dominio. */
    static Stream<Recurso> recursos() {
        return Stream.of(
                new Recurso("/api/empresas",
                        marca -> Map.<String, Object>of("nombre", "Empresa " + marca),
                        marca -> Map.<String, Object>of("nombre", "Empresa UPD " + marca),
                        true),

                new Recurso("/api/puestos-trabajo",
                        marca -> {
                            Map<String, Object> cuerpo = new LinkedHashMap<>();
                            cuerpo.put("sistemaOperativo", "Linux");
                            cuerpo.put("versionSO", "Ubuntu " + marca);
                            cuerpo.put("frameworksInstalados",
                                    List.of(Map.of("nombre", "Spring", "version", "6")));
                            cuerpo.put("ip", "10.0.0.7");
                            return cuerpo;
                        },
                        marca -> {
                            Map<String, Object> cuerpo = new LinkedHashMap<>();
                            cuerpo.put("sistemaOperativo", "Windows");
                            cuerpo.put("versionSO", "11 " + marca);
                            cuerpo.put("frameworksInstalados", List.of());
                            cuerpo.put("ip", "10.0.0.8");
                            return cuerpo;
                        },
                        true),

                new Recurso("/api/conocimientos-negocio",
                        marca -> Map.<String, Object>of("urlTaiga", "https://taiga/" + marca,
                                "urlAtispedia", "https://atispedia/" + marca,
                                "gestoresDocumentales", List.of("Gestor " + marca)),
                        marca -> Map.<String, Object>of("urlTaiga", "https://taiga/upd/" + marca,
                                "urlAtispedia", "https://atispedia/upd/" + marca,
                                "gestoresDocumentales", List.of("Gestor UPD " + marca)),
                        true),

                new Recurso("/api/conocimientos-tecnico",
                        marca -> Map.<String, Object>of("lenguajes", List.of("Java " + marca),
                                "frameworks", List.of("Spring"), "baseDatos", "PostgreSQL"),
                        marca -> Map.<String, Object>of("lenguajes", List.of("Kotlin " + marca),
                                "frameworks", List.of("Quarkus"), "baseDatos", "MySQL"),
                        true),

                new Recurso("/api/necesidades-acceso",
                        marca -> Map.<String, Object>of("accesos", List.of("VPN " + marca),
                                "gruposFuncionales", List.of("Desarrollo")),
                        marca -> Map.<String, Object>of("accesos", List.of("LDAP " + marca),
                                "gruposFuncionales", List.of("Operaciones")),
                        true),

                new Recurso("/api/necesidades-herramientas",
                        marca -> Map.<String, Object>of("ide", "IntelliJ " + marca,
                                "gestorProyecto", "GitLab", "configuracionMaven", "Maven",
                                "visorBaseDatos", "DBeaver"),
                        marca -> Map.<String, Object>of("ide", "Eclipse " + marca,
                                "gestorProyecto", "GitHub", "configuracionMaven", "Gradle",
                                "visorBaseDatos", "pgAdmin"),
                        true)
        );
    }

    @ParameterizedTest(name = "CRUD HTTP de {0}")
    @MethodSource("recursos")
    @DisplayName("Ciclo CRUD completo para los recursos sin relaciones obligatorias")
    void cicloCrudDeTodosLosControladores(Recurso recurso) throws Exception {
        String marca = UUID.randomUUID().toString().substring(0, 8);

        MvcResult creacion = mockMvc.perform(post(recurso.path())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                recurso.cuerpoCreacion().apply(marca))))
                .andExpect(status().isCreated())
                .andExpect(header().exists(HttpHeaders.LOCATION))
                .andReturn();

        long id = objectMapper.readTree(creacion.getResponse().getContentAsString()).asLong();
        assertTrue(id > 0, () -> "El POST a " + recurso.path() + " debe devolver un id positivo");

        MvcResult listado = mockMvc.perform(get(recurso.path()))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode jsonListado = objectMapper.readTree(listado.getResponse().getContentAsString());
        assertTrue(jsonListado.isArray(), "El listado de " + recurso.path() + " debe ser un array");
        if (recurso.verificarContenido()) {
            assertTrue(jsonListado.toString().contains(marca),
                    () -> "El listado de " + recurso.path() + " debe contener el recurso creado (" + marca + ")");
        }

        MvcResult lectura = mockMvc.perform(get(recurso.path() + "/" + id))
                .andExpect(status().isOk())
                .andReturn();
        if (recurso.verificarContenido()) {
            assertTrue(lectura.getResponse().getContentAsString().contains(marca),
                    () -> "El GET de " + recurso.path() + " debe devolver el recurso creado");
        }

        mockMvc.perform(get(recurso.path() + "/" + id + "/exists"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));

        Map<String, Object> cuerpoActualizado = recurso.cuerpoActualizacion().apply(marca);
        mockMvc.perform(put(recurso.path() + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuerpoActualizado)))
                .andExpect(status().isNoContent());

        MvcResult trasActualizar = mockMvc.perform(get(recurso.path() + "/" + id))
                .andExpect(status().isOk())
                .andReturn();
        if (recurso.verificarContenido()) {
            JsonNode jsonActualizado = objectMapper.readTree(
                    trasActualizar.getResponse().getContentAsString());
            cuerpoActualizado.forEach((campo, valor) -> {
                JsonNode nodo = jsonActualizado.get(campo);
                assertNotNull(nodo, () -> "Falta el campo " + campo + " en " + recurso.path());
                assertEquals(objectMapper.valueToTree(valor), nodo,
                        () -> "El campo " + campo + " no se actualizo en " + recurso.path());
            });
        }

        mockMvc.perform(delete(recurso.path() + "/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get(recurso.path() + "/" + id + "/exists"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));

        mockMvc.perform(get(recurso.path() + "/" + id))
                .andExpect(status().isNotFound());
    }
}
