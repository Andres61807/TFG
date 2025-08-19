package com.mycompany.tfg.conexion;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClientInstance {
    private static final String BASE_URL = "http://localhost:8080/";
    
    private static RetrofitClientInstance instance;
    private Retrofit retrofit;
    
    private RetrofitClientInstance() {
     
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        
     
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(interceptor)
                .build();
        
             retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
    
    
    public static RetrofitClientInstance getInstance() {
        if (instance == null) {
            instance = new RetrofitClientInstance();
        }
        return instance;
    }
    
    public Retrofit getRetrofit() {
        return retrofit;
    }
}