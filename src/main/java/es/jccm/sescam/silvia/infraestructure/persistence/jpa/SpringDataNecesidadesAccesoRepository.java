package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.NecesidadesAccesoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataNecesidadesAccesoRepository extends JpaRepository<NecesidadesAccesoEntity, Long> {
}
