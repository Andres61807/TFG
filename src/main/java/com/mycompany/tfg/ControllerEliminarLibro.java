/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import com.mycompany.tfg.*;
import java.io.File;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

/**
 *
 * @author Andres
 */
public class ControllerEliminarLibro {
    
    @FXML private ComboBox<String> comboxLibrary;
    @FXML private ComboBox<String> comboxBook;
    
    @FXML
    private void initialize(){
        loadComboboxLibrary();
        comboxBook.setVisible(false);
    }
    
    //hace visible combobox de los libros y llama al metodo que lo carga obteniendo la ruta del archivo properties 
    @FXML
    private void setLibrary(){
        if(comboxLibrary.getSelectionModel().getSelectedItem()!=null){
            File library=new File(Properties.getProperty("PathLibrary_"+comboxLibrary.getSelectionModel().getSelectedItem()));  
            loadComboboxBook(library);
            comboxBook.setVisible(true);
        }
    }
    
    @FXML
    private void close(){
        App.getModalStage().close();
    }
    
    //borrar el libro seleccionado
    @FXML
    private void deleteBook(){
        ManejaArchivos.removeBook(comboxLibrary.getSelectionModel().getSelectedItem(), comboxBook.getSelectionModel().getSelectedItem());
        comboxLibrary.getSelectionModel().clearSelection();
        comboxBook.setVisible(false);
    }
    
    //cargar el combobox con las bibliotecas
    private void loadComboboxLibrary() {
        ObservableList<String> items = FXCollections.observableArrayList();
        File[] libraries = ManejaArchivos.getLibraries();
        for (File librarie : libraries) {
            items.add(librarie.getName());
        }
        comboxLibrary.setItems(items);
    }
    
    //cargar el combobox con los libros que hay
    private void loadComboboxBook(File library) {
        ObservableList<String> items = FXCollections.observableArrayList();
        List<File> libraries = ManejaArchivos.getBooks(library);
        for (File librarie : libraries) {
            items.add(librarie.getName());
        }
        comboxBook.setItems(items);
    }
    
    
}
