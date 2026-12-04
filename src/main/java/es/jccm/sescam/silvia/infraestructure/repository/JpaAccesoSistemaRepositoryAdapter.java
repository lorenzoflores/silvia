package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.persona.AccesoSistema;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AccesoSistemaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataAccesoSistemaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaAccesoSistemaRepositoryAdapter extends JpaCrudAdapter<AccesoSistema, AccesoSistemaEntity>
        implements CrudRepository<AccesoSistema> {

    public JpaAccesoSistemaRepositoryAdapter(SpringDataAccesoSistemaRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                AccesoSistemaEntity::getId,
                AccesoSistemaEntity::setId);
    }
}
