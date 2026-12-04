package es.jccm.sescam.silvia.domain.proyecto;

import java.util.ArrayList;
import java.util.List;

public class NecesidadesAcceso {
    private Long id;
    private List<String> accesos;            // VPN, LDAP, OpenShift, GitLab
    private List<String> gruposFuncionales;  // grupos que dan esos accesos (SMAX)

    public NecesidadesAcceso() {
        this.accesos = new ArrayList<>();
        this.gruposFuncionales = new ArrayList<>();
    }

    public NecesidadesAcceso(List<String> accesos, List<String> gruposFuncionales) {
        this.accesos = accesos;
        this.gruposFuncionales = gruposFuncionales;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<String> getAccesos() { return accesos; }
    public void setAccesos(List<String> accesos) { this.accesos = accesos; }
    public List<String> getGruposFuncionales() { return gruposFuncionales; }
    public void setGruposFuncionales(List<String> gruposFuncionales) { this.gruposFuncionales = gruposFuncionales; }
}
