package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.FrameworkInstaladoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataFrameworkInstaladoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaFrameworkInstaladoRepositoryAdapter
        extends JpaCrudAdapter<FrameworkInstalado, FrameworkInstaladoEntity>
        implements CrudRepository<FrameworkInstalado> {

    public JpaFrameworkInstaladoRepositoryAdapter(SpringDataFrameworkInstaladoRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                FrameworkInstaladoEntity::getId,
                FrameworkInstaladoEntity::setId);
    }
}
