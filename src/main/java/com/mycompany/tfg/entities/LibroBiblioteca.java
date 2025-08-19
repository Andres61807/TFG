package com.mycompany.tfg.entities;

import java.io.Serializable;


public class LibroBiblioteca implements Serializable {
    
    private LibroBibliotecaId libroBibliotecaId;
    private String fechaCompra;
    private double precio;
    private Biblioteca biblioteca;
    private Libro libro;

    public LibroBiblioteca() {
    }

    public LibroBiblioteca(LibroBibliotecaId libroBibliotecaId, String fechaCompra, double precio,
            Biblioteca biblioteca, Libro libro) {
        this.libroBibliotecaId = libroBibliotecaId;
        this.fechaCompra = fechaCompra;
        this.precio = precio;
        this.biblioteca = biblioteca;
        this.libro = libro;
    }

    public LibroBibliotecaId getLibroBibliotecaId() {
        return libroBibliotecaId;
    }

    public void setLibroBibliotecaId(LibroBibliotecaId libroBibliotecaId) {
        this.libroBibliotecaId = libroBibliotecaId;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Biblioteca getBiblioteca() {
        return biblioteca;
    }

    public void setBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    
}