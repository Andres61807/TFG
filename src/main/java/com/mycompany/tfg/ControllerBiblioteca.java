/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import static com.mycompany.tfg.App.*;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.mycompany.tfg.entities.Libro;
import com.mycompany.tfg.entities.Usuario;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.net.MalformedURLException;
import javafx.scene.control.Button;

/**
 *
 * @author Andres
 */
public class ControllerBiblioteca {
    
    @FXML private TableView<Map<String,Object>> tableCentral;
    @FXML private TableColumn<Map<String,Object>,String> columLocal;
    @FXML private TableColumn<Map<String,Object>,String> columTitulo;
    @FXML private TableColumn<Map<String,Object>,String> columGenero;
    @FXML private TableColumn<Map<String,Object>,String> columSaga;
    @FXML private TableColumn<Map<String,Object>,String> columIdioma;
    @FXML private TableColumn<Map<String,Object>,String> columFecha;
    @FXML private TableColumn<Map<String,Object>,String> columPuntuacion;
    @FXML private Label lblAutor;
    @FXML private Label lblSaga;
    @FXML private Label lblIdioma;
    @FXML private Label lblFecha;
    @FXML private Label lblTitulo;
    @FXML private Label lblGeneros;
    @FXML private TextArea textSinopsis;
    @FXML private TextField textfTitulo;
    @FXML private ComboBox comboxAutor;
    @FXML private ComboBox comboxGenero;
    @FXML private ImageView imagePortada;
    @FXML private Button btnDescargar;
    @FXML private Button btnLogOut;
    private ObservableList<Map<String, Object>> itemsOriginales=FXCollections.observableArrayList();
    private List<Libro> libros=new ArrayList<>();
    public static String libro="";
    private Conexion conexion=new Conexion();

    @FXML
    private void initialize() {
        Usuario user=App.user;
        Long idBiblioteca=user.getBiblioteca().getId();
        //configuracion de las columnas de la tabla
        textfTitulo.setPromptText("Titulo");
        columLocal.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Local") != null ? data.getValue().get("Local").toString() : ""));
        columTitulo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Titulo") != null ? data.getValue().get("Titulo").toString() : ""));
        columGenero.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Genero") != null ? data.getValue().get("Genero").toString() : ""));
        columSaga.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Saga") != null ? data.getValue().get("Saga").toString() : ""));
        columIdioma.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Idioma") != null ? data.getValue().get("Idioma").toString() : ""));
        columFecha.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Fecha") != null ? data.getValue().get("Fecha").toString() : ""));
        columPuntuacion.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Puntuacion") != null ? data.getValue().get("Puntuacion").toString() : ""));
        tableCentral.setPlaceholder(null);
        
        loadAutorCombox();
        loadGeneroCombox();
        //obetener los libros de la base de datos 
        libros=conexion.cargaLibrosUsuario(idBiblioteca);
        
        if(libros!=null)
            mapeaLibros(libros);

        loadInitialTable();
    }
    
    @FXML
    private void logOut() throws IOException{
        App.setRoot("Login");
        App.user=null;
    }

