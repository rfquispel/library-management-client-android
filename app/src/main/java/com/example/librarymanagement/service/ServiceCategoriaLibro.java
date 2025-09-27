package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Categoria;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

// Interface de servicio para operaciones REST con categorías de libros
public interface ServiceCategoriaLibro {

    // Obtiene lista completa de categorías disponibles desde el servidor
    @GET("servicio/util/listaCategoriaDeLibro")
    public Call<List<Categoria>> listaTodos();

}
