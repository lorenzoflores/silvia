package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas;

/**
 * Caso de uso CRUD de necesidades de herramientas.
 */
public class NecesidadesHerramientasService extends CrudService<NecesidadesHerramientas> {

    public NecesidadesHerramientasService(CrudRepository<NecesidadesHerramientas> repository) {
        super(repository);
    }
}
