package es.jccm.sescam.silvia.domain.proyecto;

import java.util.ArrayList;
import java.util.List;

public class ConocimientoNegocio {
    private Long id;
    private String urlTaiga;
    private String urlAtispedia;
    private List<String> gestoresDocumentales;

    public ConocimientoNegocio() {
        this.gestoresDocumentales = new ArrayList<>();
    }

    public ConocimientoNegocio(String urlTaiga, String urlAtispedia, List<String> gestoresDocumentales) {
        this.urlTaiga = urlTaiga;
        this.urlAtispedia = urlAtispedia;
        this.gestoresDocumentales = gestoresDocumentales;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrlTaiga() { return urlTaiga; }
    public void setUrlTaiga(String urlTaiga) { this.urlTaiga = urlTaiga; }
    public String getUrlAtispedia() { return urlAtispedia; }
    public void setUrlAtispedia(String urlAtispedia) { this.urlAtispedia = urlAtispedia; }
    public List<String> getGestoresDocumentales() { return gestoresDocumentales; }
    public void setGestoresDocumentales(List<String> gestoresDocumentales) { this.gestoresDocumentales = gestoresDocumentales; }
}
