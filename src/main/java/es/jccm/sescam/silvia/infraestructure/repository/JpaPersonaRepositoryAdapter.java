package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.domain.persona.AccesoSistema;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AccesoSistemaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AsignacionProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PersonaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PuestoTrabajoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataAccesoSistemaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataAsignacionProyectoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataEmpresaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataFrameworkInstaladoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataPersonaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataProyectoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataPuestoTrabajoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaPersonaRepositoryAdapter extends JpaCrudAdapter<Persona, PersonaEntity>
        implements PersonaRepository {

    private final SpringDataPersonaRepository springDataRepository;
    private final SpringDataEmpresaRepository empresaRepository;
    private final SpringDataPuestoTrabajoRepository puestoTrabajoRepository;
    private final SpringDataFrameworkInstaladoRepository frameworkRepository;
    private final SpringDataAccesoSistemaRepository accesoRepository;
    private final SpringDataAsignacionProyectoRepository asignacionRepository;
    private final SpringDataProyectoRepository proyectoRepository;

    public JpaPersonaRepositoryAdapter(SpringDataPersonaRepository jpaRepository,
                                       SpringDataEmpresaRepository empresaRepository,
                                       SpringDataPuestoTrabajoRepository puestoTrabajoRepository,
                                       SpringDataFrameworkInstaladoRepository frameworkRepository,
                                       SpringDataAccesoSistemaRepository accesoRepository,
                                       SpringDataAsignacionProyectoRepository asignacionRepository,
                                       SpringDataProyectoRepository proyectoRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                PersonaEntity::getId,
                PersonaEntity::setId);
        this.springDataRepository = jpaRepository;
        this.empresaRepository = empresaRepository;
        this.puestoTrabajoRepository = puestoTrabajoRepository;
        this.frameworkRepository = frameworkRepository;
        this.accesoRepository = accesoRepository;
        this.asignacionRepository = asignacionRepository;
        this.proyectoRepository = proyectoRepository;
    }

    @Override
    @Transactional
    public Long crear(Persona persona) {
        return save(persona).getId();
    }

    @Override
    @Transactional
    public Persona save(Persona persona) {
        validarRelaciones(persona);
        PersonaEntity guardada = springDataRepository.save(DomainMapper.toEntity(persona));

        if (persona.getAccesos() != null) {
            for (AccesoSistema acceso : persona.getAccesos()) {
                if (acceso.getId() == null) {
                    accesoRepository.save(DomainMapper.toEntity(acceso, guardada.getId()));
                }
            }
        }
        if (persona.getAsignaciones() != null) {
            for (AsignacionProyecto asignacion : persona.getAsignaciones()) {
                if (asignacion.getId() == null) {
                    if (asignacion.getProyecto() == null || asignacion.getProyecto().getId() == null) {
                        throw new IllegalArgumentException(
                                "La asignacion debe indicar el proyecto (proyecto.id)");
                    }
                    if (!proyectoRepository.existsById(asignacion.getProyecto().getId())) {
                        throw new IllegalArgumentException(
                                "No existe el proyecto con id: " + asignacion.getProyecto().getId());
                    }
                    asignacionRepository.save(DomainMapper.toEntity(asignacion, guardada.getId(),
                            asignacion.getProyecto().getId()));
                }
            }
        }
        return mapToDomain(guardada);
    }

    @Override
    @Transactional
    public void actualizar(Long id, Persona persona) {
        if (!springDataRepository.existsById(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        validarRelaciones(persona);
        PersonaEntity entity = DomainMapper.toEntity(persona);
        entity.setId(id);
        springDataRepository.save(entity);
    }

    @Override
    public Optional<Persona> leer(Long id) {
        return springDataRepository.findById(id).map(this::mapToDomain);
    }

    @Override
    public Optional<Persona> findByNombre(String nombre) {
        return springDataRepository.findByNombre(nombre).map(this::mapToDomain);
    }

    @Override
    public List<Persona> listar() {
        return springDataRepository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Persona> findAll() {
        return listar();
    }

    private void validarRelaciones(Persona persona) {
        if (persona.getEmpresa() == null || persona.getEmpresa().getId() == null) {
            throw new IllegalArgumentException("La persona debe indicar la empresa (empresa.id)");
        }
        if (!empresaRepository.existsById(persona.getEmpresa().getId())) {
            throw new IllegalArgumentException(
                    "No existe la empresa con id: " + persona.getEmpresa().getId());
        }
        if (persona.getPuestoTrabajo() == null || persona.getPuestoTrabajo().getId() == null) {
            throw new IllegalArgumentException("La persona debe indicar el puesto de trabajo (puestoTrabajo.id)");
        }
        if (!puestoTrabajoRepository.existsById(persona.getPuestoTrabajo().getId())) {
            throw new IllegalArgumentException(
                    "No existe el puesto de trabajo con id: " + persona.getPuestoTrabajo().getId());
        }
    }

    private Persona mapToDomain(PersonaEntity entity) {
        Empresa empresa = entity.getEmpresaId() == null ? null
                : empresaRepository.findById(entity.getEmpresaId())
                        .map(DomainMapper::toDomain)
                        .orElse(null);
        PuestoTrabajo puesto = entity.getPuestoTrabajoId() == null ? null
                : puestoTrabajoRepository.findById(entity.getPuestoTrabajoId())
                        .map(this::mapPuestoToDomain)
                        .orElse(null);

        Persona persona = DomainMapper.toDomain(entity, empresa, puesto);
        persona.setAccesos(mapAccesos(entity.getId(), persona));
        persona.setAsignaciones(mapAsignaciones(entity.getId(), persona));
        return persona;
    }

    private PuestoTrabajo mapPuestoToDomain(PuestoTrabajoEntity entity) {
        List<FrameworkInstalado> frameworks = frameworkRepository
                .findByPuestoTrabajoId(entity.getId()).stream()
                .map(DomainMapper::toDomain)
                .collect(Collectors.toList());
        PuestoTrabajo puesto = new PuestoTrabajo(entity.getSistemaOperativo(), entity.getVersionSO(),
                frameworks, entity.getIp());
        puesto.setId(entity.getId());
        for (FrameworkInstalado framework : frameworks) {
            framework.setPuestoTrabajo(puesto);
        }
        return puesto;
    }

    private List<AccesoSistema> mapAccesos(Long personaId, Persona persona) {
        return accesoRepository.findByPersonaId(personaId).stream()
                .map(acceso -> DomainMapper.toDomain(acceso, persona))
                .collect(Collectors.toList());
    }

    private List<AsignacionProyecto> mapAsignaciones(Long personaId, Persona persona) {
        return asignacionRepository.findByPersonaId(personaId).stream()
                .map(asignacion -> {
                    Proyecto proyecto = asignacion.getProyectoId() == null ? null
                            : proyectoRepository.findById(asignacion.getProyectoId())
                                    .map(this::mapProyectoShallow)
                                    .orElse(null);
                    return DomainMapper.toDomain(asignacion, persona, proyecto);
                })
                .collect(Collectors.toList());
    }

    private Proyecto mapProyectoShallow(ProyectoEntity entity) {
        Proyecto proyecto = new Proyecto(entity.getNombre(), null, null, null, null);
        proyecto.setId(entity.getId());
        return proyecto;
    }
}
