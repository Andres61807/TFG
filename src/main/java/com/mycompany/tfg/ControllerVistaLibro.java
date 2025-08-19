/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

/**
 *void
 * @author Andres
 */
public class ControllerVistaLibro {
    @FXML TextArea areaLibro;
    
    
  
    @FXML 
    public void setLibro(){
        areaLibro.setText(ControllerBiblioteca.libro);
    }
   
    
}
