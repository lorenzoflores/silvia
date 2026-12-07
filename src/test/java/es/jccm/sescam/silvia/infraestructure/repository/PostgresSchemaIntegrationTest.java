package es.jccm.sescam.silvia.infraestructure.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.MountableFile;

import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Valida el esquema PostgreSQL real ({@code database/schema.sql}) contra las
 * entidades JPA con {@code ddl-auto=validate}.
 *
 * <p>El script se copia al directorio de inicialización del contenedor, de modo
 * que PostgreSQL lo ejecuta antes de que arranque Spring. Si el esquema y las
 * entidades no coinciden, el contexto falla.</p>
 *
 * <p>El test se omite automáticamente si Docker no está disponible para no
 * romper {@code mvn test} en entornos sin contenedores.</p>
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@Testcontainers(disabledWithoutDocker = true)
class PostgresSchemaIntegrationTest {

    @Container
    private static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16-alpine")
            .withCopyFileToContainer(
                    MountableFile.forHostPath(Path.of("database/schema.sql").toAbsolutePath()),
                    "/docker-entrypoint-initdb.d/01-schema.sql");

    @DynamicPropertySource
    static void datasourceProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("spring.datasource.driver-class-name", () -> "org.postgresql.Driver");
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "validate");
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @DisplayName("Hibernate valida el esquema PostgreSQL creado por schema.sql")
    void hibernateValidaElEsquemaPostgresqlReal() {
        Integer tables = jdbcTemplate.queryForObject(
                "select count(*) from information_schema.tables where table_schema = 'public'",
                Integer.class);
        assertThat(tables).isNotNull().isGreaterThanOrEqualTo(16);

        Integer personas = jdbcTemplate.queryForObject("select count(*) from persona", Integer.class);
        assertThat(personas).isZero();
    }
}
