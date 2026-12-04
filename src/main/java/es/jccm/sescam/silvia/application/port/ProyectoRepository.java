package es.jccm.sescam.silvia.application.port;

import es.jccm.sescam.silvia.domain.proyecto.Proyecto;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para la persistencia de proyectos.
 */
public interface ProyectoRepository extends CrudRepository<Proyecto> {

    Proyecto save(Proyecto proyecto);

    Optional<Proyecto> findByNombre(String nombre);

    List<Proyecto> findAll();
}
