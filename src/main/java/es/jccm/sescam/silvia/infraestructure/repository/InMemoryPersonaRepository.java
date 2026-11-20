package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.domain.persona.Persona;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Adaptador de persistencia en memoria para personas.
 */
public class InMemoryPersonaRepository implements PersonaRepository {

    private final Map<String, Persona> personas = new LinkedHashMap<>();

    @Override
    public Persona save(Persona persona) {
        personas.put(persona.getNombre(), persona);
        return persona;
    }

    @Override
    public Optional<Persona> findByNombre(String nombre) {
        return Optional.ofNullable(personas.get(nombre));
    }

    @Override
    public List<Persona> findAll() {
        return new ArrayList<>(personas.values());
    }
}
