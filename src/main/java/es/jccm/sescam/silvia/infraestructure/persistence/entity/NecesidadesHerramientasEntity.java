package es.jccm.sescam.silvia.infraestructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA de {@code domain.proyecto.NecesidadesHerramientas}.
 */
@Entity
@Table(name = "necesidades_herramientas")
public class NecesidadesHerramientasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "ide")
    private String ide;

    @Column(name = "gestor_proyecto")
    private String gestorProyecto;

    @Column(name = "configuracion_maven")
    private String configuracionMaven;

    @Column(name = "visor_base_datos")
    private String visorBaseDatos;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIde() {
        return ide;
    }

    public void setIde(String ide) {
        this.ide = ide;
    }

    public String getGestorProyecto() {
        return gestorProyecto;
    }

    public void setGestorProyecto(String gestorProyecto) {
        this.gestorProyecto = gestorProyecto;
    }

    public String getConfiguracionMaven() {
        return configuracionMaven;
    }

    public void setConfiguracionMaven(String configuracionMaven) {
        this.configuracionMaven = configuracionMaven;
    }

    public String getVisorBaseDatos() {
        return visorBaseDatos;
    }

    public void setVisorBaseDatos(String visorBaseDatos) {
        this.visorBaseDatos = visorBaseDatos;
    }
}
