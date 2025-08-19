package com.mycompany.tfg.entities;

import java.io.Serializable;

public class LibroBibliotecaId implements Serializable {

    private Long idBiblioteca;
    private Long idLibro;

    public LibroBibliotecaId() {
    }

    public LibroBibliotecaId(Long idBiblioteca, Long idLibro) {
        this.idBiblioteca = idBiblioteca;
        this.idLibro = idLibro;
    }

    public Long getIdBiblioteca() {
        return idBiblioteca;
    }

    public void setIdBiblioteca(Long idBiblioteca) {
        this.idBiblioteca = idBiblioteca;
    }

    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idBiblioteca == null) ? 0 : idBiblioteca.hashCode());
        result = prime * result + ((idLibro == null) ? 0 : idLibro.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        LibroBibliotecaId other = (LibroBibliotecaId) obj;
        if (idBiblioteca == null) {
            if (other.idBiblioteca != null)
                return false;
        } else if (!idBiblioteca.equals(other.idBiblioteca))
            return false;
        if (idLibro == null) {
            if (other.idLibro != null)
                return false;
        } else if (!idLibro.equals(other.idLibro))
            return false;
        return true;
    }
    
    
}