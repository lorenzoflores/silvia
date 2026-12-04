package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ConocimientoNegocioEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataConocimientoNegocioRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaConocimientoNegocioRepositoryAdapter
        extends JpaCrudAdapter<ConocimientoNegocio, ConocimientoNegocioEntity>
        implements CrudRepository<ConocimientoNegocio> {

    public JpaConocimientoNegocioRepositoryAdapter(SpringDataConocimientoNegocioRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                ConocimientoNegocioEntity::getId,
                ConocimientoNegocioEntity::setId);
    }
}
