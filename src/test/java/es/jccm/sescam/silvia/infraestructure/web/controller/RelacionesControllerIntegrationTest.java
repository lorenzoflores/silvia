package es.jccm.sescam.silvia.infraestructure.web.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Verifica que las relaciones obligatorias se persisten, se devuelven y que
 * las peticiones incompletas se rechazan con 400 en lugar de provocar un 500.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class RelacionesControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @DisplayName("Persona persiste empresa y puesto de trabajo y los devuelve")
    void personaPersisteEmpresaYPuesto() throws Exception {
        String marca = marca();
        long empresaId = crearEmpresa("Empresa " + marca);
        long puestoId = crearPuesto("SO " + marca);

        long personaId = postCrear("/api/personas", Map.of(
                "nombre", "Persona " + marca,
                "empresa", Map.of("id", empresaId),
                "puestoTrabajo", Map.of("id", puestoId)));

        JsonNode persona = getJson("/api/personas/" + personaId);
        assertEquals(empresaId, persona.get("empresa").get("id").asLong());
        assertEquals(puestoId, persona.get("puestoTrabajo").get("id").asLong());
        assertEquals(empresaId, jdbcLong("select empresa_id from persona where id = ?", personaId));
        assertEquals(puestoId, jdbcLong("select puesto_trabajo_id from persona where id = ?", personaId));
    }

    @Test
    @DisplayName("Framework instalado persiste su puesto y no devuelve 500")
    void frameworkPersistePuesto() throws Exception {
        long puestoId = crearPuesto("SO framework " + marca());

        long frameworkId = postCrear("/api/frameworks-instalados", Map.of(
                "nombre", "Spring",
                "version", "6.2",
                "puestoTrabajo", Map.of("id", puestoId)));

        JsonNode framework = getJson("/api/frameworks-instalados/" + frameworkId);
        assertEquals(puestoId, framework.get("puestoTrabajo").get("id").asLong());
        assertEquals(puestoId,
                jdbcLong("select puesto_trabajo_id from framework_instalado where id = ?", frameworkId));
    }

    @Test
    @DisplayName("Acceso al sistema persiste su persona")
    void accesoPersistePersona() throws Exception {
        long personaId = crearPersona("Persona acceso " + marca());

        long accesoId = postCrear("/api/accesos-sistema", Map.of(
                "sistema", "SMAX",
                "grupoFuncional", "Desarrollo",
                "persona", Map.of("id", personaId)));

        JsonNode acceso = getJson("/api/accesos-sistema/" + accesoId);
        assertEquals(personaId, acceso.get("persona").get("id").asLong());
        assertEquals(personaId,
                jdbcLong("select persona_id from acceso_sistema where id = ?", accesoId));
    }

    @Test
    @DisplayName("Proyecto persiste sus cuatro relaciones obligatorias")
    void proyectoPersisteSusCuatroRelaciones() throws Exception {
        String marca = marca();
        long negocioId = crearConocimientoNegocio("negocio " + marca);
        long tecnicoId = crearConocimientoTecnico("tecnico " + marca);
        long accesoId = crearNecesidadesAcceso("acceso " + marca);
        long herramientasId = crearNecesidadesHerramientas("herramientas " + marca);

        long proyectoId = postCrear("/api/proyectos", Map.of(
                "nombre", "Proyecto " + marca,
                "conocimientoNegocio", Map.of("id", negocioId),
                "conocimientoTecnico", Map.of("id", tecnicoId),
                "necesidadesAcceso", Map.of("id", accesoId),
                "necesidadesHerramientas", Map.of("id", herramientasId)));

        JsonNode proyecto = getJson("/api/proyectos/" + proyectoId);
        assertEquals(negocioId, proyecto.get("conocimientoNegocio").get("id").asLong());
        assertEquals(tecnicoId, proyecto.get("conocimientoTecnico").get("id").asLong());
        assertEquals(accesoId, proyecto.get("necesidadesAcceso").get("id").asLong());
        assertEquals(herramientasId, proyecto.get("necesidadesHerramientas").get("id").asLong());
        assertEquals(negocioId,
                jdbcLong("select conocimiento_negocio_id from proyecto where id = ?", proyectoId));
        assertEquals(tecnicoId,
                jdbcLong("select conocimiento_tecnico_id from proyecto where id = ?", proyectoId));
        assertEquals(accesoId,
                jdbcLong("select necesidades_acceso_id from proyecto where id = ?", proyectoId));
        assertEquals(herramientasId,
                jdbcLong("select necesidades_herramientas_id from proyecto where id = ?", proyectoId));
    }

    @Test
    @DisplayName("Asignacion persiste persona y proyecto y no devuelve 500")
    void asignacionPersistePersonaYProyecto() throws Exception {
        String marca = marca();
        long personaId = crearPersona("Persona asignacion " + marca);
        long proyectoId = crearProyecto("Proyecto asignacion " + marca);

        long asignacionId = postCrear("/api/asignaciones-proyecto", Map.of(
                "persona", Map.of("id", personaId),
                "proyecto", Map.of("id", proyectoId)));

        JsonNode asignacion = getJson("/api/asignaciones-proyecto/" + asignacionId);
        assertEquals(personaId, asignacion.get("persona").get("id").asLong());
        assertEquals(proyectoId, asignacion.get("proyecto").get("id").asLong());
        assertEquals(personaId,
                jdbcLong("select persona_id from asignacion_proyecto where id = ?", asignacionId));
        assertEquals(proyectoId,
                jdbcLong("select proyecto_id from asignacion_proyecto where id = ?", asignacionId));
    }

    @Test
    @DisplayName("Los cuerpos incompletos o invalidos devuelven 400")
    void validacionDevuelve400() throws Exception {
        mockMvc.perform(post("/api/empresas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validacion fallida"));

        mockMvc.perform(post("/api/personas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("nombre", "Sin relaciones"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validacion fallida"));

        mockMvc.perform(post("/api/frameworks-instalados")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "nombre", "Sin puesto", "version", "1.0"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validacion fallida"));

        mockMvc.perform(post("/api/accesos-sistema")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "sistema", "SMAX", "grupoFuncional", "Desarrollo"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validacion fallida"));

        mockMvc.perform(post("/api/asignaciones-proyecto")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "persona", Map.of("id", 1)))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validacion fallida"));

        mockMvc.perform(post("/api/proyectos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("nombre", "Sin relaciones"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validacion fallida"));

        mockMvc.perform(post("/api/empresas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{no-es-json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Solicitud invalida"));

        mockMvc.perform(get("/api/empresas/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Solicitud invalida"));
    }

    @Test
    @DisplayName("Actualizar un id inexistente devuelve 404 y no 500")
    void actualizarInexistenteDevuelve404() throws Exception {
        mockMvc.perform(put("/api/empresas/9999999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("nombre", "No existe"))))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("No encontrado"));
    }

    @Test
    @DisplayName("Las relaciones con ids inexistentes devuelven 400")
    void relacionesInexistentesDevuelven400() throws Exception {
        mockMvc.perform(post("/api/frameworks-instalados")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "nombre", "Spring", "version", "6",
                                "puestoTrabajo", Map.of("id", 9_999_999L)))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Solicitud invalida"));

        mockMvc.perform(post("/api/accesos-sistema")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "sistema", "SMAX", "grupoFuncional", "Desarrollo",
                                "persona", Map.of("id", 9_999_999L)))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Solicitud invalida"));

        mockMvc.perform(post("/api/asignaciones-proyecto")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "persona", Map.of("id", 9_999_999L),
                                "proyecto", Map.of("id", 9_999_999L)))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Solicitud invalida"));
    }

    private long crearEmpresa(String nombre) throws Exception {
        return postCrear("/api/empresas", Map.of("nombre", nombre));
    }

    private long crearPuesto(String versionSO) throws Exception {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put("sistemaOperativo", "Linux");
        cuerpo.put("versionSO", versionSO);
        cuerpo.put("frameworksInstalados", List.of());
        cuerpo.put("ip", "10.0.0.10");
        return postCrear("/api/puestos-trabajo", cuerpo);
    }

    private long crearPersona(String nombre) throws Exception {
        long empresaId = crearEmpresa("Empresa " + nombre);
        long puestoId = crearPuesto("SO " + nombre);
        return postCrear("/api/personas", Map.of(
                "nombre", nombre,
                "empresa", Map.of("id", empresaId),
                "puestoTrabajo", Map.of("id", puestoId)));
    }

    private long crearConocimientoNegocio(String marca) throws Exception {
        return postCrear("/api/conocimientos-negocio", Map.of(
                "urlTaiga", "https://taiga/" + marca,
                "urlAtispedia", "https://atispedia/" + marca,
                "gestoresDocumentales", List.of("Gestor " + marca)));
    }

    private long crearConocimientoTecnico(String marca) throws Exception {
        return postCrear("/api/conocimientos-tecnico", Map.of(
                "lenguajes", List.of("Java " + marca),
                "frameworks", List.of("Spring"),
                "baseDatos", "PostgreSQL"));
    }

    private long crearNecesidadesAcceso(String marca) throws Exception {
        return postCrear("/api/necesidades-acceso", Map.of(
                "accesos", List.of("VPN " + marca),
                "gruposFuncionales", List.of("Desarrollo")));
    }

    private long crearNecesidadesHerramientas(String marca) throws Exception {
        return postCrear("/api/necesidades-herramientas", Map.of(
                "ide", "IntelliJ " + marca,
                "gestorProyecto", "GitLab",
                "configuracionMaven", "Maven",
                "visorBaseDatos", "DBeaver"));
    }

    private long crearProyecto(String nombre) throws Exception {
        String marca = marca();
        long negocioId = crearConocimientoNegocio("negocio " + marca);
        long tecnicoId = crearConocimientoTecnico("tecnico " + marca);
        long accesoId = crearNecesidadesAcceso("acceso " + marca);
        long herramientasId = crearNecesidadesHerramientas("herramientas " + marca);
        return postCrear("/api/proyectos", Map.of(
                "nombre", nombre,
                "conocimientoNegocio", Map.of("id", negocioId),
                "conocimientoTecnico", Map.of("id", tecnicoId),
                "necesidadesAcceso", Map.of("id", accesoId),
                "necesidadesHerramientas", Map.of("id", herramientasId)));
    }

    private long postCrear(String path, Map<String, Object> cuerpo) throws Exception {
        MvcResult resultado = mockMvc.perform(post(path)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuerpo)))
                .andExpect(status().isCreated())
                .andReturn();
        long id = objectMapper.readTree(resultado.getResponse().getContentAsString()).asLong();
        assertNotNull(resultado.getResponse().getHeader("Location"));
        return id;
    }

    private JsonNode getJson(String path) throws Exception {
        MvcResult resultado = mockMvc.perform(get(path))
                .andExpect(status().isOk())
                .andReturn();
        return objectMapper.readTree(resultado.getResponse().getContentAsString());
    }

    private long jdbcLong(String sql, long id) {
        Long valor = jdbcTemplate.queryForObject(sql, Long.class, id);
        return valor == null ? -1L : valor;
    }

    private String marca() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
