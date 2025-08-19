/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import nl.siegmann.epublib.domain.Book;
import nl.siegmann.epublib.epub.EpubReader;
import java.util.List;
import nl.siegmann.epublib.domain.Date;

/**
 *
 * @author Andres
 */
public class Ebooks {

    //obtener el titulo de un libro a traves de sus metadatos
    public static String getTitulo(File ebook) {
        try {
            EpubReader reader=new EpubReader();
            Book book= reader.readEpub(new FileInputStream(ebook));
            
            String titulo=book.getMetadata().getTitles().get(0);
            return titulo;
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return "";
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        } 
    }    
    //obtener los generos de un libro a traves de sus metadatos
    public static String getGeneros(File ebook) {
        try {
            EpubReader reader=new EpubReader();
            Book book=reader.readEpub(new FileInputStream(ebook));
            List<String> generos=book.getMetadata().getSubjects();
            return generos.toString();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return "";
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        }
    }
    //Obtener el lenguage del libro a traves de los metadatos
    public static String getLanguage(File ebook) {
        try {
            EpubReader reader=new EpubReader();
            Book book=reader.readEpub(new FileInputStream(ebook));
           
            String language=book.getMetadata().getLanguage();
            return language;
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return "";
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        }
    }
    //obtener el autor a traves de los metadatos del libro
    public static String getAutor(File ebook) {
        try {
            EpubReader reader=new EpubReader();
            Book book=reader.readEpub(new FileInputStream(ebook));     
            String language=book.getMetadata().getAuthors().toString();
            return language;
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return "";
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        }
    }
    
    //obtener la sinopsis del libro a partir de los metadatos 
    public static String getSinopsis(File ebook) {
        try {
            EpubReader reader=new EpubReader();
            Book book=reader.readEpub(new FileInputStream(ebook)); 
            String language=book.getMetadata().getDescriptions().toString();
            return language;
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return "";
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        }
    }
    
    //obtener la fecha de publicacion a traves de los metadatos del libro
    public static String getDate(File ebook) {
        try {
            EpubReader reader=new EpubReader();
            Book book=reader.readEpub(new FileInputStream(ebook));
            List<Date> dates = book.getMetadata().getDates();
            String date=dates.toString();
            return date;
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return "";
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        }
    }
    
    //metodo que obtiene el contenido de un libro y elimina todo el html que contiene 
    public static String getContentBook(File ebook){
        try {
            EpubReader reader=new EpubReader();
            Book book=reader.readEpub(new FileInputStream(ebook));
            StringBuilder libro=new StringBuilder();
            book.getContents().forEach(resource -> {
            String contenido;
                try {
                    contenido = new String(resource.getData(),"UTF-8");
                    libro.append(contenido.replaceAll("<[^>]*>", "").replaceAll("&lt;&lt;", "").trim());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            return libro.toString();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return "";
    }
    
}
