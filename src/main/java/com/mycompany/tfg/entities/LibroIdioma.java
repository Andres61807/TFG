package com.mycompany.tfg.entities;

public class LibroIdioma {

    private libroIdiomaId LibroIdiomaId;
    private Libro libro;
    private Idioma idioma;
    public LibroIdioma() {
    }
    public LibroIdioma(libroIdiomaId libroIdiomaId, Libro libro, Idioma idioma) {
        LibroIdiomaId = libroIdiomaId;
        this.libro = libro;
        this.idioma = idioma;
    }
    public libroIdiomaId getLibroIdiomaId() {
        return LibroIdiomaId;
    }
    public void setLibroIdiomaId(libroIdiomaId libroIdiomaId) {
        LibroIdiomaId = libroIdiomaId;
    }
    public Libro getLibro() {
        return libro;
    }
    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    public Idioma getIdioma() {
        return idioma;
    }
    public void setIdioma(Idioma idioma) {
        this.idioma = idioma;
    }
    
}
