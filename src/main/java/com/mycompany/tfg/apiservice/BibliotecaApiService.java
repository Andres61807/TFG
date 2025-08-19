package com.mycompany.tfg.apiservice;



import retrofit2.Call;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface BibliotecaApiService {

    @POST("biblioteca/comprar")
    Call<Void> compraLibro(@Query("idBiblioteca")Long idBiblioteca, @Query("idLibro")Long idLibro);
}
