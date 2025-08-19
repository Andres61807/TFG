package com.mycompany.tfg.entities;

import java.io.Serializable;
public class LibroAutor implements Serializable {

    private LibroAutorId libroAutorId;
    private Autor autor;
    private Libro libro;

    public LibroAutor() {
    }

    public LibroAutor(Autor autor, Libro libro,LibroAutorId libroAutorId) {
        this.libroAutorId=libroAutorId;
        this.autor = autor;
        this.libro = libro;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public LibroAutorId getLibroAutorId() {
        return libroAutorId;
    }

    public void setLibroAutorId(LibroAutorId libroAutorId) {
        this.libroAutorId = libroAutorId;
    }
    
}
