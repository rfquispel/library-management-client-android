package com.example.librarymanagement;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.librarymanagement.entity.Categoria;
import com.example.librarymanagement.entity.Libro;
import com.example.librarymanagement.entity.Pais;
import com.example.librarymanagement.service.ServiceCategoriaLibro;
import com.example.librarymanagement.service.ServiceLibro;
import com.example.librarymanagement.service.ServicePais;
import com.example.librarymanagement.util.ConnectionRest;
import com.example.librarymanagement.util.FunctionUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// Activity principal para el registro de libros con validaciones y consumo de APIs REST
public class MainActivity extends AppCompatActivity {

    // Constantes para valores predeterminados
    private static final String SELECCIONAR_PAIS = "[Seleccionar País]";
    private static final String SELECCIONAR_CATEGORIA = "[Seleccionar Categoría]";

    // Cambiar de Spinner a AutoCompleteTextView para países
    AutoCompleteTextView spnPais;
    ArrayAdapter<String> adaptadorPais;
    ArrayList<String> paises = new ArrayList<>();

    // Cambiar de Spinner a AutoCompleteTextView para categorías
    AutoCompleteTextView spnCategoria;
    ArrayAdapter<String> adaptadorCategoria;
    ArrayList<String> categorias = new ArrayList<>();

    // Servicios REST para comunicación con la API
    ServiceLibro serviceLibro;
    ServicePais servicePais;
    ServiceCategoriaLibro serviceCategoriaLibro;

    // Botón para enviar el formulario de registro
    Button btnRegistra;

    // Campos de texto para datos del libro
    EditText txtTitulo, txtAnio, txtSerie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Configuración del adaptador para países (AutoCompleteTextView)
        adaptadorPais = new ArrayAdapter<String>(this, android.R.layout.simple_dropdown_item_1line, paises);
        spnPais = findViewById(R.id.spnRegLibPais);
        spnPais.setAdapter(adaptadorPais);

        // Configuración del adaptador para categorías (AutoCompleteTextView)
        adaptadorCategoria = new ArrayAdapter<String>(this, android.R.layout.simple_dropdown_item_1line, categorias);
        spnCategoria = findViewById(R.id.spnRegLibCategoria);
        spnCategoria.setAdapter(adaptadorCategoria);

        // Inicialización de servicios REST mediante Retrofit
        servicePais = ConnectionRest.getConnection().create(ServicePais.class);
        serviceLibro = ConnectionRest.getConnection().create(ServiceLibro.class);
        serviceCategoriaLibro = ConnectionRest.getConnection().create(ServiceCategoriaLibro.class);

        // Carga inicial de datos desde la API
        cargaPais();
        cargaCategoria();

        // Referencias a componentes de entrada de texto
        txtTitulo = findViewById(R.id.txtRegLibTitulo);
        txtAnio = findViewById(R.id.txtRegLibAnio);
        txtSerie = findViewById(R.id.txtRegLibSerie);

        // Configuración del botón de registro con validaciones
        btnRegistra = findViewById(R.id.btnRegLibEnviar);
        btnRegistra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtener valores una sola vez
                String titulo = txtTitulo.getText().toString().trim();
                String anio = txtAnio.getText().toString().trim();
                String serie = txtSerie.getText().toString().trim();
                String paisText = spnPais.getText().toString().trim();
                String categoriaText = spnCategoria.getText().toString().trim();
                
                // Validaciones tempranas - salir rápido si falla
                if (titulo.isEmpty() || anio.isEmpty() || serie.isEmpty() || 
                    paisText.isEmpty() || categoriaText.isEmpty()) {
                    mensajeAlert("Complete todos los campos");
                    return;
                }
                
                // Validar selecciones por defecto
                if (paisText.startsWith("0 :") || categoriaText.startsWith("0 :")) {
                    mensajeAlert("Seleccione País y Categoría válidos");
                    return;
                }
                
