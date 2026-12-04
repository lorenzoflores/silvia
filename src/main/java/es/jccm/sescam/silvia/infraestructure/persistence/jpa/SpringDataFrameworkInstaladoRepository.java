package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.FrameworkInstaladoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataFrameworkInstaladoRepository extends JpaRepository<FrameworkInstaladoEntity, Long> {

    List<FrameworkInstaladoEntity> findByPuestoTrabajoId(Long puestoTrabajoId);
}
