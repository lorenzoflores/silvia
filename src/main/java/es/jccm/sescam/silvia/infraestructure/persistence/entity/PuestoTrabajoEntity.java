package es.jccm.sescam.silvia.infraestructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA de {@code domain.puestotrabajo.PuestoTrabajo}.
 */
@Entity
@Table(name = "puesto_trabajo")
public class PuestoTrabajoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "sistema_operativo", nullable = false)
    private String sistemaOperativo;

    @Column(name = "version_so", nullable = false)
    private String versionSO;

    @Column(name = "ip", nullable = false)
    private String ip;

    /**
     * Los frameworks se persisten por separado en {@code framework_instalado}
     * (con la FK escalar puesto_trabajo_id) a traves de su propio adaptador.
     */
    @Transient
    private List<FrameworkInstaladoEntity> frameworksInstalados = new ArrayList<>();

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

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public List<FrameworkInstaladoEntity> getFrameworksInstalados() {
        return frameworksInstalados;
    }

    public void setFrameworksInstalados(List<FrameworkInstaladoEntity> frameworksInstalados) {
        this.frameworksInstalados = frameworksInstalados;
    }
}
