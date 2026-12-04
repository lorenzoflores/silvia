package es.jccm.sescam.silvia.domain.puestotrabajo;

import java.util.List;

public class PuestoTrabajo {
    private Long id;
    private String sistemaOperativo;
    private String versionSO;
    private List<FrameworkInstalado> frameworksInstalados;
    private String ip;

    public PuestoTrabajo(String sistemaOperativo, String versionSO, List<FrameworkInstalado> frameworksInstalados, String ip) {
        this.sistemaOperativo = sistemaOperativo;
        this.versionSO = versionSO;
        this.frameworksInstalados = frameworksInstalados;
        this.ip = ip;
    }
     public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public String getVersionSO() {
        return versionSO;
    }

    public void setVersionSO(String versionSO) {
        this.versionSO = versionSO;
    }

    public List<FrameworkInstalado> getFrameworksInstalados() {
        return frameworksInstalados;
    }

    public void setFrameworksInstalados(List<FrameworkInstalado> frameworksInstalados) {
        this.frameworksInstalados = frameworksInstalados;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    @Override
    public String toString() {
        return sistemaOperativo + " " + versionSO + ", Frameworks " + frameworksInstalados + ", IP " + ip;
    }
}
