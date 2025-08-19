package com.mycompany.tfg;


import java.io.File;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import com.mycompany.tfg.entities.Usuario;

import javafx.scene.image.Image;
import javafx.stage.Modality;

/**
 * JavaFX App
 */
public class App extends Application {
    private static Scene scene;
    private static Stage primaryStage;
    private static Stage modalStage;
    private static Scene modalScene;
    public static File bibliotecaSeleccionada=new File(Properties.getProperty("BibliotecaPredeterminada"));
    public static Usuario user;
    
    @Override
    public void start(Stage stage) throws IOException {
        primaryStage=stage;
        scene = new Scene(loadFXML("Login"));
        stage.setScene(scene);
        stage.setTitle("Dustless");
        stage.show();
        Image icon = new Image(getClass().getResourceAsStream("/images/logoempresa.jpg"));
        primaryStage.getIcons().add(icon);
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }
    //obtener el stage principal
    public static Stage getPrimaryStage(){
        return primaryStage;
    }
    //obtenere un stage modal
    public static Stage getModalStage(){
        return modalStage;
    }
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {        
        launch();
    }
    
    //crear una ventana modal
    public static void launchModal(String ventana) throws IOException{
        //se crea un stage y un scene 
        modalStage=new Stage();
        modalScene=new Scene(loadFXML(ventana));
        //se le asigna el scene al stage
        modalStage.setScene(modalScene);
        //se le asigna el padre al stage y se le hace que sea modal
        modalStage.initOwner(primaryStage);
        modalStage.initModality(Modality.WINDOW_MODAL);
        modalStage.setTitle(ventana);
        modalStage.show();
    }    
}

/*
#
#Thu Apr 24 12:35:43 CEST 2025
Recordar=0
Usuario=EVA-01
BibliotecaPredeterminada=src\\main\\resources\\com\\mycompany\\tfg\\bibliotecas\\MiBiblioteca

*/