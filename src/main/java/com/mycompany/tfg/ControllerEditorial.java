/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import static com.mycompany.tfg.App.launchModal;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.util.Random;

import com.mycompany.tfg.entities.Libro;
import com.mycompany.tfg.entities.Usuario;
/**
 *
 * @author Andres
 */
public class ControllerEditorial {
    
    @FXML private TableView<Map<String,Object>> tableCentral;
    @FXML private TableColumn<Map<String,Object>,String> columPrecio;
    @FXML private TableColumn<Map<String,Object>,String> columISBN;
    @FXML private TableColumn<Map<String,Object>,String> columFecha;
    @FXML private TableColumn<Map<String,Object>,String> columIngreso;
    @FXML private LineChart<String,Number> lineChart;
    @FXML private TextField txtISBN;
    private Conexion conexion=new Conexion();
    private Usuario user;
    //configura al iniciarse 
    @FXML
    private void initialize(){
        user=App.user;
        

        columPrecio.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Precio").toString()));
        columIngreso.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Ingreso").toString()));
        columISBN.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("ISBN").toString()));
        columFecha.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get("Fecha") != null ? data.getValue().get("Fecha").toString() : ""));
        tableCentral.setPlaceholder(null);
        loadInitialTable();
        txtISBN.setPromptText("ISBN");
    }
    
    //deja el chart en blanco 
    @FXML
    private void cleanChart(){
        lineChart.getData().clear();
    }
    
    //abre la ventana para crear un libro nuevo y subirlo a la base de datos
    @FXML 
    private void openNewBook(){
        try {
            launchModal("Añadir_libro_editorial");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    
    //abre la ventana de de modificar libro y le pasa el libro seleccionado
    @FXML
    private void modifyBook(){
        //si no hay un libro seleccionado salta una alerta
        if (tableCentral.getSelectionModel().getSelectedItem()!=null){
            try {
                launchModal("Modificar_libro");
                ControllerModificarLibro.selectedBookISBN=(String)tableCentral.getSelectionModel().getSelectedItem().get("ISBN");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        } else {
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al modificar el libro");
            alert.setHeaderText("Debe seleccionar un libro en la tabla");
            alert.showAndWait();
        }
        
    }
    
    //borra un libro de una editorial 
    @FXML 
    private void deleteBook(){
        //se comprueba si el usuario ha seleccionado un item de la tabla
        if (tableCentral.getSelectionModel().getSelectedItem()!=null){
            //se muestra un mensaje de confirmacion 
            Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Eliminar libro");
            alert.setHeaderText("");
            alert.setContentText("¿Desea eliminar el libro? Una vez eliminado sera imposible recuperarlo");
            //en caso afirmativo se elimina el registro de la base de datos
            //en este caso se limpia la tabla
            if(alert.showAndWait().get()==ButtonType.OK){
                cleanChart();
            }
        }else{
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al eliminar el libro");
            alert.setHeaderText("Debe seleccionar un libro en la tabla");
            alert.showAndWait();
        }
    }
   
    //carga el dataset con los datos del item de la tabla seleccionado 
    @FXML
    private void loadChart(){
        Map<String, Object> selectedItem = tableCentral.getSelectionModel().getSelectedItem();
        if(selectedItem!=null){
            //se crea un dataset
            XYChart.Series<String,Number> series=new XYChart.Series<>();
            //se le pone nombre al dataset
            series.setName((String) selectedItem.get("ISBN"));
            //Añade puntos al daataset
            //Hay que cambiar los datos de este dataset por lo que se obtenga de la db 
            String fechaStr = (String) selectedItem.get("Fecha");
            String añoStr = fechaStr.split("-")[0];
            int añoBase = Integer.parseInt(añoStr); // Convertimos el año a entero
            
            for(int i=1;i<11;i++){
                 series.getData().add(new XYChart.Data<>(
                        String.valueOf(añoBase + i), // Año incremental
                        (Number) (new Random().nextInt(1001) - 55 )));
            }
            
            //Añade el dataset a la grafica
            lineChart.getData().add(series);     
        }
    }
    //cargar la tabla central 
    public void loadInitialTable(){
        List<Libro>books=conexion.cargaLibrosEditorial(user.getEditorial().getId());
        
        ObservableList<Map<String,Object>> ol=FXCollections.observableArrayList();
        Map<String,Object>[] libros=new HashMap[books.size()]; 
        for(int i=0;i<books.size();i++){  
            //Cambiar por lo toque para el grafico  ¡¡¡¡¡¡¡¡¡¡¡!!!!!!!!!!!
            libros[i]=new HashMap<>();
            libros[i].put("ISBN",books.get(i).getIsbn());
            libros[i].put("Ingreso", (i*1000+i*342));
            libros[i].put("Fecha", books.get(i).getFechaPublicacion());
            libros[i].put("Precio",books.get(i).getPrecio());  
        }        
        ol.addAll(libros);
        tableCentral.setItems(ol);
    }
}
