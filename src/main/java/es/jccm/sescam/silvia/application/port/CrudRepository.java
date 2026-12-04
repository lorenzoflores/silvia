package es.jccm.sescam.silvia.application.port;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T> {
    Long crear(T entity);
    Optional<T> leer(Long id);
    List<T> listar();
    boolean existe(Long id);
    void actualizar(Long id, T entity);
    void eliminar(Long id);
}
