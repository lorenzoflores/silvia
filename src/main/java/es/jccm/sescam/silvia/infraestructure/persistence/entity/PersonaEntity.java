package es.jccm.sescam.silvia.infraestructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA de {@code domain.persona.Persona}.
 *
 * El dominio no modela los ids de empresa ni de puesto de trabajo; se guardan
 * como Long escalares y el adaptador puede recibirlos como parametros extra.
 */
@Entity
@Table(name = "persona")
public class PersonaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "empresa_id", nullable = false)
    private Long empresaId;

    @Column(name = "puesto_trabajo_id", nullable = false)
    private Long puestoTrabajoId;

    /** Los accesos y asignaciones se persisten en sus propias tablas/adaptadores. */
    @Transient
    private List<AccesoSistemaEntity> accesos = new ArrayList<>();

    @Transient
    private List<AsignacionProyectoEntity> asignaciones = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(Long empresaId) {
        this.empresaId = empresaId;
    }

    public Long getPuestoTrabajoId() {
        return puestoTrabajoId;
    }

    public void setPuestoTrabajoId(Long puestoTrabajoId) {
        this.puestoTrabajoId = puestoTrabajoId;
    }

    public List<AccesoSistemaEntity> getAccesos() {
        return accesos;
    }

    public void setAccesos(List<AccesoSistemaEntity> accesos) {
        this.accesos = accesos;
    }

    public List<AsignacionProyectoEntity> getAsignaciones() {
        return asignaciones;
    }

    public void setAsignaciones(List<AsignacionProyectoEntity> asignaciones) {
        this.asignaciones = asignaciones;
    }
}
