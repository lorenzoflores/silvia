package es.jccm.sescam.silvia.infraestructure.persistence.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA de {@code domain.proyecto.NecesidadesAcceso} (solo id en la
 * tabla principal; los datos estan en las tablas hijas).
 */
@Entity
@Table(name = "necesidades_acceso")
public class NecesidadesAccesoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ElementCollection
    @CollectionTable(name = "necesidades_acceso_acceso",
            joinColumns = @JoinColumn(name = "necesidades_acceso_id"))
    @Column(name = "nombre")
    private List<String> accesos = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "necesidades_acceso_grupo_funcional",
            joinColumns = @JoinColumn(name = "necesidades_acceso_id"))
    @Column(name = "nombre")
    private List<String> gruposFuncionales = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<String> getAccesos() {
        return accesos;
    }

    public void setAccesos(List<String> accesos) {
        this.accesos = accesos;
    }

    public List<String> getGruposFuncionales() {
        return gruposFuncionales;
    }

    public void setGruposFuncionales(List<String> gruposFuncionales) {
        this.gruposFuncionales = gruposFuncionales;
    }
}
