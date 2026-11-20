package es.jccm.sescam.silvia.infraestructure;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.application.service.AsignacionService;
import es.jccm.sescam.silvia.application.service.PersonaService;
import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import es.jccm.sescam.silvia.infraestructure.repository.InMemoryPersonaRepository;
import es.jccm.sescam.silvia.infraestructure.repository.InMemoryProyectoRepository;

import java.util.List;

/**
 * Punto de entrada: compone los adaptadores con los casos de uso.
 */
public class App {

    public static void main(String[] args) {
        PersonaRepository personas = new InMemoryPersonaRepository();
        ProyectoRepository proyectos = new InMemoryProyectoRepository();

        PersonaService personaService = new PersonaService(personas);
        AsignacionService asignacionService = new AsignacionService(personas, proyectos);

        Empresa empresa = new Empresa("SESCAM");
        FrameworkInstalado framework = new FrameworkInstalado("Spring Boot", "3.2");
        PuestoTrabajo puesto = new PuestoTrabajo("Windows", "11", List.of(framework), "10.0.0.1");
        Persona ana = new Persona("Ana", empresa, puesto);
        personaService.registrarPersona(ana);

        Proyecto proyecto = new Proyecto(
                "M: Salud Digital",
                new ConocimientoNegocio("https://taiga", "https://atispedia", List.of("Gestor documental")),
                new ConocimientoTecnico(List.of("Java"), List.of("Spring Boot"), "PostgreSQL"),
                new NecesidadesAcceso(List.of("VPN", "GitLab"), List.of("Desarrollo")),
                new NecesidadesHerramientas("IntelliJ IDEA", "GitLab", "Maven", "DBeaver"));
        proyectos.save(proyecto);

        asignacionService.asignarPersonaAProyecto("Ana", "M: Salud Digital");
        System.out.println(ana.getNombre() + " tiene " + ana.getAsignaciones().size() + " asignacion(es)");
    }
}
