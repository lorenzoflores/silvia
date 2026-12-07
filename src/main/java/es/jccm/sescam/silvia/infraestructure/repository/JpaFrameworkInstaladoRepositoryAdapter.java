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
public class JpaFrameworkInstaladoRepositoryAdapter
        extends JpaCrudAdapter<FrameworkInstalado, FrameworkInstaladoEntity>
        implements CrudRepository<FrameworkInstalado> {

    private final SpringDataFrameworkInstaladoRepository springDataRepository;
    private final SpringDataPuestoTrabajoRepository puestoTrabajoRepository;

    public JpaFrameworkInstaladoRepositoryAdapter(SpringDataFrameworkInstaladoRepository jpaRepository,
                                                  SpringDataPuestoTrabajoRepository puestoTrabajoRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                FrameworkInstaladoEntity::getId,
                FrameworkInstaladoEntity::setId);
        this.springDataRepository = jpaRepository;
        this.puestoTrabajoRepository = puestoTrabajoRepository;
    }

    @Override
    @Transactional
    public Long crear(FrameworkInstalado framework) {
        return guardar(framework).getId();
    }

    @Override
    @Transactional
    public void actualizar(Long id, FrameworkInstalado framework) {
        if (!springDataRepository.existsById(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        validarPuesto(framework);
        FrameworkInstaladoEntity entity = DomainMapper.toEntity(framework);
        entity.setId(id);
        springDataRepository.save(entity);
    }

    @Override
    public Optional<FrameworkInstalado> leer(Long id) {
        return springDataRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<FrameworkInstalado> listar() {
        return springDataRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private FrameworkInstalado guardar(FrameworkInstalado framework) {
        validarPuesto(framework);
        FrameworkInstaladoEntity guardado = springDataRepository.save(DomainMapper.toEntity(framework));
        return toDomain(guardado);
    }

    private void validarPuesto(FrameworkInstalado framework) {
        if (framework.getPuestoTrabajo() == null || framework.getPuestoTrabajo().getId() == null) {
            throw new IllegalArgumentException("El framework debe indicar el puesto de trabajo (puestoTrabajo.id)");
        }
        if (!puestoTrabajoRepository.existsById(framework.getPuestoTrabajo().getId())) {
            throw new IllegalArgumentException(
                    "No existe el puesto de trabajo con id: " + framework.getPuestoTrabajo().getId());
        }
    }

    private FrameworkInstalado toDomain(FrameworkInstaladoEntity entity) {
        PuestoTrabajo puesto = entity.getPuestoTrabajoId() == null ? null
                : puestoTrabajoRepository.findById(entity.getPuestoTrabajoId())
                        .map(this::toDomainShallow)
                        .orElse(null);
        return DomainMapper.toDomain(entity, puesto);
    }

    private PuestoTrabajo toDomainShallow(PuestoTrabajoEntity entity) {
        PuestoTrabajo puesto = new PuestoTrabajo(entity.getSistemaOperativo(), entity.getVersionSO(),
                List.of(), entity.getIp());
        puesto.setId(entity.getId());
        return puesto;
    }
}
