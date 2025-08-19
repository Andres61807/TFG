package com.mycompany.tfg.entities;

import java.io.Serializable;
import java.util.List;


/**
 *
 * Andres
 */

public class Editorial implements Serializable {

    private Long id;
    private String nombre;
    private String direccion;
    private String correo;
    private String telefono;
    private String contacto;
    private String web;
    private Usuario usuario;
    private List<LibroEditorial> Libros;
    private String nif;

    public Editorial() {
    }

    public Editorial(Long idEditorial, String nombre, String direccion, String correo, String telefono, String nif ) {
        this.id = idEditorial;
        this.nombre = nombre;
        this.direccion = direccion;
        this.correo = correo;
        this.telefono = telefono;
        this.nif=nif;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long idEditorial) {
        this.id = idEditorial;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario idFkUsuario) {
        this.usuario = idFkUsuario;
    }

    public List<LibroEditorial> getLibros() {
        return Libros;
    }

    public void setLibros(List<LibroEditorial> libroEditCollection) {
        this.Libros = libroEditCollection;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }
    
}
