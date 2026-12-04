package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.empresa.Empresa;

/**
 * Caso de uso CRUD de empresas.
 */
public class EmpresaService extends CrudService<Empresa> {

    public EmpresaService(CrudRepository<Empresa> repository) {
        super(repository);
    }
}
