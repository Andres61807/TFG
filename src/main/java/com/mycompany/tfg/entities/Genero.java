package com.mycompany.tfg.entities;

import java.io.Serializable;
import java.util.List;


public class Genero implements Serializable {

    private Long idGenero;
    private String genero;
    private List<Libro> libros;

    public Genero() {
    }

    public Genero(Long idGenero) {
        this.idGenero = idGenero;
    }

    public Long getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(Long idGenero) {
        this.idGenero = idGenero;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libroCollection) {
        this.libros = libroCollection;
    }
}
