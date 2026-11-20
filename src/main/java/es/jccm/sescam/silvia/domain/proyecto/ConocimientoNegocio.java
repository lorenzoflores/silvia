package es.jccm.sescam.silvia.domain.proyecto;

import java.util.List;

public class ConocimientoNegocio {
    private String urlTaiga;
    private String urlAtispedia;
    private List<String> gestoresDocumentales;

    public ConocimientoNegocio(String urlTaiga, String urlAtispedia, List<String> gestoresDocumentales) {
        this.urlTaiga = urlTaiga;
        this.urlAtispedia = urlAtispedia;
        this.gestoresDocumentales = gestoresDocumentales;
    }

    public String getUrlTaiga() { return urlTaiga; }
    public void setUrlTaiga(String urlTaiga) { this.urlTaiga = urlTaiga; }
    public String getUrlAtispedia() { return urlAtispedia; }
    public void setUrlAtispedia(String urlAtispedia) { this.urlAtispedia = urlAtispedia; }
    public List<String> getGestoresDocumentales() { return gestoresDocumentales; }
    public void setGestoresDocumentales(List<String> gestoresDocumentales) { this.gestoresDocumentales = gestoresDocumentales; }
}
