package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ConocimientoTecnicoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataConocimientoTecnicoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaConocimientoTecnicoRepositoryAdapter
        extends JpaCrudAdapter<ConocimientoTecnico, ConocimientoTecnicoEntity>
        implements CrudRepository<ConocimientoTecnico> {

    public JpaConocimientoTecnicoRepositoryAdapter(SpringDataConocimientoTecnicoRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                ConocimientoTecnicoEntity::getId,
                ConocimientoTecnicoEntity::setId);
    }
}
