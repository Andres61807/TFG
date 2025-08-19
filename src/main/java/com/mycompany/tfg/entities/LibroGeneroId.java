package com.mycompany.tfg.entities;

import java.io.Serializable;

public class LibroGeneroId implements Serializable{

    private Long libroId;
    private Long generoId;
    public LibroGeneroId() {
    }
    public LibroGeneroId(Long libroId, Long generoId) {
        this.libroId = libroId;
        this.generoId = generoId;
    }
    public Long getLibroId() {
        return libroId;
    }
    public void setLibroId(Long libroId) {
        this.libroId = libroId;
    }
    public Long getGeneroId() {
        return generoId;
    }
    public void setGeneroId(Long generoId) {
        this.generoId = generoId;
    }

    
}
