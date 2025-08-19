package com.mycompany.tfg.entities;

import java.io.Serializable;

public class LibroGenero implements Serializable{

    private LibroGeneroId libroGeneroId;
    private Libro libro;
    private Genero genero;
    public LibroGenero() {
    }
    public LibroGenero(LibroGeneroId libroGeneroId, Libro libro, Genero genero) {
        this.libroGeneroId = libroGeneroId;
        this.libro = libro;
        this.genero = genero;
    }
    public LibroGeneroId getLibroGeneroId() {
        return libroGeneroId;
    }
    public void setLibroGeneroId(LibroGeneroId libroGeneroId) {
        this.libroGeneroId = libroGeneroId;
    }
    public Libro getLibro() {
        return libro;
    }
    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    public Genero getGenero() {
        return genero;
    }
    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    
}