                // Validaciones de formato - más eficientes
                if (titulo.length() < 3 || titulo.length() > 30 || 
                    !titulo.matches("[\\p{L}\\p{M} ]+")) {
                    mensajeAlert("Título: 3-30 caracteres, solo letras y espacios");
                    return;
                }
                
                if (!anio.matches("[1-2][0-9]{3}")) {
                    mensajeAlert("Año: 4 dígitos iniciando con 1 o 2");
                    return;
                }
                
                if (!serie.matches("[A-Z]{3}[0-9]{8}")) {
                    mensajeAlert("Serie: 3 letras mayúsculas + 8 números");
                    return;
                }
                
                // Parseo seguro de IDs
                try {
                    String[] paisParts = paisText.split(":", 2);
                    String[] categoriaParts = categoriaText.split(":", 2);
                    
                    if (paisParts.length < 2 || categoriaParts.length < 2) {
                        mensajeAlert("Formato de selección inválido");
                        return;
                    }
                    
                    int idPais = Integer.parseInt(paisParts[0].trim());
                    int idCategoria = Integer.parseInt(categoriaParts[0].trim());
                    
                    // Crear objetos solo si las validaciones pasan
                    Pais objPais = new Pais();
                    objPais.setIdPais(idPais);
                    
                    Categoria objCategoria = new Categoria();
                    objCategoria.setIdCategoria(idCategoria);
                    
                    Libro objLibro = new Libro();
                    objLibro.setTitulo(titulo);
                    objLibro.setAnio(Integer.parseInt(anio));
                    objLibro.setSerie(serie);
                    objLibro.setPais(objPais);
                    objLibro.setCategoria(objCategoria);
                    objLibro.setFechaRegistro(FunctionUtil.getFechaActualStringDateTime());
                    objLibro.setEstado(1);
                    
                    registraValida(objLibro);
                    
                } catch (NumberFormatException e) {
                    mensajeAlert("Error en el formato de País o Categoría");
                }
            }
        });
    }

    // Valida que el título no exista antes de registrar el libro
    void registraValida(Libro obj) {
        // Deshabilitar botón mientras procesa
        btnRegistra.setEnabled(false);
        btnRegistra.setText("Validando...");
        
        Call<List<Libro>> call = serviceLibro.listaLibroPorTituloIgual(obj.getTitulo());
        call.enqueue(new Callback<List<Libro>>() {
            @Override
            public void onResponse(Call<List<Libro>> call, Response<List<Libro>> response) {
                if (response.isSuccessful()) {
                    List<Libro> lstSalida = response.body();
                    if (lstSalida.isEmpty()) {
                        registra(obj);
                    } else {
                        mensajeAlert("El libro " + obj.getTitulo() + " ya existe");
                        // Rehabilitar botón
                        btnRegistra.setEnabled(true);
                        btnRegistra.setText("REGISTRAR");
                    }
                } else {
                    btnRegistra.setEnabled(true);
                    btnRegistra.setText("REGISTRAR");
                    mensajeAlert("Error al validar el libro");
                }
            }

            @Override
            public void onFailure(Call<List<Libro>> call, Throwable t) {
                btnRegistra.setEnabled(true);
                btnRegistra.setText("REGISTRAR");
                mensajeAlert("Error de conexión al validar");
            }
        });
    }

    // Carga la lista de países desde la API y actualiza el spinner
    void cargaPais() {
        Call<List<Pais>> call = servicePais.listaTodos();
        call.enqueue(new Callback<List<Pais>>() {
            @Override
            public void onResponse(Call<List<Pais>> call, Response<List<Pais>> response) {
                if (response.isSuccessful()) {
                    List<Pais> lst = response.body();
                    paises.clear();
                    paises.add(SELECCIONAR_PAIS); // Usar la constante
                    
                    if (lst != null && !lst.isEmpty()) {
                        for (Pais obj : lst) {
                            paises.add(obj.getIdPais() + " : " + obj.getNombre());
                        }
                    } else {
                        paises.add("0 : [No hay países disponibles]");
                    }
                } else {
                    paises.clear();
                    paises.add("0 : [Error al cargar países]");
                }
                
                adaptadorPais.notifyDataSetChanged();
                spnPais.setText(SELECCIONAR_PAIS, false); // Usar la constante
            }

            @Override
            public void onFailure(Call<List<Pais>> call, Throwable t) {
                paises.clear();
                paises.add("[Sin conexión - Países]");
                adaptadorPais.notifyDataSetChanged();
                spnPais.setText("[Sin conexión - Países]", false);
            }
        });
    }

    // Carga la lista de categorías desde la API y actualiza el spinner
    void cargaCategoria() {
        Call<List<Categoria>> call = serviceCategoriaLibro.listaTodos();
        call.enqueue(new Callback<List<Categoria>>() {
            @Override
            public void onResponse(Call<List<Categoria>> call, Response<List<Categoria>> response) {
                if (response.isSuccessful()) {
                    List<Categoria> lst = response.body();
                    categorias.clear();
                    categorias.add("[Seleccionar Categoría]");
                    
                    if (lst != null && !lst.isEmpty()) {
                        for (Categoria obj : lst) {
                            categorias.add(obj.getIdCategoria() + " : " + obj.getDescripcion());
                        }
                    } else {
                        categorias.add("0 : [No hay categorías disponibles]");
                    }
                } else {
                    categorias.clear();
                    categorias.add("0 : [Error al cargar categorías]");
                }
                
                adaptadorCategoria.notifyDataSetChanged();
                // ESTABLECER EL TEXTO POR DEFECTO
                spnCategoria.setText("[Seleccionar Categoría]", false);
            }

            @Override
            public void onFailure(Call<List<Categoria>> call, Throwable t) {
                categorias.clear();
                categorias.add("[Sin conexión - Categorías]");
                adaptadorCategoria.notifyDataSetChanged();
                // ESTABLECER EL TEXTO POR DEFECTO
                spnCategoria.setText("[Sin conexión - Categorías]", false);
            }
        });
    }

    // Registra el libro en la base de datos mediante la API
    void registra(Libro obj) {
        btnRegistra.setText("Registrando...");
        
        Call<Libro> call = serviceLibro.registra(obj);
        call.enqueue(new Callback<Libro>() {
            @Override
            public void onResponse(Call<Libro> call, Response<Libro> response) {
                btnRegistra.setEnabled(true);
                btnRegistra.setText("REGISTRAR");
                
                if (response.isSuccessful()) {
                    Libro objSalida = response.body();
                    mensajeAlert("Registro exitoso:\nID: " + objSalida.getIdLibro() + 
                               "\nTítulo: " + objSalida.getTitulo());
                    // Limpiar formulario después del registro exitoso
                    limpiarFormulario();
                } else {
                    mensajeAlert("Error al registrar el libro");
                }
            }

            @Override
            public void onFailure(Call<Libro> call, Throwable t) {
                btnRegistra.setEnabled(true);
                btnRegistra.setText("REGISTRAR");
                mensajeAlert("Error de conexión al registrar");
            }
        });
    }

    // Muestra mensaje temporal tipo Toast en la pantalla
    void mensajeToast(String mensaje) {
        Toast toast1 = Toast.makeText(getApplicationContext(), mensaje, Toast.LENGTH_LONG);
        toast1.show();
    }

    // Muestra mensaje de alerta modal con el texto especificado
    public void mensajeAlert(String msg) {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
        alertDialog.setMessage(msg);
        alertDialog.setCancelable(true);
        alertDialog.show();
    }

    // Método auxiliar para limpiar el formulario
    private void limpiarFormulario() {
        txtTitulo.setText("");
        txtAnio.setText("");
        txtSerie.setText("");

        // Solo establece el texto predeterminado si las listas están cargadas
        if (!paises.isEmpty()) {
            spnPais.setText(SELECCIONAR_PAIS, false);
        }

        if (!categorias.isEmpty()) {
            spnCategoria.setText(SELECCIONAR_CATEGORIA, false);
        }
    }
}