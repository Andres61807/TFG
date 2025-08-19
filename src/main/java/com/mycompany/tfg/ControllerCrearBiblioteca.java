/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;

import com.mycompany.tfg.App;
import com.mycompany.tfg.ManejaArchivos;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;

/**
 *
 * @author Andres
 */
public class ControllerCrearBiblioteca {

    @FXML private CheckBox chboxDefaultLibrary;
    @FXML private TextField txtNewLibraryPath;
    @FXML private TextField txtLibraryName;
    @FXML private Label lblEmptyName;
    @FXML private Label lblEmptyPath;
    
    //carga la ruta predeterminada para las bibliotecas
    @FXML 
    private void initialize(){
        txtNewLibraryPath.setText("src\\main\\resources\\com\\mycompany\\tfg\\bibliotecas\\");
    }
    
    //Metodo para crear una biblioteca nueva haciendo las comprovaciones adecuadas 
    @FXML
    private void createNewLibrary(){
        File comp=new File(txtNewLibraryPath.getText());
        if(!txtLibraryName.getText().isBlank() || comp.exists() || comp.getAbsolutePath().isBlank()){
            File f=new File(txtNewLibraryPath.getText()+"\\"+txtLibraryName.getText());
            //mostrar el padre
            System.out.println(f.getParent());
            ManejaArchivos.createLibrary(f);
            //mostrar que se ha creado la carpeta
            System.out.println(f.exists());
            lblEmptyName.setVisible(false);
            lblEmptyPath.setVisible(false);
            if(chboxDefaultLibrary.isSelected()){
                ManejaArchivos.setDefaultLibrary(f);
            }
        } else {
            lblEmptyPath.setVisible(true);
            lblEmptyName.setVisible(true);
        }        
    }
    
    //Crae un DirectoryChooser, lo hace visible y lo muestra en la interfaz una vez escogido 
    @FXML 
    private void newFileChooser() {
        DirectoryChooser dchooser=new DirectoryChooser();
        dchooser.setTitle("Seleccionar ruta para la biblioteca");
        File newLibraryPath=dchooser.showDialog(App.getPrimaryStage());
        if(newLibraryPath!=null){
            txtNewLibraryPath.setText(newLibraryPath.getAbsolutePath());     
        }      
    }
    
    @FXML
    private void close(){
        App.getModalStage().close();
    }
}
