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
 * Entidad JPA de {@code domain.proyecto.Proyecto}.
 *
 * El dominio no modela los ids de conocimiento de negocio, conocimiento
 * tecnico, necesidades de acceso ni necesidades de herramientas; se guardan
 * como Long escalares que el adaptador puede recibir como parametros extra.
 */
@Entity
@Table(name = "proyecto")
public class ProyectoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "conocimiento_negocio_id", nullable = false)
    private Long conocimientoNegocioId;

    @Column(name = "conocimiento_tecnico_id", nullable = false)
    private Long conocimientoTecnicoId;

    @Column(name = "necesidades_acceso_id", nullable = false)
    private Long necesidadesAccesoId;

    @Column(name = "necesidades_herramientas_id", nullable = false)
    private Long necesidadesHerramientasId;

    /** Las asignaciones se persisten en su propia tabla/adaptador. */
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

    public Long getConocimientoNegocioId() {
        return conocimientoNegocioId;
    }

    public void setConocimientoNegocioId(Long conocimientoNegocioId) {
        this.conocimientoNegocioId = conocimientoNegocioId;
    }

    public Long getConocimientoTecnicoId() {
        return conocimientoTecnicoId;
    }

    public void setConocimientoTecnicoId(Long conocimientoTecnicoId) {
        this.conocimientoTecnicoId = conocimientoTecnicoId;
    }

    public Long getNecesidadesAccesoId() {
        return necesidadesAccesoId;
    }

    public void setNecesidadesAccesoId(Long necesidadesAccesoId) {
        this.necesidadesAccesoId = necesidadesAccesoId;
    }

    public Long getNecesidadesHerramientasId() {
        return necesidadesHerramientasId;
    }

    public void setNecesidadesHerramientasId(Long necesidadesHerramientasId) {
        this.necesidadesHerramientasId = necesidadesHerramientasId;
    }

    public List<AsignacionProyectoEntity> getAsignaciones() {
        return asignaciones;
    }

    public void setAsignaciones(List<AsignacionProyectoEntity> asignaciones) {
        this.asignaciones = asignaciones;
    }
}
