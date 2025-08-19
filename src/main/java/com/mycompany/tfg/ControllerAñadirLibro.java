/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import com.mycompany.tfg.App;
import com.mycompany.tfg.ManejaArchivos;
import com.mycompany.tfg.Properties;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

/**
 *
 * @author Andres
 */
public class ControllerAñadirLibro {
    
    @FXML private ComboBox<String> comboxLibrary;
    @FXML private TextField textfPathBook;
    
    
    
    @FXML
    private void initialize(){
        loadCombobox();
        comboxLibrary.getSelectionModel().select(new File(Properties.getProperty("BibliotecaPredeterminada")).getName());
    }
    
    
    //abre el filechooser con un filtro para que solo salgan archivos .epub
    @FXML
    private void getBook(){
        FileChooser fchooser=new FileChooser();
        FileChooser.ExtensionFilter filter=new FileChooser.ExtensionFilter("Libros (*.epub)", "*.epub");
        fchooser.setTitle("Seleccionar el libro a añadir");
        fchooser.getExtensionFilters().add(filter);
        File bookPath=fchooser.showOpenDialog(App.getPrimaryStage());
        if(bookPath!=null){
            textfPathBook.setText(bookPath.getAbsolutePath());
        } else {
            textfPathBook.setText("");
        }      
    }
    
    @FXML
    private void close(){
        App.getModalStage().close();
    }
    
    //Añade un libro que tenga el usuario en local a una biblioteca
    @FXML
    private void addBook(){
        //se obtiene la ruta al libro
        File book=new File(textfPathBook.getText());
        File newBook=ManejaArchivos.createBook(comboxLibrary.getSelectionModel().getSelectedItem(),book.getName().replace(".epub", ""));
        if(newBook!=null){
            File newBookFinal=new File(newBook.getAbsolutePath()+"\\"+book.getName());
            if(!newBookFinal.exists()){
                try {
                    Files.copy(book.toPath(),newBookFinal.toPath());
                    App.setRoot("Biblioteca");
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } else {
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al añadir el libro");
            alert.setHeaderText("El libro ya existe");
            alert.showAndWait();
        }
    }
    
    //carga de contenido el combobox
    private void loadCombobox() {
        ObservableList<String> items = FXCollections.observableArrayList();
        File[] libraries = ManejaArchivos.getLibraries();
        for (File librarie : libraries) {
            items.add(librarie.getName());
        }
        comboxLibrary.setItems(items);
    }
}
