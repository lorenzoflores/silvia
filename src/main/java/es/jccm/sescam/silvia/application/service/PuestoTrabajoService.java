package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;

/**
 * Caso de uso CRUD de puestos de trabajo.
 */
public class PuestoTrabajoService extends CrudService<PuestoTrabajo> {

    public PuestoTrabajoService(CrudRepository<PuestoTrabajo> repository) {
        super(repository);
    }
}
