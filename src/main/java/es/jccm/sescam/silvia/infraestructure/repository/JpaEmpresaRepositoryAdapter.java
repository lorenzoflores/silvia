package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.EmpresaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataEmpresaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaEmpresaRepositoryAdapter extends JpaCrudAdapter<Empresa, EmpresaEntity>
        implements CrudRepository<Empresa> {

    public JpaEmpresaRepositoryAdapter(SpringDataEmpresaRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                EmpresaEntity::getId,
                EmpresaEntity::setId);
    }
}
