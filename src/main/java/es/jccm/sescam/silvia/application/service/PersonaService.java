package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.domain.persona.Persona;

import java.util.List;
import java.util.Optional;

/**
 * Caso de uso de alta y consulta de personas.
 */
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public Persona registrarPersona(Persona persona) {
        return personaRepository.save(persona);
    }

    public Optional<Persona> buscarPersona(String nombre) {
        return personaRepository.findByNombre(nombre);
    }

    public List<Persona> listarPersonas() {
        return personaRepository.findAll();
    }
}
