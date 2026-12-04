package es.jccm.sescam.silvia.domain.persona;

import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;

import java.util.ArrayList;
import java.util.List;

public class Persona {
    private Long id;
    private String nombre;
    private Empresa empresa;
    private PuestoTrabajo puestoTrabajo;
    private List<AccesoSistema> accesos = new ArrayList<>();
    private List<AsignacionProyecto> asignaciones = new ArrayList<>();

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
