package es.jccm.sescam.silvia.application.port;

import es.jccm.sescam.silvia.domain.persona.Persona;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para la persistencia de personas.
 */
public interface PersonaRepository extends CrudRepository<Persona> {

    Persona save(Persona persona);

    Optional<Persona> findByNombre(String nombre);

    List<Persona> findAll();
}
