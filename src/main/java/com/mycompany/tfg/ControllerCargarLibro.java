/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import com.mycompany.tfg.App;
import com.mycompany.tfg.ManejaArchivos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;

/**
 *
 * @author Andres
 */
public class ControllerCargarLibro {

    @FXML
    private TextField txtEBookPath;
    @FXML
    private ComboBox comboxBook;

    @FXML
    private void initialize() {
        loadComboboxBook(App.bibliotecaSeleccionada);
    }

    //Cargar un libro de la biblioteca en una carpeta a especificar
    //Se creara una carpeta en el destino con el nombre del libro si no existe ya, y se copiara
    @FXML
    private void loadBook() {
        try {
            String selectedBook = (String) comboxBook.getSelectionModel().getSelectedItem();
            List<File> books = ManejaArchivos.getBooks(App.bibliotecaSeleccionada);
            //se saca el archivo .epub de la carpeta del libro
            File libraryBookPath = new File(App.bibliotecaSeleccionada.getAbsolutePath() + "\\" + selectedBook + "\\" + selectedBook + ".epub");
            //path de la biblioteca del dispositivo 
            //Se crea en el libro electronico el directorio donde guardar el libro 
            File ebookLibraryPath = new File(txtEBookPath.getText() + "\\" + selectedBook);
            if (!ebookLibraryPath.exists() && !ebookLibraryPath.getAbsolutePath().isBlank()) {
                ebookLibraryPath.mkdir();
                ebookLibraryPath = new File(txtEBookPath.getText() + "\\" + selectedBook + "\\" + selectedBook + ".epub");
                try {
                    Files.copy(libraryBookPath.toPath(), ebookLibraryPath.toPath());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error al cargar el libro");
                alert.setHeaderText("El campo de libro esta en blanco o no es valido");
                alert.showAndWait();
            }
        } catch (Exception e) {

        }
    }

    //cierra la ventana
    @FXML
    private void close() {
        App.getModalStage().close();
    }

    //crea un filechooser nuevo
    @FXML
    private void newFileChooser() {
        DirectoryChooser dchooser = new DirectoryChooser();
        dchooser.setTitle("Seleccionar ruta del libro");
        File newLibraryPath = dchooser.showDialog(App.getPrimaryStage());
        txtEBookPath.setText(newLibraryPath.getAbsolutePath());
    }

    //cargar los libros de la biblioteca seleccionada en el combobox
    private void loadComboboxBook(File library) {
        ObservableList<String> items = FXCollections.observableArrayList();
        List<File> libraries = ManejaArchivos.getBooks(library);
        for (File librarie : libraries) {
            items.add(librarie.getName());
        }
        comboxBook.setItems(items);
    }
}
