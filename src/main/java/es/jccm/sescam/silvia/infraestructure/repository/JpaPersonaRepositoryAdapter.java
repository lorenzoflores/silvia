package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PersonaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.jpa.SpringDataPersonaRepository;
import es.jccm.sescam.silvia.infraestructure.persistence.mapper.DomainMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaPersonaRepositoryAdapter extends JpaCrudAdapter<Persona, PersonaEntity>
        implements PersonaRepository {

    private final SpringDataPersonaRepository springDataRepository;

    public JpaPersonaRepositoryAdapter(SpringDataPersonaRepository jpaRepository) {
        super(jpaRepository,
                domain -> DomainMapper.toEntity(domain),
                entity -> DomainMapper.toDomain(entity),
                PersonaEntity::getId,
                PersonaEntity::setId);
        this.springDataRepository = jpaRepository;
    }

    @Override
    public Persona save(Persona persona) {
        return DomainMapper.toDomain(springDataRepository.save(DomainMapper.toEntity(persona)));
    }

    @Override
    public Optional<Persona> findByNombre(String nombre) {
        return springDataRepository.findByNombre(nombre)
                .map(entity -> DomainMapper.toDomain(entity));
    }

    @Override
    public List<Persona> findAll() {
        return springDataRepository.findAll().stream()
                .map(entity -> DomainMapper.toDomain(entity))
                .collect(Collectors.toList());
    }
}
