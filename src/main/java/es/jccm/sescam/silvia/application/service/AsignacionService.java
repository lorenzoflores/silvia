package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;

/**
 * Caso de uso que asigna una persona a un proyecto.
 */
public class AsignacionService {

    private final PersonaRepository personaRepository;
    private final ProyectoRepository proyectoRepository;

    public AsignacionService(PersonaRepository personaRepository, ProyectoRepository proyectoRepository) {
        this.personaRepository = personaRepository;
        this.proyectoRepository = proyectoRepository;
    }

    public AsignacionProyecto asignarPersonaAProyecto(String nombrePersona, String nombreProyecto) {
        Persona persona = personaRepository.findByNombre(nombrePersona)
                .orElseThrow(() -> new IllegalArgumentException("No existe la persona: " + nombrePersona));
        Proyecto proyecto = proyectoRepository.findByNombre(nombreProyecto)
                .orElseThrow(() -> new IllegalArgumentException("No existe el proyecto: " + nombreProyecto));

        return new AsignacionProyecto(persona, proyecto);
    }
}
