package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Pais;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

// Interface de servicio para operaciones REST con países
public interface ServicePais {

    // Obtiene lista completa de países disponibles desde el servidor
    @GET("servicio/util/listaPais")
    public Call<List<Pais>> listaTodos();

}
