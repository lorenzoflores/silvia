package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.persona.AccesoSistema;

/**
 * Caso de uso CRUD de accesos a sistema.
 */
public class AccesoSistemaService extends CrudService<AccesoSistema> {

    public AccesoSistemaService(CrudRepository<AccesoSistema> repository) {
        super(repository);
    }
}
