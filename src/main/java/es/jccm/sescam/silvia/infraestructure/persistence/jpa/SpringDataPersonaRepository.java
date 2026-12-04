package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.PersonaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataPersonaRepository extends JpaRepository<PersonaEntity, Long> {

    Optional<PersonaEntity> findByNombre(String nombre);
}
