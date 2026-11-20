package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Adaptador de persistencia en memoria para proyectos.
 */
public class InMemoryProyectoRepository implements ProyectoRepository {

    private final Map<String, Proyecto> proyectos = new LinkedHashMap<>();

    @Override
    public Proyecto save(Proyecto proyecto) {
        proyectos.put(proyecto.getNombre(), proyecto);
        return proyecto;
    }

    @Override
    public Optional<Proyecto> findByNombre(String nombre) {
        return Optional.ofNullable(proyectos.get(nombre));
    }

    @Override
    public List<Proyecto> findAll() {
        return new ArrayList<>(proyectos.values());
    }
}
