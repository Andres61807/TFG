package com.mycompany.tfg.apiservice;

import com.mycompany.tfg.entities.Usuario;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;


public interface UsuarioApiService {

    //obtener un usuario por su nombre o correo
    @GET("usuario/credenciales/{usuario}")
    Call<Usuario> comprobarCredenciales(@Path("usuario") String usuario);

    //hacer login a un usuario
    @GET("usuario/login")
    Call<Usuario> loginUser(@Query("usuario")String usuario, @Query("pass")String pass); 

    //Crear un nuevo usuario
    @POST("usuario")
    Call<Usuario> createUser(@Body Usuario usuario);

    @PATCH("usuario")
    Call<Usuario> updateUser(@Body Usuario usuario);
}
