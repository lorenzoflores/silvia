package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.FrameworkInstaladoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PuestoTrabajoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataFrameworkInstaladoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataPuestoTrabajoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaPuestoTrabajoRepositoryAdapter extends JpaCrudAdapter<PuestoTrabajo, PuestoTrabajoEntity>
        implements CrudRepository<PuestoTrabajo> {

    private final SpringDataPuestoTrabajoRepository springDataRepository;
    private final SpringDataFrameworkInstaladoRepository frameworkRepository;

    public JpaPuestoTrabajoRepositoryAdapter(SpringDataPuestoTrabajoRepository jpaRepository,
                                             SpringDataFrameworkInstaladoRepository frameworkRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                PuestoTrabajoEntity::getId,
                PuestoTrabajoEntity::setId);
        this.springDataRepository = jpaRepository;
        this.frameworkRepository = frameworkRepository;
    }

    @Override
    @Transactional
    public Long crear(PuestoTrabajo puesto) {
        return guardar(puesto).getId();
    }

    @Override
    @Transactional
    public void actualizar(Long id, PuestoTrabajo puesto) {
        if (!springDataRepository.existsById(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        PuestoTrabajoEntity entity = DomainMapper.toEntity(puesto);
        entity.setId(id);
        springDataRepository.save(entity);
        frameworkRepository.deleteAll(frameworkRepository.findByPuestoTrabajoId(id));
        guardarFrameworks(id, puesto.getFrameworksInstalados());
    }

    @Override
    public Optional<PuestoTrabajo> leer(Long id) {
        return springDataRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<PuestoTrabajo> listar() {
        return springDataRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private PuestoTrabajo guardar(PuestoTrabajo puesto) {
        PuestoTrabajoEntity entity = DomainMapper.toEntity(puesto);
        PuestoTrabajoEntity guardado = springDataRepository.save(entity);
        guardarFrameworks(guardado.getId(), puesto.getFrameworksInstalados());
        return toDomain(guardado);
    }

    private void guardarFrameworks(Long puestoId, List<FrameworkInstalado> frameworks) {
        if (frameworks == null) {
            return;
        }
        for (FrameworkInstalado framework : frameworks) {
            frameworkRepository.save(DomainMapper.toEntity(framework, puestoId));
        }
    }

    private PuestoTrabajo toDomain(PuestoTrabajoEntity entity) {
        List<FrameworkInstalado> frameworks = frameworkRepository
                .findByPuestoTrabajoId(entity.getId()).stream()
                .map(DomainMapper::toDomain)
                .collect(Collectors.toList());
        PuestoTrabajo domain = new PuestoTrabajo(entity.getSistemaOperativo(),
                entity.getVersionSO(), frameworks, entity.getIp());
        domain.setId(entity.getId());
        for (FrameworkInstalado framework : frameworks) {
            framework.setPuestoTrabajo(domain);
        }
        return domain;
    }
}
