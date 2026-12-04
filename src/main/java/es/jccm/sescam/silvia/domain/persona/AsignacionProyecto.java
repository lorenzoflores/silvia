package es.jccm.sescam.silvia.domain.persona;

import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import jakarta.validation.constraints.NotNull;

public class AsignacionProyecto {
    private Long id;

    @NotNull(message = "La persona es obligatoria")
    private Persona persona;

    @NotNull(message = "El proyecto es obligatorio")
    private Proyecto proyecto;

    public AsignacionProyecto() {
    }

    public AsignacionProyecto(Persona persona, Proyecto proyecto) {
        this.persona = persona;
        this.proyecto = proyecto;
        if (persona != null) {
            persona.addAsignacion(this);
        }
        if (proyecto != null) {
            proyecto.addAsignacion(this);
        }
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
