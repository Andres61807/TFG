package com.mycompany.tfg.entities;

import java.io.Serializable;

public class LibroEditorial implements Serializable {

    private String fechaAlta;
    private Editorial editorial;
    private Libro libro;
    private double ingresos;
    private boolean activo;
    private String fechaBaja;
    public LibroEditorial() {
    }
    public LibroEditorial(String fechaAlta, Editorial editorial, Libro libro, double ingresos, boolean activo,
            String fechaBaja) {
        this.fechaAlta = fechaAlta;
        this.editorial = editorial;
        this.libro = libro;
        this.ingresos = ingresos;
        this.activo = activo;
        this.fechaBaja = fechaBaja;
    }
    public String getFechaAlta() {
        return fechaAlta;
    }
    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }
    public Editorial getEditorial() {
        return editorial;
    }
    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }
    public Libro getLibro() {
        return libro;
    }
    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    public double getIngresos() {
        return ingresos;
    }
    public void setIngresos(double ingresos) {
        this.ingresos = ingresos;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public String getFechaBaja() {
        return fechaBaja;
    }
    public void setFechaBaja(String fechaBaja) {
        this.fechaBaja = fechaBaja;
    }
    
}
