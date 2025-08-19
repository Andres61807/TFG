/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.util.List;

import com.mycompany.tfg.apiservice.BibliotecaApiService;
import com.mycompany.tfg.apiservice.LibroApiService;
import com.mycompany.tfg.apiservice.UsuarioApiService;
import com.mycompany.tfg.conexion.RetrofitClientInstance;
import com.mycompany.tfg.entities.Libro;
import com.mycompany.tfg.entities.Usuario;

import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;

/**
 *
 * @author Andres
 */
public class Conexion {
    
    private Retrofit retrofit=RetrofitClientInstance.getInstance().getRetrofit();


    //logear un nuevo usuario 
    public Usuario logUser(String usuario,String pass)  {
        UsuarioApiService usuarioApiService=retrofit.create(UsuarioApiService.class);
        Call<Usuario> call=usuarioApiService.loginUser(usuario, pass);
         try{
             Response<Usuario> response = call.execute();
            if (response.isSuccessful() && response.body()!=null){
                Usuario user=response.body();
                return user;
            } else {
                return null;
            }
        } catch (Exception e){
            return null;
        }   
    }
    
    public List<Libro> cargaLibros(){
        LibroApiService libroApiService=retrofit.create(LibroApiService.class);
        Call<List<Libro>> call=libroApiService.getAllLibros();
        try{
            Response<List<Libro>> response = call.execute();
            if (response.isSuccessful() && response.body()!=null){
                List<Libro> libros=response.body();
                return libros;
            } else {
                return null;
            }
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public List<Libro> cargaLibrosUsuario(Long id){
        LibroApiService libroApiService=retrofit.create(LibroApiService.class);
        Call<List<Libro>> call=libroApiService.getLibrosUsuario(id);
        try{
            Response<List<Libro>> response = call.execute();
            if (response.isSuccessful() && response.body()!=null){
                List<Libro> libros=response.body();
                return libros;
            } else {
                return null;
            }
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public List<Libro> cargaLibrosEditorial(Long id){
        LibroApiService libroApiService=retrofit.create(LibroApiService.class);
        Call<List<Libro>> call=libroApiService.getLibrosEditorial(id);
        try{
            Response<List<Libro>> response = call.execute();
            if (response.isSuccessful() && response.body()!=null){
                List<Libro> libros=response.body();
                return libros;
            } else {
                return null;
            }
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public void comprarLibro(Long idBiblioteca,Long idLibro){
        BibliotecaApiService bibliotecaApiService=retrofit.create(BibliotecaApiService.class);
        Call<Void> call=bibliotecaApiService.compraLibro(idBiblioteca,idLibro);
        try{
            call.execute();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    
}
