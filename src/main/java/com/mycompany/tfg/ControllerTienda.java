/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import static com.mycompany.tfg.App.*;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.mycompany.tfg.entities.Libro;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 *
 * @author Andres
 */
public class ControllerTienda {

    @FXML
    private TableView<Map<String, Object>> tableCentral;
    @FXML
    private TableColumn<Map<String, Object>, String> columPrecio;
    @FXML
    private TableColumn<Map<String, Object>, String> columTitulo;
    @FXML
    private TableColumn<Map<String, Object>, String> columGenero;
    @FXML
    private TableColumn<Map<String, Object>, String> columSaga;
    @FXML
    private TableColumn<Map<String, Object>, String> columIdioma;
    @FXML
    private TableColumn<Map<String, Object>, String> columPuntuacion;
    @FXML
    private TableColumn<Map<String, Object>, String> columAutor;
    @FXML
    private TableColumn<Map<String, Object>, String> columISBN;
    @FXML
    private ComboBox comboxAutor;
    @FXML
    private ComboBox comboxGenero;
    @FXML
    private ComboBox comboxSaga;
    @FXML
    private TextField textfTitulo;
    @FXML
    private TextField textfPrecio;
    @FXML
    private TextField textfISBN;
    @FXML
    private Label lblAutor;
    @FXML
    private Label lblSaga;
    @FXML
    private Label lblIdioma;
    @FXML
    private Label lblFecha;
    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblGenero;
    @FXML
    private Label lblPrecio;
    @FXML
    private TextArea textSinopsis;
    @FXML
    private Button btnTienda;

