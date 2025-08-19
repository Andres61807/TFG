package com.mycompany.tfg.entities;

import java.io.Serializable;
import java.util.List;

public class Idioma implements Serializable {

    private Long idIdioma;
    private String idioma;
    private List<Libro> libros;

    public Idioma() {
    }

    public Idioma(Long idIdioma) {
        this.idIdioma = idIdioma;
    }

    public Long getIdIdioma() {
        return idIdioma;
    }

    public void setIdIdioma(Long idIdioma) {
        this.idIdioma = idIdioma;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libroCollection) {
        this.libros = libroCollection;
    }

}
