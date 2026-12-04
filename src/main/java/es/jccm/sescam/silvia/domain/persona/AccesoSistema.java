package es.jccm.sescam.silvia.domain.persona;

public class AccesoSistema {
    private Long id;
    private String sistema;        
    private String grupoFuncional;  

    public AccesoSistema(String sistema, String grupoFuncional) {
        this.sistema = sistema;
        this.grupoFuncional = grupoFuncional;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
