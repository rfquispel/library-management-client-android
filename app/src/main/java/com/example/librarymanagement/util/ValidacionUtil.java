package com.example.librarymanagement.util;

// Clase utilitaria con patrones de validación regex para formularios
public class ValidacionUtil {

    // Valida texto con acentos, de 2 a 20 caracteres
    public static final String TEXTO = "[a-zA-ZáéíóúñüÁÉÍÓÚÑÜ\\s]{2,20}";
    // Valida DNI peruano de 8 dígitos
    public static final String DNI = "[0-9]{8}";
    // Valida número de hijos de 0 a 10
    public static final String NUM_HIJOS = "[0-9]|[1][0]";
    // Valida sueldo con hasta 2 decimales
    public static final String SUELDO = "(\\d+)|(\\d+[.]\\d{1,2})";
    // Valida placa vehicular formato AA1234
    public static final String PLACA = "[A-Z]{2}\\d{4}";
    // Valida formato de correo electrónico estándar
    public static final String CORREO = "[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})";

    // Valida descripción larga con acentos, de 3 a 200 caracteres
    public static final String DESCRIPCION = "[a-zA-ZáéíóúñüÁÉÍÓÚÑÜ\\s]{3,200}";
    // Valida precio con un decimal (ej: 15.9)
    public static final String PRECIO = "\\d+[.]\\d";
    // Valida placa vehicular formato AAA123
    public static final String PLACA_FORMA_DOS = "[A-Z]{3}\\d{3}";
    // Valida stock con solo números enteros
    public static final String STOCK = "\\d+";
    // Valida fecha en formato YYYY-MM-DD
    public static final String FECHA = "((19|20)\\d\\d)-(0?[1-9]|1[012])-(0?[1-9]|[12][0-9]|3[01])";
    // Valida correo específicamente de Gmail
    public static final String CORREO_GMAIL = "[a-zA-Z]+(@gmail.com)";

    // Valida nombre completo con acentos, de 3 a 30 caracteres
    public static final String NOMBRE = "[a-zA-ZáéíóúñüÁÉÍÓÚÑÜ\\s]{3,30}";
    // Valida dirección con letras, números y espacios, de 3 a 30 caracteres
    public static final String DIRECCION = "[a-zA-ZáéíóúñüÁÉÍÓÚÑÜ\\s0-9]{3,30}";
    // Valida edad con exactamente 2 dígitos
    public static final String EDAD = "\\d{2}";
    // Valida sexo: solo F (Femenino) o M (Masculino)
    public static final String SEXO = "[FM]";

}
