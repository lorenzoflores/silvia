package es.jccm.sescam.silvia.infraestructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA de {@code domain.puestotrabajo.FrameworkInstalado}.
 *
 * El dominio no modela el id de su puesto de trabajo padre; por eso la FK se
 * guarda como un Long escalar. El adaptador puede recibirlo como parametro
 * extra (por ejemplo mediante el mapper sobrecargado) cuando haga falta.
 */
@Entity
@Table(name = "framework_instalado")
public class FrameworkInstaladoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "puesto_trabajo_id", nullable = false)
    private Long puestoTrabajoId;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "version", nullable = false)
    private String version;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPuestoTrabajoId() {
        return puestoTrabajoId;
    }

    public void setPuestoTrabajoId(Long puestoTrabajoId) {
        this.puestoTrabajoId = puestoTrabajoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
