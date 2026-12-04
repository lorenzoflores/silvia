package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.NecesidadesHerramientasEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataNecesidadesHerramientasRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaNecesidadesHerramientasRepositoryAdapter
        extends JpaCrudAdapter<NecesidadesHerramientas, NecesidadesHerramientasEntity>
        implements CrudRepository<NecesidadesHerramientas> {

    public JpaNecesidadesHerramientasRepositoryAdapter(SpringDataNecesidadesHerramientasRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                NecesidadesHerramientasEntity::getId,
                NecesidadesHerramientasEntity::setId);
    }
}
