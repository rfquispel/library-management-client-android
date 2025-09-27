package com.example.librarymanagement.util;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

// Clase utilitaria para gestionar conexiones REST con patrón Singleton
public class ConnectionRest {

    // Instancia única de Retrofit (Patrón Singleton)
    private static Retrofit retrofit ;

    // ==================== CONFIGURACIÓN DE DOMINIOS API ====================
    
    // DESARROLLO LOCAL
    private static final String URL_EMULATOR = "http://10.0.2.2:8080/";           // Para emulador Android
    private static final String URL_LOCAL_IP = "http://192.168.18.142:8080/";     // IP del equipo con el backend en la red local
    private static final String URL_LOCALHOST = "http://localhost:8080/";         // Para pruebas locales
    
    // SERVIDORES EN LA NUBE (Opciones comunes)
    private static final String URL_HEROKU = "https://app-rest-cibertec-210f267f7414.herokuapp.com/";  // Heroku (gratis)
    private static final String URL_RAILWAY = "https://tu-app.up.railway.app/";   // Railway (moderno)
    private static final String URL_RENDER = "https://tu-app.onrender.com/";      // Render (gratis)
    private static final String URL_VERCEL = "https://tu-api.vercel.app/";        // Vercel (serverless)
    
    // SERVIDORES PROFESIONALES
    private static final String URL_PRODUCTION = "https://api.tudominio.com/";    // Dominio personalizado
    private static final String URL_AWS = "https://tu-api.amazonaws.com/";        // AWS API Gateway
    
    // CONFIGURACIÓN ACTIVA (Cambiar según necesites)
    private static final String URL = URL_LOCAL_IP;  // ← CAMBIAR AQUÍ

    // Retorna instancia única de Retrofit configurada con Gson
    public static Retrofit getConnection(){
        // Inicialización lazy: crea instancia solo si no existe
        if (retrofit == null){
            retrofit = new Retrofit.Builder().baseUrl(URL).addConverterFactory(GsonConverterFactory.create()).build();
        }
        return retrofit;
    }


}
