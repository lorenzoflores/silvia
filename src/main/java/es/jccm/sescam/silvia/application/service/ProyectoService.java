package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;

/**
 * Caso de uso CRUD de proyectos.
 */
public class ProyectoService extends CrudService<Proyecto> {

    public ProyectoService(ProyectoRepository repository) {
        super(repository);
    }
}
