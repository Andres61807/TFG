package com.mycompany.tfg.entities;

import java.io.Serializable;
import java.util.Date;

public class Deseado implements Serializable {

    private static final long serialVersionUID = 1L;
    protected DeseadoPK deseadoPK;
    private Date fechaRegistro;
    private Libro libro;
    private Usuario usuario;

    public Deseado() {
    }

    public Deseado(DeseadoPK deseadoPK) {
        this.deseadoPK = deseadoPK;
    }

    public Deseado(DeseadoPK deseadoPK, Date fechaRegistro) {
        this.deseadoPK = deseadoPK;
        this.fechaRegistro = fechaRegistro;
    }

    public Deseado(int idFkUsuario, String idFkLibro) {
        this.deseadoPK = new DeseadoPK(idFkUsuario, idFkLibro);
    }

    public DeseadoPK getDeseadoPK() {
        return deseadoPK;
    }

    public void setDeseadoPK(DeseadoPK deseadoPK) {
        this.deseadoPK = deseadoPK;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (deseadoPK != null ? deseadoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Deseado)) {
            return false;
        }
        Deseado other = (Deseado) object;
        if ((this.deseadoPK == null && other.deseadoPK != null) || 
            (this.deseadoPK != null && !this.deseadoPK.equals(other.deseadoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tutienda.libros.api.models.Deseado[ deseadoPK=" + deseadoPK + " ]";
    }
}