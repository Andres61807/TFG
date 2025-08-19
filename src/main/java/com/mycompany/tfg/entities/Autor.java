package com.mycompany.tfg.entities;

import java.io.Serializable;

import java.util.List;

public class Autor implements Serializable {

    private Long idAutor;
    private String nombreCompleto;
    private List<LibroAutor> libros;

    public Autor() {
    }

    public Autor(Long idAutor) {
        this.idAutor = idAutor;
    }

    public Long getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(Long idAutor) {
        this.idAutor = idAutor;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombre) {
        this.nombreCompleto = nombre;
    }


    public List<LibroAutor> getLibros() {
        return libros;
    }

    public void setLibros(List<LibroAutor> libroAutorCollection) {
        this.libros = libroAutorCollection;
    }

   
}