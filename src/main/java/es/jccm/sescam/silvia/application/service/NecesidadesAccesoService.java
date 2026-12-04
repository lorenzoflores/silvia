package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso;

/**
 * Caso de uso CRUD de necesidades de acceso.
 */
public class NecesidadesAccesoService extends CrudService<NecesidadesAcceso> {

    public NecesidadesAccesoService(CrudRepository<NecesidadesAcceso> repository) {
        super(repository);
    }
}
