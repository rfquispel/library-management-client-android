# 📱 Aplicación Android - Gestión de Biblioteca

<div align="center">

![Android](https://img.shields.io/badge/Android-API%2026+-brightgreen.svg)
![Java](https://img.shields.io/badge/Java-17-orange.svg)
![Gradle](https://img.shields.io/badge/Gradle-8.0+-blue.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

**Aplicación móvil Android para la gestión completa de libros con interfaz intuitiva y validaciones inteligentes**

</div>

## 📋 Descripción

Aplicación Android para la gestión de libros desarrollada en Java. Permite agregar, consultar, modificar y eliminar libros con información detallada. La aplicación consume servicios REST y incluye validaciones en tiempo real.

## ✨ Características Principales

- 📖 **Gestión de Libros**: Agregar, consultar, editar y eliminar libros
-  **Búsqueda y Filtrado**: Encuentra libros por título, autor, categoría o año
- ⚡ **Validaciones**: Verificación de formatos y duplicados en tiempo real
- 🌐 **API REST**: Integración con servicios web para datos dinámicos
- 📱 **Material Design**: Interfaz moderna y responsive
- 🛡️ **Confirmaciones**: Diálogos de seguridad para acciones importantes

## 🛠️ Tecnologías Utilizadas

### Android
- **Java 17** - Lenguaje de programación principal
- **Android SDK API 26+** - Plataforma de desarrollo (minSdk: 26, targetSdk: 34)
- **Material Design Components** - Componentes de interfaz
- **Retrofit 2** - Cliente HTTP para consumo de API REST
- **Gson** - Serialización/deserialización JSON

### Herramientas de Desarrollo
- **Android Studio** - IDE de desarrollo
- **Gradle** - Sistema de construcción
- **Git** - Control de versiones

## 🚀 Instalación y Configuración

### Prerrequisitos
- Android Studio Arctic Fox o superior
- JDK 17 o superior
- SDK de Android (API nivel 26 o superior)
- Dispositivo Android o emulador con API 26+ (Android 8.0+)

### 1. Clonar el repositorio
```bash
git clone https://github.com/rfquispel/library-management-client-android.git
cd library-management-client-android
```

### 2. Abrir en Android Studio
- Abrir Android Studio
- Seleccionar "Open an existing Android Studio project"
- Navegar hasta la carpeta del proyecto y seleccionarla

### 3. Configurar las dependencias
El archivo `build.gradle` ya incluye todas las dependencias necesarias:

```gradle
dependencies {
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.10.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
}
```

### 4. Ejecutar la aplicación
- Conectar un dispositivo Android o iniciar un emulador
- Hacer clic en el botón "Run" o presionar `Shift + F10`

## 📡 API REST Consumida

### Configuración de Endpoints (Desarrollo Local)
```java
// DESARROLLO LOCAL - Configurar según tu entorno
private static final String URL_EMULATOR = "http://10.0.2.2:8080/";           // Para emulador Android
private static final String URL_LOCAL_IP = "http://192.168.18.142:8080/";     // IP del equipo con el backend en la red local
private static final String URL_LOCALHOST = "http://localhost:8080/";         // Para pruebas locales
```

**Instrucciones de uso:**
- **Emulador Android**: Usar `URL_EMULATOR` (10.0.2.2 es la IP del host desde el emulador)
- **Dispositivo físico**: Usar `URL_LOCAL_IP` con la IP real de tu equipo en la red local
- **Pruebas locales**: Usar `URL_LOCALHOST` para testing directo

### Servicios Utilizados
```
GET /pais                           # Obtener lista de países
GET /categoriaLibro                 # Obtener categorías de libros
GET /libro                          # Obtener lista completa de libros
POST /libro                         # Registrar nuevo libro
PUT /libro                          # Actualizar libro existente
DELETE /libro/{id}                  # Eliminar libro por ID
GET /libro/listaPorTituloIgual/{titulo}  # Verificar duplicados
GET /libro/buscarPorTitulo/{titulo} # Buscar libros por título
```

## 🏗️ Arquitectura del Proyecto

```
app/src/main/
├── java/com/example/semana06/
│   ├── entity/                     # Entidades del modelo
│   │   ├── Libro.java             # Modelo de libro
│   │   ├── Categoria.java         # Modelo de categoría
│   │   └── Pais.java              # Modelo de país
│   ├── service/                    # Interfaces de servicios REST
│   │   ├── ServiceLibro.java      # Servicio de libros
│   │   ├── ServiceCategoriaLibro.java # Servicio de categorías
│   │   └── ServicePais.java       # Servicio de países
│   ├── util/                       # Utilidades
│   │   ├── ConnectionRest.java    # Configuración Retrofit
│   │   ├── ValidacionUtil.java    # Utilidades de validación
│   │   └── FunctionUtil.java      # Funciones auxiliares
│   └── MainActivity.java           # Actividad principal
├── res/
│   ├── layout/
│   │   └── activity_main.xml      # Diseño de la pantalla principal
│   ├── values/
│   │   ├── strings.xml            # Textos de la aplicación
│   │   ├── colors.xml             # Colores del tema
│   │   └── themes.xml             # Temas de la aplicación
│   └── drawable/                   # Recursos gráficos
└── AndroidManifest.xml            # Configuración de la aplicación
```

## 🔧 Configuración de la Aplicación

### Validaciones Implementadas

#### Título
- **Patrón**: `[\\p{L}\\p{M} ]{3,30}`
- **Descripción**: Entre 3 y 30 caracteres, solo letras y espacios
- **Ejemplo válido**: "Don Quijote de la Mancha"

#### Año de Publicación
- **Patrón**: `[1-2][0-9]{3}`
- **Descripción**: Años entre 1000 y 2999
- **Ejemplo válido**: "2023"

#### Serie
- **Patrón**: `[A-Z]{3}[0-9]{8}`
- **Descripción**: 3 letras mayúsculas seguidas de 8 dígitos
- **Ejemplo válido**: "ABC12345678"

## 📱 Funcionalidades

### Gestión de Libros
- Agregar, listar, editar y eliminar libros
- Búsqueda por título, autor, categoría o año
- Formulario con validaciones automáticas

### Interfaz
- Material Design Components
- Navegación intuitiva
- Indicadores de carga
- Diálogos de confirmación

## 🧪 Pruebas

- Validación de campos con datos válidos e inválidos
- Pruebas de conectividad con y sin internet
- Verificación de registro exitoso y limpieza del formulario

## 📦 Construcción y Despliegue

### Generar APK de Debug
```bash
./gradlew assembleDebug
```

### Generar APK de Release
```bash
./gradlew assembleRelease
```

El APK generado se encontrará en:
```
app/build/outputs/apk/debug/app-debug.apk
app/build/outputs/apk/release/app-release-unsigned.apk
```

## 🎨 Características de la Interfaz

- **Pantalla Principal**: Lista de libros con opciones de búsqueda y filtrado
- **Formulario**: Campos validados con selectores dinámicos
- **Navegación**: Transiciones fluidas y diálogos de confirmación
- **Estados**: Indicadores de carga y mensajes contextuales

## 🤝 Contribución

1. Fork del proyecto
2. Crear una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit de tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

##  Mejoras Futuras

- Base de datos local (Room) para funcionar offline
- Exportación de datos (PDF, Excel)
- Integración con códigos de barras (ISBN)
- Dashboard

## 📞 Contacto y Soporte

- **Autor**: Ricardo Fermin Quispe Lujan
- **GitHub**: [@rfquispel](https://github.com/rfquispel)
- **Repositorio**: [library-management-client-android](https://github.com/rfquispel/library-management-client-android.git)

## 🙏 Agradecimientos

- Android Developer Team por la documentación
- Comunidad de desarrolladores Android
- Colaboradores del proyecto

---

<div align="center">

**⭐ Si este proyecto te ha sido útil, no olvides darle una estrella ⭐**

Made with ❤️ by [Ricardo Fermin Quispe Lujan](https://github.com/rfquispel)

</div>