package com.mycompany.tfg.entities;

public class libroIdiomaId {

    private Long idLibro;
    private Long idIdioma;
    public libroIdiomaId() {
    }
    public libroIdiomaId(Long idLibro, Long idIdioma) {
        this.idLibro = idLibro;
        this.idIdioma = idIdioma;
    }
    public Long getIdLibro() {
        return idLibro;
    }
    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }
    public Long getIdIdioma() {
        return idIdioma;
    }
    public void setIdIdioma(Long idIdioma) {
        this.idIdioma = idIdioma;
    }

    
}
