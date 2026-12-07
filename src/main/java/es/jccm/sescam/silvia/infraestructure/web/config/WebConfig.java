package es.jccm.sescam.silvia.infraestructure.web.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;

/**
 * Configuracion CORS para permitir que el frontend Angular, servido en otro
 * origen durante el desarrollo, pueda consumir la API.
 *
 * <p>Los origenes se pueden sobrescribir con la variable de entorno
 * {@code CORS_ALLOWED_ORIGINS} (lista separada por comas). En produccion la
 * opcion recomendada sigue siendo servir el frontend y la API bajo el mismo
 * origen mediante un proxy inverso.</p>
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final String[] allowedOrigins;

    public WebConfig(
            @Value("${app.cors.allowed-origins:http://localhost:4200,http://127.0.0.1:4200}")
            String allowedOrigins) {
        this.allowedOrigins = Arrays.stream(allowedOrigins.split(","))
                .map(String::trim)
                .filter(origin -> !origin.isEmpty())
                .toArray(String[]::new);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                // El frontend lee la cabecera Location para conocer el id creado.
                .exposedHeaders("Location")
                .maxAge(3600);
    }
}