    @FXML
    private void loadBook(){
        try {
            launchModal("Cargar_libro");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    @FXML
    private void switchTienda() throws IOException{
        App.setRoot("Tienda");
    }
    
    @FXML
    private void switchBiblioteca() throws IOException{
        App.setRoot("Biblioteca");
    }
    
    @FXML
    private void openHelp() {
        try {
            String [] comando={"cmd", "/c", "start","http://192.168.25.106:8069"};
            ProcessBuilder pb=new ProcessBuilder(comando);
            Process p=pb.start();
        } catch (MalformedURLException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    //abre la ventana para crear una nueva biblioteca
    @FXML
    private void openNuevaBiblioteca(){
        try {
            launchModal("Crear_biblioteca");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    //abre la ventana de cambiar biblioteca
    @FXML
    private void openCambiarBiblioteca(){
        try {
            launchModal("Cambiar_bilblioteca");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    //abre la ventana de eliminar biblioteca
    @FXML
    private void openEliminarBiblioteca(){
        try {
            launchModal("Eliminar_biblioteca");    
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    //abrir la ventana de añadir libro
    @FXML
    private void openAddLibro(){
        try {
            launchModal("Añadir_libro");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    //abre la ventana de modificar libro
    @FXML
    private void openModificarLibro(){
        try {
            launchModal("Formatear_libro");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    //abre la ventana de eliminar libro
    @FXML
    private void openEliminarLibro(){
        try {
            launchModal("Eliminar_libro");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    //abre la ventana de perfil
    @FXML
    private void openPerfil(){
        try {
            launchModal("Perfil");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    //metodo que carga el conteniddo de un libro en una ventana emergente 
    @FXML
    private void readBook(){
        List<File> books = ManejaArchivos.getBooks(bibliotecaSeleccionada);
        for (File f:books){
            String titulo = Ebooks.getTitulo(new File(f.getAbsolutePath()+"\\"+f.getName()+".epub"));
            if (titulo.equals(tableCentral.getSelectionModel().getSelectedItem().get("Titulo"))) {
                libro=Ebooks.getContentBook(new File(f.getAbsolutePath()+"\\"+f.getName()+".epub"));
            } 
        }
        try {
            launchModal("Vista_libro");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    /*
    coge el texto del textfield de busqueda del titulo cada vez que se suelta una tecla
    si encuentra coincidencias con ese texto las guarda
    si el textfield se queda en blanco se cargara la tabla original entera
    */
    @FXML
    private void findBook(){
        if(!textfTitulo.getText().isBlank()){
            List<Map<String, Object>> itemCopia=new ArrayList<>();  
            ObservableList<Map<String, Object>> items = itemsOriginales;
            for(Map item:items){
                String title=(String)item.get("Titulo");
                if(title.startsWith(textfTitulo.getText())){
                    itemCopia.add(item);
                }
            }
            loadTable(itemCopia);
        } else {
            loadTable(itemsOriginales);
        }
    }
    /*
    primero comprueba que la seleccion no es null luego carga la informacion del item de la tabla seleccinado en el panel derecho 
    */
    @FXML 
    private void setInfoPanel(){
        Map<String, Object> selectedItem = tableCentral.getSelectionModel().getSelectedItem();
        if(selectedItem!=null){
            //cambiar en tre el boton de leer y el de descargar
            //en este caso solo cambia el texto, deberia cambiar de boton por completo
            if(selectedItem.get("Local").equals("Si")){
                btnDescargar.setText("Leer");
            } else{
                btnDescargar.setText("Descargar");
            }
            lblIdioma.setText((String)selectedItem.get("Idioma"));
            lblAutor.setText((String)selectedItem.get("Autor"));
            lblFecha.setText((String)selectedItem.get("Fecha"));
            lblSaga.setText((String)selectedItem.get("Saga"));
            lblTitulo.setText((String)selectedItem.get("Titulo"));
            lblGeneros.setText((String)selectedItem.get("Genero"));
            textSinopsis.setText((String)selectedItem.get("Sinopsis"));
            setPortada((String)selectedItem.get("Path"));
        }
    }
    //filtrar por autor
    @FXML
    private void sortBookAutors(){
        Object autor = comboxAutor.getSelectionModel().getSelectedItem();     
        if(!autor.toString().isBlank()){
            List<Map<String, Object>> itemCopia=new ArrayList<>();
            ObservableList<Map<String, Object>> items = itemsOriginales;
            for(Map item:items){
                String title=(String)item.get("Autor");      
                if(title.contains(autor.toString())){
                    itemCopia.add(item);   
                }
            }
            loadTable(itemCopia);
        } else {
            loadTable(itemsOriginales);
        }      
    }  
    //filtrar por genero    
    @FXML
    private void sortBookGeneros(){
        Object genero = comboxGenero.getSelectionModel().getSelectedItem();
        if(!genero.toString().isBlank()){
            List<Map<String, Object>> itemCopia=new ArrayList<>();
            ObservableList<Map<String, Object>> items = itemsOriginales;
            for(Map item:items){
                String title=(String)item.get("Genero");
                if(title.contains(genero.toString())){
                    itemCopia.add(item);                    
                }
            }
            loadTable(itemCopia);
        } else {
            loadTable(itemsOriginales);
        }
    }  
    /*
    Hace la carga de la tabla con todos los libros de una biblioteca cogiendo los datos de los metadatos del libro si es local o de la DB si es de la tienda 
    */
    public void loadInitialTable(){
        //se obtienen los libros de la biblioteca activa
        List<File> books = ManejaArchivos.getBooks(App.bibliotecaSeleccionada);
        //se hace un array de libros 
        Map<String,Object>[] libros=new Map[books.size()]; 
        
        for(int i=0;i<books.size();i++){  
            //aqui se comprobará si los libros son locales o de la db
            libros[i]=new HashMap<>();
            libros[i].put("Local", "Si");
            libros[i].put("Titulo",Ebooks.getTitulo(new File(books.get(i)+"\\"+books.get(i).getName()+".epub")));
            libros[i].put("Genero",Ebooks.getGeneros(new File(books.get(i)+"\\"+books.get(i).getName()+".epub")));
            libros[i].put("Saga", "En local no se ve");
            libros[i].put("Idioma", Ebooks.getLanguage(new File(books.get(i)+"\\"+books.get(i).getName()+".epub")));
            libros[i].put("Fecha", Ebooks.getDate(new File(books.get(i)+"\\"+books.get(i).getName()+".epub")));
            libros[i].put("Puntuacion", i+"esto en local no se ve");
            libros[i].put("Autor",Ebooks.getAutor(new File(books.get(i)+"\\"+books.get(i).getName()+".epub")));
            libros[i].put("Sinopsis",Ebooks.getSinopsis(new File(books.get(i)+"\\"+books.get(i).getName()+".epub")));  
            libros[i].put("Path", new File(books.get(i)+"\\"+books.get(i).getName()+".jpg").toString());
        }     

        itemsOriginales.addAll(libros);
        tableCentral.setItems(itemsOriginales);
    }
    
    
    //carga una tabla a partir de una lista de de maps que representan las filaas de las tablas siendo cada uno un libro
    private void loadTable(List<Map<String, Object>> nuevatabla){
        ObservableList<Map<String,Object>> ol=FXCollections.observableArrayList();
        ol.addAll(nuevatabla);
        tableCentral.setItems(ol);
    }

    //carga la portada del libro seleccionado
    private void setPortada(String ruta){
        if(ruta!=null)
            imagePortada.setImage(new Image(new File(ruta).toURI().toString()));
    }
    
    //carga de contenido el combobox de autor
    private void loadAutorCombox() {
        ObservableList<String> items = FXCollections.observableArrayList();
        List<File> books = ManejaArchivos.getBooks(App.bibliotecaSeleccionada);
        List<String> dentro=new ArrayList<>();
        items.add("");
        for (File book : books) {
            if(!dentro.contains(Ebooks.getAutor(new File(book.getAbsolutePath()+"\\"+book.getName()+".epub")))){
                items.add(Ebooks.getAutor(new File(book.getAbsolutePath()+"\\"+book.getName()+".epub")));
                dentro.add(Ebooks.getAutor(new File(book.getAbsolutePath()+"\\"+book.getName()+".epub")));
            }
        }
        comboxAutor.setItems(items);
    }
    
    //carga de contenido el combobox de genero
    private void loadGeneroCombox() {
        ObservableList<String> items = FXCollections.observableArrayList();
        List<File> books = ManejaArchivos.getBooks(App.bibliotecaSeleccionada);
        List<String> dentro=new ArrayList<>();
        //se añade un campo en blanco para poder limpiar la seleccion
        items.add("");
        dentro.add("");
        for (File book : books) {
            //todos los generos separados por comas
            String generos = Ebooks.getGeneros(new File(book.getAbsolutePath()+"\\"+book.getName()+".epub"));
            //generos separados 
            String[] splitGeneros = generos.split(",");
            //formatear los generos y guardarlos
            for (String a : splitGeneros) {
                String generoFormateado = a.replace("\\s", "").replace("[", "").replace("]", "").trim();
                //comprueba que no este dentro del array de control
                if(!dentro.contains(generoFormateado)){
                    dentro.add(generoFormateado);
                    items.add(generoFormateado);
                }
            }
        }
        comboxGenero.setItems(items);
    }
    
    private void mapeaLibros(List<Libro> librosDB){
        Map<String,Object>[] libros=new Map[librosDB.size()];
        
        
        for(int i=0;i<libros.length;i++){
            libros[i]=new HashMap<>();

            libros[i].put("Genero", librosDB.get(i).getGeneros()
                .stream()
                .map(lg -> lg.getGenero().getGenero())
                .collect(Collectors.joining(", ")));
            libros[i].put("Autor", librosDB.get(i).getAutores()
                .stream()
                .map(la -> la.getAutor().getNombreCompleto())
                .collect(Collectors.joining(", ")));

            libros[i].put("Idioma", librosDB.get(i).getIdiomas()
                .stream()
                .map(li -> li.getIdioma().getIdioma())
                .collect(Collectors.joining(", ")));

            //comprobar si el libro esta en la biblioteca y si esta setear el atributo de local             
            if(ManejaArchivos.existeLibro(librosDB.get(i))){
                libros[i].put("Local", "Si");
            } else {        
                libros[i].put("Local", "No");
            }

            libros[i].put("Titulo",librosDB.get(i).getTitulo());
            libros[i].put("Saga", librosDB.get(i).getSaga().getSaga());
            libros[i].put("Fecha", librosDB.get(i).getFechaPublicacion());
            libros[i].put("Puntuacion", librosDB.get(i).getValoracion());
            libros[i].put("Sinopsis",librosDB.get(i).getSinopsis());
            libros[i].put("Path",librosDB.get(i).getUrlibro());
        }
        
        itemsOriginales.addAll(libros);
        tableCentral.setItems(itemsOriginales);
    }
    
}
