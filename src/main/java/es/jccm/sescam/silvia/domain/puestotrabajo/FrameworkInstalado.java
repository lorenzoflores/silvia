package es.jccm.sescam.silvia.domain.puestotrabajo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class FrameworkInstalado {
    private Long id;

    @NotNull(message = "El puesto de trabajo es obligatorio")
    private PuestoTrabajo puestoTrabajo;

    @NotBlank(message = "El nombre del framework es obligatorio")
    @Size(max = 255, message = "El nombre no puede superar 255 caracteres")
    private String nombre;

    @NotBlank(message = "La version del framework es obligatoria")
    @Size(max = 50, message = "La version no puede superar 50 caracteres")
    private String version;

    public FrameworkInstalado() {
    }

    public FrameworkInstalado(String nombre, String version) {
        this.nombre = nombre;
        this.version = version;
    }

    public FrameworkInstalado(PuestoTrabajo puestoTrabajo, String nombre, String version) {
        this.puestoTrabajo = puestoTrabajo;
        this.nombre = nombre;
        this.version = version;
    }
     public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PuestoTrabajo getPuestoTrabajo() {
        return puestoTrabajo;
    }

    public void setPuestoTrabajo(PuestoTrabajo puestoTrabajo) {
        this.puestoTrabajo = puestoTrabajo;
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

    @Override
    public String toString() {
        return nombre + " " + version;
    }
}
