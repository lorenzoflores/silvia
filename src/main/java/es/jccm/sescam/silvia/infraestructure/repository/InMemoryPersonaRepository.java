package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.domain.persona.Persona;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia en memoria para personas.
 */
public class InMemoryPersonaRepository extends InMemoryCrudRepository<Persona> implements PersonaRepository {

    @Override
    public Persona save(Persona persona) {
        crear(persona);
        return persona;
    }

    @Override
    public Optional<Persona> findByNombre(String nombre) {
        return listar().stream()
                .filter(persona -> persona.getNombre().equals(nombre))
                .findFirst();
    }

    @Override
    public List<Persona> findAll() {
        return listar();
    }
}
