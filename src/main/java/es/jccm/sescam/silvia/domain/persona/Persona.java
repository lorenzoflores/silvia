package es.jccm.sescam.silvia.domain.persona;

import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class Persona {
    private Long id;

    @NotBlank(message = "El nombre de la persona es obligatorio")
    @Size(max = 255, message = "El nombre no puede superar 255 caracteres")
    private String nombre;

    @NotNull(message = "La empresa es obligatoria")
    private Empresa empresa;

    @NotNull(message = "El puesto de trabajo es obligatorio")
    private PuestoTrabajo puestoTrabajo;
    private List<AccesoSistema> accesos = new ArrayList<>();
    private List<AsignacionProyecto> asignaciones = new ArrayList<>();

    public Persona() {
    }

    public Persona(String nombre, Empresa empresa, PuestoTrabajo puestoTrabajo) {
        this.nombre = nombre;
        this.empresa = empresa;
        this.puestoTrabajo = puestoTrabajo;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void addAcceso(AccesoSistema acceso) {
        accesos.add(acceso);
    }

    public void addAsignacion(AsignacionProyecto asignacion) {
        asignaciones.add(asignacion);
    }

    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Empresa getEmpresa() {
        return empresa;
    }
    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
    public PuestoTrabajo getPuestoTrabajo() {
        return puestoTrabajo; 
    }
    public void setPuestoTrabajo(PuestoTrabajo puestoTrabajo) {
        this.puestoTrabajo = puestoTrabajo;
    }
    public List<AccesoSistema> getAccesos() { 
        return accesos; 
    }
    public void setAccesos(List<AccesoSistema> accesos) {
        this.accesos = accesos;
    }
    public List<AsignacionProyecto> getAsignaciones() {
        return asignaciones; 
    }
    public void setAsignaciones(List<AsignacionProyecto> asignaciones) {
        this.asignaciones = asignaciones;
    }
}
