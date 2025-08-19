/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;

/**
 *
 * @author Andres
 */
public class Properties {
    
    private static final java.util.Properties PROPERTIES=new java.util.Properties();
    
    //obtener una propiedad        
    public static String getProperty(String property){
        try (InputStream input = new FileInputStream("src\\main\\resources\\com\\mycompany\\tfg\\conf.properties")) {
            // Cargar el archivo de propiedades
            PROPERTIES.load(input);
            String prop=PROPERTIES.getProperty(property);    
            input.close();
            return prop;
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        } 
    }
    //Eliminar una propiedad        
    public static void removeProperty(String key){
        try (InputStream input = new FileInputStream("src\\main\\resources\\com\\mycompany\\tfg\\conf.properties")) {
            // Cargar el archivo de propiedades
            PROPERTIES.load(input);   
            PROPERTIES.remove(key);
            OutputStream output=new FileOutputStream("src\\main\\resources\\com\\mycompany\\tfg\\conf.properties");
            PROPERTIES.store(output, null);
            output.close();
            input.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        } 
    }
    
    //guardar una propiedad 
    public static void setProperty(String property,String value){
        try (InputStream input = new FileInputStream("src\\main\\resources\\com\\mycompany\\tfg\\conf.properties")) {       
            PROPERTIES.load(input);
            PROPERTIES.setProperty(property, value);
            OutputStream output=new FileOutputStream("src\\main\\resources\\com\\mycompany\\tfg\\conf.properties");
            PROPERTIES.store(output, null);
            output.close();
            input.close();
        } catch (IOException ex) {
            ex.printStackTrace(); 
        }
    }
    
    //obtener todas la bibliotecas creadas por el usuario 
    public static ArrayList<String> getLibraries(){
        try (InputStream input = new FileInputStream("src\\main\\resources\\com\\mycompany\\tfg\\conf.properties")) {
            // Cargar el archivo de propiedades
            PROPERTIES.load(input);
            Enumeration<Object> keys = PROPERTIES.keys();
            ArrayList<String> claves=new ArrayList<>();
            while(keys.hasMoreElements()){
                Object key=keys.nextElement();
               if(key.toString().contains("PathLibrary_")){
                   claves.add(key.toString());
               }
            }            
            input.close();
            return claves;
        } catch (IOException ex) {
            ex.printStackTrace();
             return null;
        } 
    }
    
    //comprueba si la biblioteca que se le pasa es la predeterminada
    public static boolean isDefault(String property){
        
        try (InputStream input = new FileInputStream("src\\main\\resources\\com\\mycompany\\tfg\\conf.properties")) {
            // Cargar el archivo de propiedades
            PROPERTIES.load(input);
            File f=new File(PROPERTIES.getProperty("BibliotecaPredeterminada"));    
            input.close();
            if(f.getName().equals(property)){
                return true;
            } else{
                return false;
            }
        } catch (IOException ex) {
            ex.printStackTrace();
            
        } 
        return false;
    }
}
