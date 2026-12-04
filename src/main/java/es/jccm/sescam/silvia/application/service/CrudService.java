package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Caso de uso CRUD base para una entidad de dominio.
 *
 * @param <T> tipo de entidad gestionada
 */
public class CrudService<T> {

    protected final CrudRepository<T> repository;

    public CrudService(CrudRepository<T> repository) {
        this.repository = repository;
    }

    public Long crear(T entity) {
        return repository.crear(entity);
    }

    public Optional<T> leer(Long id) {
        return repository.leer(id);
    }

    public List<T> listar() {
        return repository.listar();
    }

    public boolean existe(Long id) {
        return repository.existe(id);
    }

    public void actualizar(Long id, T entity) {
        if (!repository.existe(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        repository.actualizar(id, entity);
    }

    public void eliminar(Long id) {
        repository.eliminar(id);
    }
}
