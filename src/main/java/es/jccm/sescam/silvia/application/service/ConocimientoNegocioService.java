package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio;

/**
 * Caso de uso CRUD de conocimientos de negocio.
 */
public class ConocimientoNegocioService extends CrudService<ConocimientoNegocio> {

    public ConocimientoNegocioService(CrudRepository<ConocimientoNegocio> repository) {
        super(repository);
    }
}
