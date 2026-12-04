package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PuestoTrabajoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataPuestoTrabajoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaPuestoTrabajoRepositoryAdapter extends JpaCrudAdapter<PuestoTrabajo, PuestoTrabajoEntity>
        implements CrudRepository<PuestoTrabajo> {

    public JpaPuestoTrabajoRepositoryAdapter(SpringDataPuestoTrabajoRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                PuestoTrabajoEntity::getId,
                PuestoTrabajoEntity::setId);
    }
}
