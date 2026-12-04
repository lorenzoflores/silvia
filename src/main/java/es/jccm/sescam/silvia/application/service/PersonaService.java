package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.domain.persona.Persona;

import java.util.List;
import java.util.Optional;

/**
 * Caso de uso CRUD y de consulta por nombre de personas.
 */
public class PersonaService extends CrudService<Persona> {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        super(personaRepository);
        this.personaRepository = personaRepository;
    }

    public Persona registrarPersona(Persona persona) {
        crear(persona);
        return persona;
    }

    public Optional<Persona> buscarPersona(String nombre) {
        return buscarPorNombre(nombre);
    }

    public List<Persona> listarPersonas() {
        return listar();
    }

    public Optional<Persona> buscarPorNombre(String nombre) {
        return personaRepository.findByNombre(nombre);
    }
}
