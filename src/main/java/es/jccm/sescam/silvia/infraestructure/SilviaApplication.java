package es.jccm.sescam.silvia.infraestructure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Punto de arranque del contexto Spring con la configuracion JPA.
 */
@SpringBootApplication(scanBasePackages = "es.jccm.sescam.silvia.infraestructure")
@EntityScan(basePackages = "es.jccm.sescam.silvia.infraestructure.persistence.entity")
@EnableJpaRepositories(basePackages = "es.jccm.sescam.silvia.infraestructure.persistence.jpa")
public class SilviaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SilviaApplication.class, args);
    }
}
