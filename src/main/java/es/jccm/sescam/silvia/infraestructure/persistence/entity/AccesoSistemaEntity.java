package es.jccm.sescam.silvia.infraestructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA de {@code domain.persona.AccesoSistema}.
 *
 * El dominio no modela el id de la persona padre; se guarda como Long escalar
 * y el adaptador puede recibirlo como parametro extra si hace falta.
 */
@Entity
@Table(name = "acceso_sistema")
public class AccesoSistemaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "persona_id", nullable = false)
    private Long personaId;

    @Column(name = "sistema", nullable = false)
    private String sistema;

    @Column(name = "grupo_funcional", nullable = false)
    private String grupoFuncional;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPersonaId() {
        return personaId;
    }

    public void setPersonaId(Long personaId) {
        this.personaId = personaId;
    }

    public String getSistema() {
        return sistema;
    }

    public void setSistema(String sistema) {
        this.sistema = sistema;
    }

    public String getGrupoFuncional() {
        return grupoFuncional;
    }

    public void setGrupoFuncional(String grupoFuncional) {
        this.grupoFuncional = grupoFuncional;
    }
}
