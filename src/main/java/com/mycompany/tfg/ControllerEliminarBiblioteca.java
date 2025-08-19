/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;

import com.mycompany.tfg.App;
import com.mycompany.tfg.ManejaArchivos;
import com.mycompany.tfg.Properties;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.SingleSelectionModel;

/**
 *
 * @author Andres
 */
public class ControllerEliminarBiblioteca {
    
    @FXML private ComboBox comboxBiblioteca;
      
    //carga el combobox al iniciar
    @FXML
    private void initialize(){
        loadCombobox();
    }
    
    
    //elimina la biblioteca seleccionada, quita la seleccion y recarga el combobox
    @FXML
    private void removeLibrary(){
        SingleSelectionModel selectionModel = comboxBiblioteca.getSelectionModel();
        if(!selectionModel.isEmpty()){
            ManejaArchivos.remobeLibrary(new File(Properties.getProperty("PathLibrary_"+(String)selectionModel.getSelectedItem())));
        }
        selectionModel.clearSelection();
        loadCombobox();
    }
    
    @FXML
    private void close(){
        App.getModalStage().close();
    }
    
    //carga el combobox con las bibliotecas del archivo properties
    private void loadCombobox(){
        ObservableList<String> items=FXCollections.observableArrayList();
        File[] libraries = ManejaArchivos.getLibraries();
        for (File librarie : libraries) {
            //con este filtro se evita que se elimine la biblioteca predeterminada 
            if(!librarie.getName().equals("MiBiblioteca")){
                items.add(librarie.getName());
            }
        }
        comboxBiblioteca.setItems(items);
    }
    
    
}
