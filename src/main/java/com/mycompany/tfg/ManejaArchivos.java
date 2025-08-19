/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import static com.mycompany.tfg.App.bibliotecaSeleccionada;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Random;

import com.mycompany.tfg.entities.Libro;

/**
 *
 * @author Andres
 */
public class ManejaArchivos {
    /*
        Predeterminada
        src\\main\\resources\\com\\mycompany\\tfg\\bibliotecas\\MiBiblioteca
    */
    
    //cambiar la biblioteca predeterminada
    public static void setDefaultLibrary(File f){
        Properties.setProperty("BibliotecaPredeterminada",f.getAbsolutePath());
    }
    
    //obtener la biblioteca asignada como predeterminada
    public static String getDefaultLibrary(){
        String defaultLib=Properties.getProperty("BibliotecaPredeterminada");
        return defaultLib;
    } 
    
    //Obtener todas las bibliotecas locales
    public static File[] getLibraries(){
        ArrayList<String> keys=Properties.getLibraries();
        File[]paths=new File[keys.size()];
        for(int i=0;i<paths.length;i++){
            paths[i]=new File(Properties.getProperty(keys.get(i)));
        }        
        return paths;
    }
    
    //obtener todos los libros de una biblioteca
    public static List<File> getBooks(File library){
        ArrayList<File> subdirectories=new ArrayList<>();
        File[] children=library.listFiles();
        for (File asd:children){
            if(asd.isDirectory()){
                subdirectories.add(asd);
            }
        }
        return subdirectories;
    }
    
    //Crear una nueva biblioteca mientras no exita una con ese nombre y guardarlo en el archivo properties
    public static void createLibrary(File library){
        if(!library.exists()){
            library.mkdir();
            Properties.setProperty("PathLibrary_"+library.getName(), library.getAbsolutePath());
        }
    }
    
    //Crear el directorio donde albergar el libro
    public static File createBook(String library,String Book){
        File f=new File(Properties.getProperty("PathLibrary_"+library)+"\\"+Book);
        if (!f.exists()){
            f.mkdir();
            return f;
        } else {
            return null;
        }
    }
    
    //metodo recursivo para eliminar una carpeta y todo lo que contenga
    private static void matadorRecursivo(File biblioteca){
        //se obtienen los hijos 
        File[] hijos=biblioteca.listFiles();
        //se comprueba si tiene hijos
        if(hijos!=null){
            //se recorren los hijos
            for(File hijo:hijos){
                //si el hijo es un directorio se llama llama a si mismo y pasa el hijo, si no se elimina al hijo
                if (hijo.isDirectory()) {
                    matadorRecursivo(hijo);
                } else {
                    hijo.delete();
                }
            }
        }
        //se elimina la biblioteca 
        biblioteca.delete();
    }
      
    //metodo para eliminar un librod de una biblioteca concreta
    public static void removeBook(String library,String book){
        //se obtienen los hijos de la biblioteca a eliminar
        File f=new File(Properties.getProperty("PathLibrary_"+library)+"\\"+book);
        System.out.println(f.getAbsolutePath());
        matadorRecursivo(f);
    }
    //hasta aqui funcionan todos
    
    //Eliminar una biblioteca con todo lo que contiene y el path del archivo properties
    //Comprueba si es la biblioteca predeterminada y si lo es la sustituye por la biblioteca predeterminada de la aplicacion
    public static void remobeLibrary(File biblioteca){
        if(Properties.isDefault(biblioteca.getName())){
            Properties.setProperty("BibliotecaPredeterminada", "src\\main\\resources\\com\\mycompany\\tfg\\bibliotecas\\MiBiblioteca");
        }
        Properties.removeProperty("PathLibrary_"+biblioteca.getName());
        matadorRecursivo(biblioteca);
    }
    
    public static boolean existeLibro(Libro libroDB){
        List<File> books = ManejaArchivos.getBooks(bibliotecaSeleccionada);
        for(File f:books){
            if(f.getName().equals(libroDB.toString())){
                return true;
            } else {
                return false;
            }
        }
        return false;
    }
    
    //crea un string de longitud 10 y caracteres aleatorios
    public static String creaSemilla(){
        Random r=new Random();
        String a="k5D2f8E1qP0oL7mZy6Xj9Rb4Hc3sWtAvNwIxKuJgMhVpTrSeGdYnFiUaCb";
        String b="";
        for (int i=0;i<10;i++){
            String c=String.valueOf(a.charAt(r.nextInt(a.length())));
            b=b.concat(c);
        }
        return b;
    }
    //encripta la contraseña
    public static String encriptaPass(String password,String semilla){
        String pass=password.concat(semilla);
        try {
            MessageDigest mDigest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = mDigest.digest(pass.getBytes());
            String base64Hash = Base64.getEncoder().encodeToString(hashBytes);
            return base64Hash;
        } catch (NoSuchAlgorithmException ex) {
            ex.printStackTrace();
            return "";
        }
    }
}
