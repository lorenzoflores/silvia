package es.jccm.sescam.silvia.domain.proyecto;

import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class Proyecto {
    private Long id;

    @NotBlank(message = "El nombre del proyecto es obligatorio")
    @Size(max = 255, message = "El nombre no puede superar 255 caracteres")
    private String nombre;

    @NotNull(message = "El conocimiento de negocio es obligatorio")
    private ConocimientoNegocio conocimientoNegocio;

    @NotNull(message = "El conocimiento tecnico es obligatorio")
    private ConocimientoTecnico conocimientoTecnico;

    @NotNull(message = "Las necesidades de acceso son obligatorias")
    private NecesidadesAcceso necesidadesAcceso;

    @NotNull(message = "Las necesidades de herramientas son obligatorias")
    private NecesidadesHerramientas necesidadesHerramientas;
    private List<AsignacionProyecto> asignaciones = new ArrayList<>();

    public Proyecto() {
    }

    public Proyecto(String nombre, ConocimientoNegocio conocimientoNegocio,
                    ConocimientoTecnico conocimientoTecnico,
                    NecesidadesAcceso necesidadesAcceso,
                    NecesidadesHerramientas necesidadesHerramientas) {
        this.nombre = nombre;
        this.conocimientoNegocio = conocimientoNegocio;
        this.conocimientoTecnico = conocimientoTecnico;
        this.necesidadesAcceso = necesidadesAcceso;
        this.necesidadesHerramientas = necesidadesHerramientas;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void addAsignacion(AsignacionProyecto asignacion) {
        asignaciones.add(asignacion);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ConocimientoNegocio getConocimientoNegocio() { return conocimientoNegocio; }
    public void setConocimientoNegocio(ConocimientoNegocio conocimientoNegocio) { this.conocimientoNegocio = conocimientoNegocio; }
    public ConocimientoTecnico getConocimientoTecnico() { return conocimientoTecnico; }
    public void setConocimientoTecnico(ConocimientoTecnico conocimientoTecnico) { this.conocimientoTecnico = conocimientoTecnico; }
    public NecesidadesAcceso getNecesidadesAcceso() { return necesidadesAcceso; }
    public void setNecesidadesAcceso(NecesidadesAcceso necesidadesAcceso) { this.necesidadesAcceso = necesidadesAcceso; }
    public NecesidadesHerramientas getNecesidadesHerramientas() { return necesidadesHerramientas; }
    public void setNecesidadesHerramientas(NecesidadesHerramientas necesidadesHerramientas) { this.necesidadesHerramientas = necesidadesHerramientas; }
    public List<AsignacionProyecto> getAsignaciones() { return asignaciones; }
    public void setAsignaciones(List<AsignacionProyecto> asignaciones) { this.asignaciones = asignaciones; }
}
