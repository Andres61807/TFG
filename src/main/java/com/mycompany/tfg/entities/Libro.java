package com.mycompany.tfg.entities;

import java.io.Serializable;
import java.util.List;


public class Libro implements Serializable {

    private Long idLibro;
    private String isbn;
    private String titulo;
    private String fechaPublicacion;
    private double precio;
    private int descuento;
    private boolean drm;
    private int nPaginas;
    private String sinopsis;
    private int nVotos;
    private double valoracion;
    private String urlibro;
    private String urlportada;
    private List<LibroGenero> generos;
    private List<LibroIdioma> idiomas;
    private Saga saga;
    private List<LibroAutor> autores;
    private List<LibroEditorial> editoriales;

    public Libro() {
    }

    public Libro(Long idLibro, String isbn, String titulo, String fechaPubli, double precio, int descuento, boolean drm,
            int nPaginas, String sinopsis, int nVotos, double valoracion, String urlibro, String urlportada,
            List<LibroGenero> generos, List<LibroIdioma> idiomas, Saga saga, List<LibroAutor> autores,
            List<LibroEditorial> editoriales) {
        this.idLibro = idLibro;
        this.isbn = isbn;
        this.titulo = titulo;
        this.fechaPublicacion = fechaPubli;
        this.precio = precio;
        this.descuento = descuento;
        this.drm = drm;
        this.nPaginas = nPaginas;
        this.sinopsis = sinopsis;
        this.nVotos = nVotos;
        this.valoracion = valoracion;
        this.urlibro = urlibro;
        this.urlportada = urlportada;
        this.generos = generos;
        this.idiomas = idiomas;
        this.saga = saga;
        this.autores = autores;
        this.editoriales = editoriales;
    }

    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPubli) {
        this.fechaPublicacion = fechaPubli;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getDescuento() {
        return descuento;
    }

    public void setDescuento(int descuento) {
        this.descuento = descuento;
    }

    public boolean isDrm() {
        return drm;
    }

    public void setDrm(boolean drm) {
        this.drm = drm;
    }

    public int getnPaginas() {
        return nPaginas;
    }

    public void setnPaginas(int nPaginas) {
        this.nPaginas = nPaginas;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public int getnVotos() {
        return nVotos;
    }

    public void setnVotos(int nVotos) {
        this.nVotos = nVotos;
    }

    public double getValoracion() {
        return valoracion;
    }

    public void setValoracion(double valoracion) {
        this.valoracion = valoracion;
    }

    public String getUrlibro() {
        return urlibro;
    }

    public void setUrlibro(String urlibro) {
        this.urlibro = urlibro;
    }

    public String getUrlportada() {
        return urlportada;
    }

    public void setUrlportada(String urlportada) {
        this.urlportada = urlportada;
    }

    public List<LibroGenero> getGeneros() {
        return generos;
    }

    public void setGeneros(List<LibroGenero> generos) {
        this.generos = generos;
    }

    public List<LibroIdioma> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<LibroIdioma> idiomas) {
        this.idiomas = idiomas;
    }

    public Saga getSaga() {
        return saga;
    }

    public void setSaga(Saga saga) {
        this.saga = saga;
    }

    public List<LibroAutor> getAutores() {
        return autores;
    }

    public void setAutores(List<LibroAutor> autores) {
        this.autores = autores;
    }

    public List<LibroEditorial> getEditoriales() {
        return editoriales;
    }

    public void setEditoriales(List<LibroEditorial> editoriales) {
        this.editoriales = editoriales;
    }
    

}
