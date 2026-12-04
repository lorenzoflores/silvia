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
 * Entidad JPA de {@code domain.proyecto.ConocimientoNegocio}.
 */
@Entity
@Table(name = "conocimiento_negocio")
public class ConocimientoNegocioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "url_taiga")
    private String urlTaiga;

    @Column(name = "url_atispedia")
    private String urlAtispedia;

    @ElementCollection
    @CollectionTable(name = "conocimiento_negocio_gestor_documental",
            joinColumns = @JoinColumn(name = "conocimiento_negocio_id"))
    @Column(name = "nombre")
    private List<String> gestoresDocumentales = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrlTaiga() {
        return urlTaiga;
    }

    public void setUrlTaiga(String urlTaiga) {
        this.urlTaiga = urlTaiga;
    }

    public String getUrlAtispedia() {
        return urlAtispedia;
    }

    public void setUrlAtispedia(String urlAtispedia) {
        this.urlAtispedia = urlAtispedia;
    }

    public List<String> getGestoresDocumentales() {
        return gestoresDocumentales;
    }

    public void setGestoresDocumentales(List<String> gestoresDocumentales) {
        this.gestoresDocumentales = gestoresDocumentales;
    }
}