    private ObservableList<Map<String, Object>> itemsOriginales = FXCollections.observableArrayList();
    private Conexion conexion=new Conexion();
    private Set<String> generos = new HashSet<>();
    private Set<String> autores = new HashSet<>();
    private Set<String> sagas = new HashSet<>();
    private List<Libro> lirbrosCargados=new ArrayList<>();
    @FXML
    private void initialize() {
        //configurar las columnas
        columPrecio.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Precio").toString()));
        columAutor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Autor").toString()));
        columTitulo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Titulo").toString()));
        columGenero.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Genero").toString()));
        columSaga.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Saga").toString()));
        columIdioma.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Idioma").toString()));
        columPuntuacion.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Puntuacion").toString()));
        columISBN.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("ISBN").toString()));
        tableCentral.setPlaceholder(null);
        loadInitialTable();
        
        textfISBN.setPromptText("ISBN");
        textfPrecio.setPromptText("Precio");

        loadCombobox(comboxGenero, generos);
        loadCombobox(comboxAutor, autores);
        loadCombobox(comboxSaga, sagas);
    }

    @FXML
    private void openProfile() {
        try {
            launchModal("Perfil");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void switchTienda() throws IOException {
        App.setRoot("Tienda");
    }

    @FXML
    private void switchBiblioteca() throws IOException {
        App.setRoot("Biblioteca");
    }

    @FXML
    private void buyBook() {
        Map<String, Object> selectedItem = tableCentral.getSelectionModel().getSelectedItem();
        if (selectedItem!=null){
            String titulo=selectedItem.get("Titulo").toString();
            Long idLibro=null;
            for(Libro l : lirbrosCargados){
                if (l.getTitulo().equals(titulo)){
                    idLibro=l.getIdLibro();
                }
            }
            conexion.comprarLibro(App.user.getBiblioteca().getId(), idLibro);
        }
        
    }

    @FXML
    private void loadHelp() {
        try {
            String[] comando = {"cmd", "/c", "start", "http://192.168.25.106:8069"};
            ProcessBuilder pb = new ProcessBuilder(comando);
            Process p = pb.start();
        } catch (MalformedURLException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void setInfoPanel() {
        Map<String, Object> selectedItem = tableCentral.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            lblIdioma.setText("prueba");
            lblIdioma.setText((String) selectedItem.get("Idioma"));
            lblAutor.setText((String) selectedItem.get("Autor"));
            lblFecha.setText((String) selectedItem.get("Fecha"));
            lblSaga.setText((String) selectedItem.get("Saga"));
            lblTitulo.setText((String) selectedItem.get("Titulo"));
            lblGenero.setText((String) selectedItem.get("Genero"));
            lblPrecio.setText(selectedItem.get("Precio").toString()+"€");
            textSinopsis.setText((String) selectedItem.get("Sinopsis"));
            //setPortada((String)selectedItem.get("Path"));
        }
    }

    @FXML
    private void findTitle() {
        findBook(textfTitulo, "Titulo");
    }

    @FXML
    private void findISBN() {
        findBook(textfISBN, "ISBN");
    }

    @FXML
    private void findPrecio() {
        findBook(textfPrecio, "Precio");
    }

    private void findBook(TextField tf, String key) {
        if (!tf.getText().isBlank()) {
            List<Map<String, Object>> itemCopia = new ArrayList<>();
            ObservableList<Map<String, Object>> items = itemsOriginales;
            for (Map item : items) {
                String title = (String) item.get(key);
                if (title.startsWith(tf.getText())) {
                    itemCopia.add(item);
                }
            }
            loadTable(itemCopia);
        } else {
            loadTable(itemsOriginales);
        }
    }

    //carga de contenido el combobox
    private void loadCombobox(ComboBox combox, Set<String> lista) {
        ObservableList<String> items = FXCollections.observableArrayList();
        items.add("");
        for (String item : lista) {
            items.add(item);
        }
        combox.setItems(items);
    }

    @FXML
    private void sortBookAutors() {
        try {
            Object autor = comboxAutor.getSelectionModel().getSelectedItem();
            System.out.println();
            if (!autor.toString().isBlank()) {
                List<Map<String, Object>> itemCopia = new ArrayList<>();
                ObservableList<Map<String, Object>> items = itemsOriginales;
                for (Map item : items) {
                    String title = (String) item.get("Autor");
                    if (title.contains(autor.toString())) {
                        itemCopia.add(item);
                    }
                }
                loadTable(itemCopia);
            } else {
                loadTable(itemsOriginales);
            }
        } catch (Exception e) {

        }
    }

    @FXML
    private void sortBookGeneros() {
        Object genero = comboxGenero.getSelectionModel().getSelectedItem();
        if (!genero.toString().isBlank()) {
            List<Map<String, Object>> itemCopia = new ArrayList<>();
            ObservableList<Map<String, Object>> items = itemsOriginales;
            for (Map item : items) {
                String title = (String) item.get("Genero");
                if (title.contains(genero.toString())) {
                    itemCopia.add(item);
                }
            }
            loadTable(itemCopia);
        } else {
            loadTable(itemsOriginales);
        }
    }

    private void loadTable(List<Map<String, Object>> nuevatabla) {
        ObservableList<Map<String, Object>> ol = FXCollections.observableArrayList();
        ol.addAll(nuevatabla);
        tableCentral.setItems(ol);
    }

    //cargar la tabla central 
    public void loadInitialTable() {
        lirbrosCargados=conexion.cargaLibros();
        
        ObservableList<Map<String, Object>> ol = FXCollections.observableArrayList();
        
        Map<String, Object>[] libros = new HashMap[lirbrosCargados.size()];
        for (int i = 0; i < lirbrosCargados.size(); i++) {
            libros[i] = new HashMap<>();
            libros[i].put("Titulo", lirbrosCargados.get(i).getTitulo());
           
            libros[i].put("Genero", lirbrosCargados.get(i).getGeneros()
                .stream()
                .map(lg -> { 
                    String genero=lg.getGenero().getGenero();
                    generos.add(genero);
                    return genero;
                })
                .collect(Collectors.joining(", ")));
           
            libros[i].put("Saga", lirbrosCargados.get(i).getSaga().getSaga());
            sagas.add(lirbrosCargados.get(i).getSaga().getSaga());
            libros[i].put("Idioma", lirbrosCargados.get(i).getIdiomas()
                .stream()
                .map(lg -> lg.getIdioma().getIdioma())
                .collect(Collectors.joining(", ")));
            libros[i].put("Fecha", lirbrosCargados.get(i).getFechaPublicacion());
            libros[i].put("Puntuacion", lirbrosCargados.get(i).getValoracion());
            libros[i].put("Autor", lirbrosCargados.get(i).getAutores()
                .stream()
                .map(lg -> {
                    String autor=lg.getAutor().getNombreCompleto();
                    autores.add(autor);
                    return autor;
                })
                .collect(Collectors.joining(", ")));
            libros[i].put("Precio", lirbrosCargados.get(i).getPrecio());
            libros[i].put("Sinopsis", lirbrosCargados.get(i).getSinopsis());
            libros[i].put("ISBN", lirbrosCargados.get(i).getIsbn());
        }
        ol.addAll(libros);
        itemsOriginales.addAll(ol);
        tableCentral.setItems(ol);
    }
}
