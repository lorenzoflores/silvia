package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.persona.AccesoSistema;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AccesoSistemaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PersonaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataAccesoSistemaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataPersonaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaAccesoSistemaRepositoryAdapter extends JpaCrudAdapter<AccesoSistema, AccesoSistemaEntity>
        implements CrudRepository<AccesoSistema> {

    private final SpringDataAccesoSistemaRepository springDataRepository;
    private final SpringDataPersonaRepository personaRepository;

    public JpaAccesoSistemaRepositoryAdapter(SpringDataAccesoSistemaRepository jpaRepository,
                                             SpringDataPersonaRepository personaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                AccesoSistemaEntity::getId,
                AccesoSistemaEntity::setId);
        this.springDataRepository = jpaRepository;
        this.personaRepository = personaRepository;
    }

    @Override
    @Transactional
    public Long crear(AccesoSistema acceso) {
        return guardar(acceso).getId();
    }

    @Override
    @Transactional
    public void actualizar(Long id, AccesoSistema acceso) {
        if (!springDataRepository.existsById(id)) {
            throw new NoSuchElementException("No existe la entidad con id: " + id);
        }
        validarPersona(acceso);
        AccesoSistemaEntity entity = DomainMapper.toEntity(acceso);
        entity.setId(id);
        springDataRepository.save(entity);
    }

    @Override
    public Optional<AccesoSistema> leer(Long id) {
        return springDataRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<AccesoSistema> listar() {
        return springDataRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private AccesoSistema guardar(AccesoSistema acceso) {
        validarPersona(acceso);
        AccesoSistemaEntity guardado = springDataRepository.save(DomainMapper.toEntity(acceso));
        return toDomain(guardado);
    }

    private void validarPersona(AccesoSistema acceso) {
        if (acceso.getPersona() == null || acceso.getPersona().getId() == null) {
            throw new IllegalArgumentException("El acceso debe indicar la persona (persona.id)");
        }
        if (!personaRepository.existsById(acceso.getPersona().getId())) {
            throw new IllegalArgumentException(
                    "No existe la persona con id: " + acceso.getPersona().getId());
        }
    }

    private AccesoSistema toDomain(AccesoSistemaEntity entity) {
        Persona persona = entity.getPersonaId() == null ? null
                : personaRepository.findById(entity.getPersonaId())
                        .map(this::toDomainShallow)
                        .orElse(null);
        return DomainMapper.toDomain(entity, persona);
    }

    private Persona toDomainShallow(PersonaEntity entity) {
        Persona persona = new Persona(entity.getNombre(), null, null);
        persona.setId(entity.getId());
        return persona;
    }
}
