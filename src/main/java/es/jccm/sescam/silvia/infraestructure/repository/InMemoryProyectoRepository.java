package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia en memoria para proyectos.
 */
public class InMemoryProyectoRepository extends InMemoryCrudRepository<Proyecto> implements ProyectoRepository {

    @Override
    public Proyecto save(Proyecto proyecto) {
        crear(proyecto);
        return proyecto;
    }

    @Override
    public Optional<Proyecto> findByNombre(String nombre) {
        return listar().stream()
                .filter(proyecto -> proyecto.getNombre().equals(nombre))
                .findFirst();
    }

    @Override
    public List<Proyecto> findAll() {
        return listar();
    }
}
