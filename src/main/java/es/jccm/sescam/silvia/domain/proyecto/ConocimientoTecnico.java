package es.jccm.sescam.silvia.domain.proyecto;

import java.util.ArrayList;
import java.util.List;

public class ConocimientoTecnico {
    private Long id;
    private List<String> lenguajes;
    private List<String> frameworks;
    private String baseDatos;

    public ConocimientoTecnico() {
        this.lenguajes = new ArrayList<>();
        this.frameworks = new ArrayList<>();
    }

    public ConocimientoTecnico(List<String> lenguajes, List<String> frameworks, String baseDatos) {
        this.lenguajes = lenguajes;
        this.frameworks = frameworks;
        this.baseDatos = baseDatos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public List<String> getLenguajes() { return lenguajes; }
    public void setLenguajes(List<String> lenguajes) { this.lenguajes = lenguajes; }
    public List<String> getFrameworks() { return frameworks; }
    public void setFrameworks(List<String> frameworks) { this.frameworks = frameworks; }
    public String getBaseDatos() { return baseDatos; }
    public void setBaseDatos(String baseDatos) { this.baseDatos = baseDatos; }
}
