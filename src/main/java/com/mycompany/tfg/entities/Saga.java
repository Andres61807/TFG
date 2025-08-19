package com.mycompany.tfg.entities;

import java.io.Serializable;
import java.util.List;
public class Saga implements Serializable {

    private Long idSaga;
    private String saga;
    private List<Libro> Libros;

    public Saga() {
    }

    public Saga(Long idSaga, String nombreSaga, List<Libro> libros) {
        this.idSaga = idSaga;
        this.saga = nombreSaga;
        Libros = libros;
    }

    public Long getIdSaga() {
        return idSaga;
    }

    public void setIdSaga(Long idSaga) {
        this.idSaga = idSaga;
    }

    public String getSaga() {
        return saga;
    }

    public void setSaga(String nombreSaga) {
        this.saga = nombreSaga;
    }

    public List<Libro> getLibros() {
        return Libros;
    }

    public void setLibros(List<Libro> libros) {
        Libros = libros;
    }
    
}
