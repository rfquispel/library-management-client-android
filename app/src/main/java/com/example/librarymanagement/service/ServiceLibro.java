package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Libro;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

// Interface de servicio para operaciones CRUD con libros
public interface ServiceLibro {

    // Registra un nuevo libro en la base de datos
    @POST("servicio/libro")
    public Call<Libro> registra(@Body Libro objLibro);

    // Busca libros que coincidan exactamente con el título especificado
    @GET("servicio/libro/porTituloIgual/{titulo}")
    public Call<List<Libro>> listaLibroPorTituloIgual(@Path("titulo") String titulo);

}
