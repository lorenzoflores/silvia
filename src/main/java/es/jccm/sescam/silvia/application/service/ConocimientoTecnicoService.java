package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico;

/**
 * Caso de uso CRUD de conocimientos técnicos.
 */
public class ConocimientoTecnicoService extends CrudService<ConocimientoTecnico> {

    public ConocimientoTecnicoService(CrudRepository<ConocimientoTecnico> repository) {
        super(repository);
    }
}
