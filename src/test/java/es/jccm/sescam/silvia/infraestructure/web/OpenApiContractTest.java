package es.jccm.sescam.silvia.infraestructure.web;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.context.ActiveProfiles;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Comprueba que el contrato estático {@code openapi.yaml} no se queda atrás
 * respecto a los endpoints realmente publicados por Spring.
 */
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "springdoc.api-docs.enabled=true")
@ActiveProfiles("test")
class OpenApiContractTest {

    private static final Set<String> HTTP_METHODS =
            Set.of("get", "post", "put", "delete", "patch", "options", "head", "trace");

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("El openapi.yaml estático coincide con los endpoints implementados")
    void contratoEstaticoCoincideConLosEndpoints() throws Exception {
        Set<String> documented = operationsFromYaml();
        Set<String> implemented = operationsFromSpringdoc();

        assertEquals(documented, implemented,
                "El contrato estático y los endpoints de Spring no coinciden");
    }

    @SuppressWarnings("unchecked")
    private Set<String> operationsFromYaml() throws Exception {
        try (InputStream input = new ClassPathResource("openapi.yaml").getInputStream()) {
            Map<String, Object> root = new Yaml().load(input);
            return operations((Map<String, Object>) root.get("paths"));
        }
    }

    @SuppressWarnings("unchecked")
    private Set<String> operationsFromSpringdoc() throws Exception {
        String json = restTemplate.getForObject("/v3/api-docs", String.class);
        JsonNode root = objectMapper.readTree(json);
        Map<String, Object> paths = objectMapper.convertValue(root.get("paths"), Map.class);
        return operations(paths);
    }

    private Set<String> operations(Map<String, Object> paths) {
        Set<String> operations = new TreeSet<>();

        for (Map.Entry<String, Object> path : paths.entrySet()) {
            if (!path.getKey().startsWith("/api/") || !(path.getValue() instanceof Map<?, ?> methods)) {
                continue;
            }

            for (Object method : methods.keySet()) {
                String name = method.toString().toLowerCase();
                if (HTTP_METHODS.contains(name)) {
                    operations.add(name.toUpperCase() + " " + path.getKey());
                }
            }
        }

        return operations;
    }
}
