package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;

/**
 * Caso de uso CRUD de asignaciones a proyectos.
 */
public class AsignacionProyectoService extends CrudService<AsignacionProyecto> {

    public AsignacionProyectoService(CrudRepository<AsignacionProyecto> repository) {
        super(repository);
    }
}
