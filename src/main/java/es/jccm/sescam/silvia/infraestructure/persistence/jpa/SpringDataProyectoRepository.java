package es.jccm.sescam.silvia.infraestructure.persistence.jpa;

import es.jccm.sescam.silvia.infraestructure.persistence.entity.ProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataProyectoRepository extends JpaRepository<ProyectoEntity, Long> {

    Optional<ProyectoEntity> findByNombre(String nombre);
}
