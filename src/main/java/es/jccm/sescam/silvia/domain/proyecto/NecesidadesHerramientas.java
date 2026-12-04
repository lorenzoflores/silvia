package es.jccm.sescam.silvia.domain.proyecto;

public class NecesidadesHerramientas {
    private Long id;
    private String ide;
    private String gestorProyecto;
    private String configuracionMaven;
    private String visorBaseDatos;

    public NecesidadesHerramientas() {
    }

    public NecesidadesHerramientas(String ide, String gestorProyecto,
                                   String configuracionMaven, String visorBaseDatos) {
        this.ide = ide;
        this.gestorProyecto = gestorProyecto;
        this.configuracionMaven = configuracionMaven;
        this.visorBaseDatos = visorBaseDatos;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIde() { return ide; }
    public void setIde(String ide) { this.ide = ide; }
    public String getGestorProyecto() { return gestorProyecto; }
    public void setGestorProyecto(String gestorProyecto) { this.gestorProyecto = gestorProyecto; }
    public String getConfiguracionMaven() { return configuracionMaven; }
    public void setConfiguracionMaven(String configuracionMaven) { this.configuracionMaven = configuracionMaven; }
    public String getVisorBaseDatos() { return visorBaseDatos; }
    public void setVisorBaseDatos(String visorBaseDatos) { this.visorBaseDatos = visorBaseDatos; }
}
