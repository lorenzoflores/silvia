package es.jccm.sescam.silvia.domain.persona;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AccesoSistema {
    private Long id;

    @NotNull(message = "La persona es obligatoria")
    private Persona persona;

    @NotBlank(message = "El sistema es obligatorio")
    @Size(max = 100, message = "El sistema no puede superar 100 caracteres")
    private String sistema;

    @NotBlank(message = "El grupo funcional es obligatorio")
    @Size(max = 100, message = "El grupo funcional no puede superar 100 caracteres")
    private String grupoFuncional;

    public AccesoSistema() {
    }

    public AccesoSistema(String sistema, String grupoFuncional) {
        this.sistema = sistema;
        this.grupoFuncional = grupoFuncional;
    }

    public AccesoSistema(Persona persona, String sistema, String grupoFuncional) {
        this.persona = persona;
        this.sistema = sistema;
        this.grupoFuncional = grupoFuncional;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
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

    @Override
    public String toString() {
        return sistema + " (grupo: " + grupoFuncional + ")";
    }
}
