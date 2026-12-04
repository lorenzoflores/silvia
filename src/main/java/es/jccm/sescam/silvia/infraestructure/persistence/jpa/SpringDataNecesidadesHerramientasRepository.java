package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.NecesidadesHerramientasEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataNecesidadesHerramientasRepository extends JpaRepository<NecesidadesHerramientasEntity, Long> {
}
