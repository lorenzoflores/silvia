package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.ConocimientoTecnicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataConocimientoTecnicoRepository extends JpaRepository<ConocimientoTecnicoEntity, Long> {
}
