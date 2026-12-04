package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repositorio genérico en memoria con identificadores numéricos.
 *
 * @param <T> tipo de entidad almacenada
 */
public class InMemoryCrudRepository<T> implements CrudRepository<T> {

    protected final Map<Long, T> entities = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong();

    @Override
    public Long crear(T entity) {
        Long id = seq.incrementAndGet();
        entities.put(id, entity);
        return id;
    }

    @Override
    public Optional<T> leer(Long id) {
        return Optional.ofNullable(entities.get(id));
    }

    @Override
    public List<T> listar() {
        return new ArrayList<>(entities.values());
    }

    @Override
    public boolean existe(Long id) {
        return entities.containsKey(id);
    }

    @Override
    public void actualizar(Long id, T entity) {
        if (!existe(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        entities.put(id, entity);
    }

    @Override
    public void eliminar(Long id) {
        entities.remove(id);
    }
}
