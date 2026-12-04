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
 * Smoke test parametrizado de los 11 controladores CRUD.
 *
 * Cada invocacion crea su propio recurso con un marcador unico, ejecuta el ciclo
 * POST -> GET lista -> GET id -> exists -> PUT -> DELETE y comprueba los codigos
 * HTTP y, cuando el dominio lo permite, el contenido persistido.
 *
 * Limitacion conocida: {@code AsignacionProyecto} solo persiste FKs escalares
 * (persona_id / proyecto_id) y el {@code DomainMapper} las deja a null porque el
 * dominio no modela esos ids. Por tanto no hay ningun campo propio cuyo contenido
 * pueda verificarse tras un GET; para ese recurso se comprueban unicamente los
 * codigos HTTP y la existencia del registro.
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
                        // frameworksInstalados es @Transient en la entidad: no se comprueba tras el GET.
                        marca -> Map.<String, Object>of("sistemaOperativo", "Windows",
                                "versionSO", "11 " + marca, "ip", "10.0.0.8"),
                        true),

                new Recurso("/api/frameworks-instalados",
                        marca -> Map.<String, Object>of("nombre", "Framework " + marca, "version", "1.0"),
                        marca -> Map.<String, Object>of("nombre", "Framework UPD " + marca, "version", "2.0"),
                        true),

                new Recurso("/api/personas",
                        marca -> Map.<String, Object>of("nombre", "Persona " + marca),
                        marca -> Map.<String, Object>of("nombre", "Persona UPD " + marca),
                        true),

                new Recurso("/api/accesos-sistema",
                        marca -> Map.<String, Object>of("sistema", "SMAX " + marca,
                                "grupoFuncional", "Desarrollo"),
                        marca -> Map.<String, Object>of("sistema", "LDAP " + marca,
                                "grupoFuncional", "Operaciones"),
                        true),

                new Recurso("/api/asignaciones-proyecto",
                        marca -> Map.<String, Object>of(
                                "persona", Map.of("nombre", "Persona " + marca),
                                "proyecto", Map.of("nombre", "Proyecto " + marca)),
                        marca -> Map.<String, Object>of(
                                "persona", Map.of("nombre", "Persona UPD " + marca),
                                "proyecto", Map.of("nombre", "Proyecto UPD " + marca)),
                        false),

                new Recurso("/api/proyectos",
                        marca -> Map.<String, Object>of("nombre", "Proyecto " + marca),
                        marca -> Map.<String, Object>of("nombre", "Proyecto UPD " + marca),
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
    @DisplayName("Ciclo CRUD completo para los 11 controladores")
    void cicloCrudDeTodosLosControladores(Recurso recurso) throws Exception {
        String marca = UUID.randomUUID().toString().substring(0, 8);

        // POST -> 201 + Location; el cuerpo de respuesta es el id generado.
        MvcResult creacion = mockMvc.perform(post(recurso.path())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                recurso.cuerpoCreacion().apply(marca))))
                .andExpect(status().isCreated())
                .andExpect(header().exists(HttpHeaders.LOCATION))
                .andReturn();

        long id = objectMapper.readTree(creacion.getResponse().getContentAsString()).asLong();
        assertTrue(id > 0, () -> "El POST a " + recurso.path() + " debe devolver un id positivo");

        // GET listado -> 200 y, cuando es verificable, el elemento con su marcador.
        MvcResult listado = mockMvc.perform(get(recurso.path()))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode jsonListado = objectMapper.readTree(listado.getResponse().getContentAsString());
        assertTrue(jsonListado.isArray(), "El listado de " + recurso.path() + " debe ser un array");
        if (recurso.verificarContenido()) {
            assertTrue(jsonListado.toString().contains(marca),
                    () -> "El listado de " + recurso.path() + " debe contener el recurso creado (" + marca + ")");
        }

        // GET /{id} -> 200.
        MvcResult lectura = mockMvc.perform(get(recurso.path() + "/" + id))
                .andExpect(status().isOk())
                .andReturn();
        if (recurso.verificarContenido()) {
            assertTrue(lectura.getResponse().getContentAsString().contains(marca),
                    () -> "El GET de " + recurso.path() + " debe devolver el recurso creado");
        }

        // GET /{id}/exists -> true.
        mockMvc.perform(get(recurso.path() + "/" + id + "/exists"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));

        // PUT -> 204 y el contenido actualizado se lee de nuevo.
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

        // DELETE -> 204, exists -> false y GET -> 404.
        mockMvc.perform(delete(recurso.path() + "/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get(recurso.path() + "/" + id + "/exists"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));

        mockMvc.perform(get(recurso.path() + "/" + id))
                .andExpect(status().isNotFound());
    }
}
