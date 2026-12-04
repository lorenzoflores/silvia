package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.NecesidadesAccesoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataNecesidadesAccesoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaNecesidadesAccesoRepositoryAdapter
        extends JpaCrudAdapter<NecesidadesAcceso, NecesidadesAccesoEntity>
        implements CrudRepository<NecesidadesAcceso> {

    public JpaNecesidadesAccesoRepositoryAdapter(SpringDataNecesidadesAccesoRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                NecesidadesAccesoEntity::getId,
                NecesidadesAccesoEntity::setId);
    }
}
