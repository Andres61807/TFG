/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;
import java.io.IOException;

import com.mycompany.tfg.App;
import com.mycompany.tfg.Properties;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.SingleSelectionModel;

/**
 *
 * @author Andres
 */
public class ControllerCambiarBiblioteca {

    @FXML private ComboBox comboxLibrary;
    @FXML private CheckBox chboxDefault;
    

    @FXML
    private void initialize() {
        loadCombobox();
        comboxLibrary.getSelectionModel().select(new File(Properties.getProperty("BibliotecaPredeterminada")).getName());
    }
    
    //cambia la biblioteca seleccionada y recarga la ventana principal
    @FXML
    private void changeLibrary() {
        SingleSelectionModel selectionModel = comboxLibrary.getSelectionModel();
        if (!selectionModel.isEmpty()) {    
            if (chboxDefault.isSelected() ) {
                Properties.setProperty("BibliotecaPredeterminada",Properties.getProperty("PathLibrary_"+(String) selectionModel.getSelectedItem()));
            }
            App.bibliotecaSeleccionada=new File(Properties.getProperty("PathLibrary_"+(String) selectionModel.getSelectedItem()));
        } else {
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al cambiar la biblioteca");
            alert.setHeaderText("Debe seleccionar una biblioteca");
            alert.showAndWait();
        }
        try {
            App.setRoot("Biblioteca");
            App.getModalStage().close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    //carga el combobox con las bibliotecas del archivo properties
    private void loadCombobox() {
        ObservableList<String> items = FXCollections.observableArrayList();
        File[] libraries = ManejaArchivos.getLibraries();
        for (File librarie : libraries) {
            items.add(librarie.getName());
        }
        comboxLibrary.setItems(items);
    }
    
    @FXML
    private void close(){
        App.getModalStage().close();
    }
    
    
}
