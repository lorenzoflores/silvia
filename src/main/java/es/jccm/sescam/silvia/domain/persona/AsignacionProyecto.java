package es.jccm.sescam.silvia.domain.persona;

import es.jccm.sescam.silvia.domain.proyecto.Proyecto;

public class AsignacionProyecto {
    private Long id;
    private Persona persona;
    private Proyecto proyecto;

    public AsignacionProyecto(Persona persona, Proyecto proyecto) {
        this.persona = persona;
        this.proyecto = proyecto;
        persona.addAsignacion(this);
        proyecto.addAsignacion(this);
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Persona getPersona() { return persona; }
    public void setPersona(Persona persona) { this.persona = persona; }
    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto proyecto) { this.proyecto = proyecto; }
}
