package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AsignacionProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PersonaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataAsignacionProyectoRepository;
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
public class JpaAsignacionProyectoRepositoryAdapter
        extends JpaCrudAdapter<AsignacionProyecto, AsignacionProyectoEntity>
        implements CrudRepository<AsignacionProyecto> {

    private final SpringDataAsignacionProyectoRepository springDataRepository;
    private final SpringDataPersonaRepository personaRepository;
    private final SpringDataProyectoRepository proyectoRepository;

    public JpaAsignacionProyectoRepositoryAdapter(SpringDataAsignacionProyectoRepository jpaRepository,
                                                  SpringDataPersonaRepository personaRepository,
                                                  SpringDataProyectoRepository proyectoRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                AsignacionProyectoEntity::getId,
                AsignacionProyectoEntity::setId);
        this.springDataRepository = jpaRepository;
        this.personaRepository = personaRepository;
        this.proyectoRepository = proyectoRepository;
    }

    @Override
    @Transactional
    public Long crear(AsignacionProyecto asignacion) {
        return guardar(asignacion).getId();
    }

    @Override
    @Transactional
    public void actualizar(Long id, AsignacionProyecto asignacion) {
        if (!springDataRepository.existsById(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        validarRelaciones(asignacion);
        AsignacionProyectoEntity entity = DomainMapper.toEntity(asignacion);
        entity.setId(id);
        springDataRepository.save(entity);
    }

    @Override
    public Optional<AsignacionProyecto> leer(Long id) {
        return springDataRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<AsignacionProyecto> listar() {
        return springDataRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private AsignacionProyecto guardar(AsignacionProyecto asignacion) {
        validarRelaciones(asignacion);
        AsignacionProyectoEntity guardada = springDataRepository.save(DomainMapper.toEntity(asignacion));
        return toDomain(guardada);
    }

    private void validarRelaciones(AsignacionProyecto asignacion) {
        if (asignacion.getPersona() == null || asignacion.getPersona().getId() == null) {
            throw new IllegalArgumentException("La asignacion debe indicar la persona (persona.id)");
        }
        if (asignacion.getProyecto() == null || asignacion.getProyecto().getId() == null) {
            throw new IllegalArgumentException("La asignacion debe indicar el proyecto (proyecto.id)");
        }
        if (!personaRepository.existsById(asignacion.getPersona().getId())) {
            throw new IllegalArgumentException(
                    "No existe la persona con id: " + asignacion.getPersona().getId());
        }
        if (!proyectoRepository.existsById(asignacion.getProyecto().getId())) {
            throw new IllegalArgumentException(
                    "No existe el proyecto con id: " + asignacion.getProyecto().getId());
        }
    }

    private AsignacionProyecto toDomain(AsignacionProyectoEntity entity) {
        Persona persona = entity.getPersonaId() == null ? null
                : personaRepository.findById(entity.getPersonaId())
                        .map(this::toDomainShallow)
                        .orElse(null);
        Proyecto proyecto = entity.getProyectoId() == null ? null
                : proyectoRepository.findById(entity.getProyectoId())
                        .map(this::toDomainShallow)
                        .orElse(null);
        return DomainMapper.toDomain(entity, persona, proyecto);
    }

    private Persona toDomainShallow(PersonaEntity entity) {
        Persona persona = new Persona(entity.getNombre(), null, null);
        persona.setId(entity.getId());
        return persona;
    }

    private Proyecto toDomainShallow(ProyectoEntity entity) {
        Proyecto proyecto = new Proyecto(entity.getNombre(), null, null, null, null);
        proyecto.setId(entity.getId());
        return proyecto;
    }
}
