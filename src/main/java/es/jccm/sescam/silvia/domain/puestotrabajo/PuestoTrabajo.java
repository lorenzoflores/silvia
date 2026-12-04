package es.jccm.sescam.silvia.domain.puestotrabajo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public class PuestoTrabajo {
    private Long id;

    @NotBlank(message = "El sistema operativo es obligatorio")
    @Size(max = 100, message = "El sistema operativo no puede superar 100 caracteres")
    private String sistemaOperativo;

    @NotBlank(message = "La version del sistema operativo es obligatoria")
    @Size(max = 50, message = "La version del sistema operativo no puede superar 50 caracteres")
    private String versionSO;

    private List<FrameworkInstalado> frameworksInstalados;

    @NotBlank(message = "La IP es obligatoria")
    @Size(max = 45, message = "La IP no puede superar 45 caracteres")
    private String ip;

    public PuestoTrabajo() {
        this.frameworksInstalados = new java.util.ArrayList<>();
    }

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
