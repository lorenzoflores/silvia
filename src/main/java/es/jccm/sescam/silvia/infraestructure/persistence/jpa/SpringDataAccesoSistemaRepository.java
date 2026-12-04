package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.AccesoSistemaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataAccesoSistemaRepository extends JpaRepository<AccesoSistemaEntity, Long> {
}
