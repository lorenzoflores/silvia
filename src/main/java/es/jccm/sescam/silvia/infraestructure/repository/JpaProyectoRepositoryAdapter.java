package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PersonaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataAsignacionProyectoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataConocimientoNegocioRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataConocimientoTecnicoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataNecesidadesAccesoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataNecesidadesHerramientasRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataPersonaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataProyectoRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaProyectoRepositoryAdapter extends JpaCrudAdapter<Proyecto, ProyectoEntity>
        implements ProyectoRepository {

    private final SpringDataProyectoRepository springDataRepository;
    private final SpringDataConocimientoNegocioRepository conocimientoNegocioRepository;
    private final SpringDataConocimientoTecnicoRepository conocimientoTecnicoRepository;
    private final SpringDataNecesidadesAccesoRepository necesidadesAccesoRepository;
    private final SpringDataNecesidadesHerramientasRepository necesidadesHerramientasRepository;
    private final SpringDataAsignacionProyectoRepository asignacionRepository;
    private final SpringDataPersonaRepository personaRepository;

    public JpaProyectoRepositoryAdapter(SpringDataProyectoRepository jpaRepository,
                                        SpringDataConocimientoNegocioRepository conocimientoNegocioRepository,
                                        SpringDataConocimientoTecnicoRepository conocimientoTecnicoRepository,
                                        SpringDataNecesidadesAccesoRepository necesidadesAccesoRepository,
                                        SpringDataNecesidadesHerramientasRepository necesidadesHerramientasRepository,
                                        SpringDataAsignacionProyectoRepository asignacionRepository,
                                        SpringDataPersonaRepository personaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                ProyectoEntity::getId,
                ProyectoEntity::setId);
        this.springDataRepository = jpaRepository;
        this.conocimientoNegocioRepository = conocimientoNegocioRepository;
        this.conocimientoTecnicoRepository = conocimientoTecnicoRepository;
        this.necesidadesAccesoRepository = necesidadesAccesoRepository;
        this.necesidadesHerramientasRepository = necesidadesHerramientasRepository;
        this.asignacionRepository = asignacionRepository;
        this.personaRepository = personaRepository;
    }

    @Override
    @Transactional
    public Long crear(Proyecto proyecto) {
        return save(proyecto).getId();
    }

    @Override
    @Transactional
    public Proyecto save(Proyecto proyecto) {
        prepararRelaciones(proyecto);
        ProyectoEntity guardado = springDataRepository.save(DomainMapper.toEntity(proyecto));

        if (proyecto.getAsignaciones() != null) {
            for (AsignacionProyecto asignacion : proyecto.getAsignaciones()) {
                if (asignacion.getId() == null) {
                    if (asignacion.getPersona() == null || asignacion.getPersona().getId() == null) {
                        throw new IllegalArgumentException(
                                "La asignacion debe indicar la persona (persona.id)");
                    }
                    if (!personaRepository.existsById(asignacion.getPersona().getId())) {
                        throw new IllegalArgumentException(
                                "No existe la persona con id: " + asignacion.getPersona().getId());
                    }
                    asignacionRepository.save(DomainMapper.toEntity(asignacion,
                            asignacion.getPersona().getId(), guardado.getId()));
                }
            }
        }
        return mapToDomain(guardado);
    }

    @Override
    @Transactional
    public void actualizar(Long id, Proyecto proyecto) {
        if (!springDataRepository.existsById(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        prepararRelaciones(proyecto);
        ProyectoEntity entity = DomainMapper.toEntity(proyecto);
        entity.setId(id);
        springDataRepository.save(entity);
    }

    @Override
    public Optional<Proyecto> leer(Long id) {
        return springDataRepository.findById(id).map(this::mapToDomain);
    }

    @Override
    public Optional<Proyecto> findByNombre(String nombre) {
        return springDataRepository.findByNombre(nombre).map(this::mapToDomain);
    }

    @Override
    public List<Proyecto> listar() {
        return springDataRepository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Proyecto> findAll() {
        return listar();
    }

    private void prepararRelaciones(Proyecto proyecto) {
        if (proyecto.getConocimientoNegocio() == null) {
            throw new IllegalArgumentException("El proyecto debe indicar conocimientoNegocio");
        }
        if (proyecto.getConocimientoTecnico() == null) {
            throw new IllegalArgumentException("El proyecto debe indicar conocimientoTecnico");
        }
        if (proyecto.getNecesidadesAcceso() == null) {
            throw new IllegalArgumentException("El proyecto debe indicar necesidadesAcceso");
        }
        if (proyecto.getNecesidadesHerramientas() == null) {
            throw new IllegalArgumentException("El proyecto debe indicar necesidadesHerramientas");
        }

        ConocimientoNegocio negocio = proyecto.getConocimientoNegocio();
        if (negocio.getId() == null) {
            negocio.setId(conocimientoNegocioRepository.save(DomainMapper.toEntity(negocio)).getId());
        } else if (!conocimientoNegocioRepository.existsById(negocio.getId())) {
            throw new IllegalArgumentException("No existe conocimientoNegocio con id: " + negocio.getId());
        }

        ConocimientoTecnico tecnico = proyecto.getConocimientoTecnico();
        if (tecnico.getId() == null) {
            tecnico.setId(conocimientoTecnicoRepository.save(DomainMapper.toEntity(tecnico)).getId());
        } else if (!conocimientoTecnicoRepository.existsById(tecnico.getId())) {
            throw new IllegalArgumentException("No existe conocimientoTecnico con id: " + tecnico.getId());
        }

        NecesidadesAcceso acceso = proyecto.getNecesidadesAcceso();
        if (acceso.getId() == null) {
            acceso.setId(necesidadesAccesoRepository.save(DomainMapper.toEntity(acceso)).getId());
        } else if (!necesidadesAccesoRepository.existsById(acceso.getId())) {
            throw new IllegalArgumentException("No existe necesidadesAcceso con id: " + acceso.getId());
        }

        NecesidadesHerramientas herramientas = proyecto.getNecesidadesHerramientas();
        if (herramientas.getId() == null) {
            herramientas.setId(necesidadesHerramientasRepository.save(
                    DomainMapper.toEntity(herramientas)).getId());
        } else if (!necesidadesHerramientasRepository.existsById(herramientas.getId())) {
            throw new IllegalArgumentException(
                    "No existe necesidadesHerramientas con id: " + herramientas.getId());
        }
    }

    private Proyecto mapToDomain(ProyectoEntity entity) {
        ConocimientoNegocio negocio = entity.getConocimientoNegocioId() == null ? null
                : conocimientoNegocioRepository.findById(entity.getConocimientoNegocioId())
                        .map(DomainMapper::toDomain)
                        .orElse(null);
        ConocimientoTecnico tecnico = entity.getConocimientoTecnicoId() == null ? null
                : conocimientoTecnicoRepository.findById(entity.getConocimientoTecnicoId())
                        .map(DomainMapper::toDomain)
                        .orElse(null);
        NecesidadesAcceso acceso = entity.getNecesidadesAccesoId() == null ? null
                : necesidadesAccesoRepository.findById(entity.getNecesidadesAccesoId())
                        .map(DomainMapper::toDomain)
                        .orElse(null);
        NecesidadesHerramientas herramientas = entity.getNecesidadesHerramientasId() == null ? null
                : necesidadesHerramientasRepository.findById(entity.getNecesidadesHerramientasId())
                        .map(DomainMapper::toDomain)
                        .orElse(null);

        Proyecto proyecto = DomainMapper.toDomain(entity, negocio, tecnico, acceso, herramientas);
        proyecto.setAsignaciones(mapAsignaciones(entity.getId(), proyecto));
        return proyecto;
    }

    private List<AsignacionProyecto> mapAsignaciones(Long proyectoId, Proyecto proyecto) {
        return asignacionRepository.findByProyectoId(proyectoId).stream()
                .map(asignacion -> {
                    Persona persona = asignacion.getPersonaId() == null ? null
                            : personaRepository.findById(asignacion.getPersonaId())
                                    .map(this::mapPersonaShallow)
                                    .orElse(null);
                    return DomainMapper.toDomain(asignacion, persona, proyecto);
                })
                .collect(Collectors.toList());
    }

    private Persona mapPersonaShallow(PersonaEntity entity) {
        Persona persona = new Persona(entity.getNombre(), null, null);
        persona.setId(entity.getId());
        return persona;
    }
}
