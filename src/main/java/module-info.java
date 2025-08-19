
module com.mycompany.tfg {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.tfg;
    opens com.mycompany.tfg.entities;
    
    exports com.mycompany.tfg.entities;
    exports com.mycompany.tfg;
    //opens com.mycompany.tfg to javafx.fxml, com.fasterxml.jackson.databind, com.google.gson, retrofit2.converter.gson;
    
    requires epublib.core;
    requires java.persistence;
    requires java.sql;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;   

    requires retrofit2;
    requires retrofit2.converter.gson; 
    requires okhttp3;        
    requires okhttp3.logging;
}
