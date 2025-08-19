package com.mycompany.tfg.entities;

import java.io.Serializable;

public class LibroEditorialId implements Serializable {

  
    private Long idEditorial;
    private Long idLibro;

    public LibroEditorialId() {
    }

    public LibroEditorialId(Long idEditorial, Long idLibro) {
        this.idEditorial = idEditorial;
        this.idLibro = idLibro;
    }

    public Long getIdEditorial() {
        return idEditorial;
    }

    public void setIdEditorial(Long idEditorial) {
        this.idEditorial = idEditorial;
    }

    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }
    
}
