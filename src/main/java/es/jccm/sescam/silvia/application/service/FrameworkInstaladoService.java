package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;

/**
 * Caso de uso CRUD de frameworks instalados.
 */
public class FrameworkInstaladoService extends CrudService<FrameworkInstalado> {

    public FrameworkInstaladoService(CrudRepository<FrameworkInstalado> repository) {
        super(repository);
    }
}
