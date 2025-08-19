package com.mycompany.tfg.entities;

import java.io.Serializable;
import java.util.List;



public class Biblioteca implements Serializable {

    
    private Long id;
    private String ultimoRegistro;
    private List<LibroBiblioteca> libros;
    private Usuario usuario;

    public Biblioteca() {
    }

    public Biblioteca(Long idBiblioteca) {
        this.id = idBiblioteca;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long idBiblioteca) {
        this.id = idBiblioteca;
    }

    public String getUltimoRegistro() {
        return ultimoRegistro;
    }

    public void setUltimoRegistro(String ultimoRegistro) {
        this.ultimoRegistro = ultimoRegistro;
    }

    public List<LibroBiblioteca> getLibros() {
        return libros;
    }

    public void setLibros(List<LibroBiblioteca> biblioLibroCollection) {
        this.libros = biblioLibroCollection;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario idFkUsuario) {
        this.usuario = idFkUsuario;
    }

}