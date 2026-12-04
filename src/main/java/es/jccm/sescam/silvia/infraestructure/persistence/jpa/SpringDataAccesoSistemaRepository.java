package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.AccesoSistemaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataAccesoSistemaRepository extends JpaRepository<AccesoSistemaEntity, Long> {

    List<AccesoSistemaEntity> findByPersonaId(Long personaId);
}
