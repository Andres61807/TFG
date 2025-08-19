package com.mycompany.tfg.apiservice;

import java.util.List;

import com.mycompany.tfg.entities.Libro;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface LibroApiService {
    
    @GET("libro/listado")
    Call<List<Libro>> getAllLibros();

    @GET("libro/listado/biblioteca/{id}")
    Call<List<Libro>> getLibrosUsuario(@Path("id")Long id);

    @GET("libro/listado/editorial/{id}")
    Call<List<Libro>> getLibrosEditorial(@Path("id")Long id);
}
