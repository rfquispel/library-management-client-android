package com.example.librarymanagement.util;

import java.text.SimpleDateFormat;
import java.util.Date;

// Clase utilitaria con funciones de ayuda para fechas y constantes del sistema
public class FunctionUtil {

	// Constante para representar estado activo de registros
	public static int ESTADO_ACTIVO = 1;
	// Constante para representar estado inactivo de registros
	public static int ESTADO_INACTIVO = 0;

	// Retorna fecha y hora actual en formato "yyyy-MM-dd HH:mm:ss"
	public static String getFechaActualStringDateTime() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		return sdf.format(new Date());
	}

	// Retorna fecha actual en formato "yyyy-MM-dd" (solo fecha, sin hora)
	public static String getFechaActualString() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return sdf.format(new Date());
	}

	// Convierte un objeto Date a string con formato "yyyy-MM-dd HH:mm:ss"
	public static String getFechaStringDateTime(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		return sdf.format(date);
	}
	
	// Convierte un objeto Date a string con formato "yyyy-MM-dd" (solo fecha)
	public static String getFechaString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return sdf.format(date);
	}
	


}
