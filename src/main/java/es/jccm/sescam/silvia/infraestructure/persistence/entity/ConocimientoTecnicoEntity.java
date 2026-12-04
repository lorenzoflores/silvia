package es.jccm.sescam.silvia.infraestructure.persistence.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA de {@code domain.proyecto.ConocimientoTecnico}.
 */
@Entity
@Table(name = "conocimiento_tecnico")
public class ConocimientoTecnicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ElementCollection
    @CollectionTable(name = "conocimiento_tecnico_lenguaje",
            joinColumns = @JoinColumn(name = "conocimiento_tecnico_id"))
    @Column(name = "nombre")
    private List<String> lenguajes = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "conocimiento_tecnico_framework",
            joinColumns = @JoinColumn(name = "conocimiento_tecnico_id"))
    @Column(name = "nombre")
    private List<String> frameworks = new ArrayList<>();

    @Column(name = "base_datos")
    private String baseDatos;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<String> getLenguajes() {
        return lenguajes;
    }

    public void setLenguajes(List<String> lenguajes) {
        this.lenguajes = lenguajes;
    }

    public List<String> getFrameworks() {
        return frameworks;
    }

    public void setFrameworks(List<String> frameworks) {
        this.frameworks = frameworks;
    }

    public String getBaseDatos() {
        return baseDatos;
    }

    public void setBaseDatos(String baseDatos) {
        this.baseDatos = baseDatos;
    }
}
