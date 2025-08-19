/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/**
 *
 * @author Andres
 */
public class ControllerModificarLibro {
    public static String selectedBookISBN;
    @FXML private TextField titulo;
    @FXML
    private void initialize(){
        titulo.setText(selectedBookISBN);
    }
    
}
