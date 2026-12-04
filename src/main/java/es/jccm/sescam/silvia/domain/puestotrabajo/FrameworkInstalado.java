package es.jccm.sescam.silvia.domain.puestotrabajo;

public class FrameworkInstalado {
    private Long id;
    private String nombre;
    private String version;

    public FrameworkInstalado(String nombre, String version) {
        this.nombre = nombre;
        this.version = version;
    }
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
