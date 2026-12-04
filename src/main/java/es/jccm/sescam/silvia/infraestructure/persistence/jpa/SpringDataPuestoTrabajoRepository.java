package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.PuestoTrabajoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataPuestoTrabajoRepository extends JpaRepository<PuestoTrabajoEntity, Long> {
}
