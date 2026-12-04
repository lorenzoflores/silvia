package es.jccm.sescam.silvia.infraestructure.web.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataEmpresaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
 * Integracion HTTP -> application -> JPA -> H2 para el recurso de empresas.
 * El cuerpo JSON se construye con los campos reales de {@code domain.empresa.Empresa}
 * (unico campo: {@code nombre}).
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EmpresaControllerIntegrationTest {

    private static final long ID_INEXISTENTE = 9_999_999L;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    /** Repositorio JPA real: permite comprobar lo efectivamente persistido en H2. */
    @Autowired
    private SpringDataEmpresaRepository empresaRepository;

    @Test
    @DisplayName("POST -> GET list -> GET id -> exists -> PUT -> DELETE sobre /api/empresas")
    void crudCompletoDeEmpresas() throws Exception {
        String nombreInicial = "Empresa IT " + System.nanoTime();
        String nombreActualizado = "Empresa UPDATED " + System.nanoTime();

        // 1. POST: 201 + cabecera Location. El controlador devuelve el id generado como cuerpo.
        MvcResult creacion = mockMvc.perform(post("/api/empresas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("nombre", nombreInicial))))
                .andExpect(status().isCreated())
                .andExpect(header().exists(HttpHeaders.LOCATION))
                .andReturn();

        long id = objectMapper.readTree(creacion.getResponse().getContentAsString()).asLong();
        assertTrue(id > 0, "El POST debe devolver un id positivo");
        String location = creacion.getResponse().getHeader(HttpHeaders.LOCATION);
        assertNotNull(location);
        assertTrue(location.endsWith("/" + id),
                () -> "Location debe apuntar al recurso creado, pero era: " + location);

        // 2. Verificacion en base de datos tras la creacion.
        assertTrue(empresaRepository.findById(id).isPresent(), "La empresa debe estar en H2");
        assertEquals(nombreInicial, empresaRepository.findById(id).orElseThrow().getNombre());

        // 3. GET listado: 200 y el elemento creado aparece en la respuesta.
        MvcResult listado = mockMvc.perform(get("/api/empresas"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode jsonListado = objectMapper.readTree(listado.getResponse().getContentAsString());
        assertTrue(jsonListado.isArray());
        assertTrue(jsonListado.toString().contains(nombreInicial),
                "El listado debe contener la empresa creada");

        // 4. GET /{id}: 200 con el nombre persistido.
        MvcResult lectura = mockMvc.perform(get("/api/empresas/" + id))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode jsonLectura = objectMapper.readTree(lectura.getResponse().getContentAsString());
        assertEquals(nombreInicial, jsonLectura.get("nombre").asText());

        // 5. GET /{id}/exists: true para el id creado.
        mockMvc.perform(get("/api/empresas/" + id + "/exists"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));

        // 6. PUT: 204, el cambio se refleja en H2 y en el siguiente GET.
        mockMvc.perform(put("/api/empresas/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("nombre", nombreActualizado))))
                .andExpect(status().isNoContent());

        assertEquals(nombreActualizado, empresaRepository.findById(id).orElseThrow().getNombre());
        MvcResult trasActualizar = mockMvc.perform(get("/api/empresas/" + id))
                .andExpect(status().isOk())
                .andReturn();
        assertEquals(nombreActualizado,
                objectMapper.readTree(trasActualizar.getResponse().getContentAsString())
                        .get("nombre").asText());

        // 7. DELETE: 204, desaparece de H2 y el exists pasa a false.
        mockMvc.perform(delete("/api/empresas/" + id))
                .andExpect(status().isNoContent());

        assertTrue(empresaRepository.findById(id).isEmpty(), "La empresa debe haberse borrado de H2");
        mockMvc.perform(get("/api/empresas/" + id + "/exists"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }

    @Test
    @DisplayName("GET y PUT de un id inexistente devuelven 404")
    void recursosInexistentesDevuelven404() throws Exception {
        assertFalse(empresaRepository.existsById(ID_INEXISTENTE));

        mockMvc.perform(get("/api/empresas/" + ID_INEXISTENTE))
                .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/empresas/" + ID_INEXISTENTE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("nombre", "No existe"))))
                .andExpect(status().isNotFound());
    }
}
