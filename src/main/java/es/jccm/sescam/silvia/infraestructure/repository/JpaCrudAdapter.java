package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Adaptador generico que implementa el puerto {@link CrudRepository} apoyandose
 * en un repositorio Spring Data JPA.
 *
 * @param <T> tipo del dominio
 * @param <E> tipo de la entidad JPA
 */
public abstract class JpaCrudAdapter<T, E> implements CrudRepository<T> {

    protected final JpaRepository<E, Long> jpaRepository;
    protected final Function<T, E> toEntity;
    protected final Function<E, T> toDomain;
    protected final Function<E, Long> idGetter;
    protected final BiConsumer<E, Long> idSetter;

    protected JpaCrudAdapter(JpaRepository<E, Long> jpaRepository,
                             Function<T, E> toEntity,
                             Function<E, T> toDomain,
                             Function<E, Long> idGetter,
                             BiConsumer<E, Long> idSetter) {
        this.jpaRepository = jpaRepository;
        this.toEntity = toEntity;
        this.toDomain = toDomain;
        this.idGetter = idGetter;
        this.idSetter = idSetter;
    }

    @Override
    public Long crear(T entity) {
        return idGetter.apply(jpaRepository.save(toEntity.apply(entity)));
    }

    @Override
    public Optional<T> leer(Long id) {
        return jpaRepository.findById(id).map(toDomain);
    }

    @Override
    public List<T> listar() {
        return jpaRepository.findAll().stream()
                .map(toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existe(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void actualizar(Long id, T entity) {
        if (!jpaRepository.existsById(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        E entidad = toEntity.apply(entity);
        idSetter.accept(entidad, id);
        jpaRepository.save(entidad);
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}
