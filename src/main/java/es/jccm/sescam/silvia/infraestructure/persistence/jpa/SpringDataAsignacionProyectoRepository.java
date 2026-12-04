package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.AsignacionProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataAsignacionProyectoRepository extends JpaRepository<AsignacionProyectoEntity, Long> {

    List<AsignacionProyectoEntity> findByPersonaId(Long personaId);

    List<AsignacionProyectoEntity> findByProyectoId(Long proyectoId);
}
