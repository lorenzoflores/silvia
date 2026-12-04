package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.AsignacionProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataAsignacionProyectoRepository extends JpaRepository<AsignacionProyectoEntity, Long> {
}
