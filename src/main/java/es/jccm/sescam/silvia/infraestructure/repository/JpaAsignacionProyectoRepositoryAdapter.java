package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AsignacionProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataAsignacionProyectoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaAsignacionProyectoRepositoryAdapter
        extends JpaCrudAdapter<AsignacionProyecto, AsignacionProyectoEntity>
        implements CrudRepository<AsignacionProyecto> {

    public JpaAsignacionProyectoRepositoryAdapter(SpringDataAsignacionProyectoRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                AsignacionProyectoEntity::getId,
                AsignacionProyectoEntity::setId);
    }
}
