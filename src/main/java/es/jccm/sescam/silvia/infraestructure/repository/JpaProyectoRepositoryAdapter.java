package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataProyectoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaProyectoRepositoryAdapter extends JpaCrudAdapter<Proyecto, ProyectoEntity>
        implements ProyectoRepository {

    private final SpringDataProyectoRepository springDataRepository;

    public JpaProyectoRepositoryAdapter(SpringDataProyectoRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                ProyectoEntity::getId,
                ProyectoEntity::setId);
        this.springDataRepository = jpaRepository;
    }

    @Override
    public Proyecto save(Proyecto proyecto) {
        return DomainMapper.toDomain(springDataRepository.save(DomainMapper.toEntity(proyecto)));
    }

    @Override
    public Optional<Proyecto> findByNombre(String nombre) {
        return springDataRepository.findByNombre(nombre)
                .map(entity -> DomainMapper.toDomain(entity));
    }

    @Override
    public List<Proyecto> findAll() {
        return springDataRepository.findAll().stream()
                .map(entity -> DomainMapper.toDomain(entity))
                .collect(Collectors.toList());
    }
}
