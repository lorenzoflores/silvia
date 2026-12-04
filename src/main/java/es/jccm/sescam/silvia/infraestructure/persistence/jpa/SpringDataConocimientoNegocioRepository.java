package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.ConocimientoNegocioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataConocimientoNegocioRepository extends JpaRepository<ConocimientoNegocioEntity, Long> {
}
