package com.example.myapplicationlab2

// --- ESTAS SON LAS IMPORTACIONES QUE EVITAN LAS LETRAS ROJAS ---
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
// ---------------------------------------------------------------

class MainActivity : AppCompatActivity() {

    // Arreglo para guardar los objetos tipo Estudiante
    private val registroEstudiantes = ArrayList<Estudiante>()

    // Variable para controlar el resaltado de la lista
    private var filaSeleccionada: View? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Conectando variables con los IDs del diseño visual
        val inputNombre = findViewById<EditText>(R.id.inputNombre)
        val inputEdad = findViewById<EditText>(R.id.inputEdad)
        val inputDepto = findViewById<EditText>(R.id.inputDepto)
        val botonGuardar = findViewById<Button>(R.id.botonGuardar)
        val listaUsuarios = findViewById<ListView>(R.id.listaUsuarios)
        val textoResultado = findViewById<TextView>(R.id.textoResultado)

        // Configuración del adaptador
        val miAdaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, registroEstudiantes)
        listaUsuarios.adapter = miAdaptador

        // Evento al presionar el botón de guardar
        botonGuardar.setOnClickListener {
            val valorNombre = inputNombre.text.toString().trim()
            val valorEdad = inputEdad.text.toString().trim()
            val valorDepto = inputDepto.text.toString().trim()

            // 1. Verificamos que no falten datos
            if (valorNombre.isEmpty() || valorEdad.isEmpty() || valorDepto.isEmpty()) {
                Toast.makeText(this, "Aún hay campos vacíos, complétalos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Detiene el código aquí si hay error
            }

            // 2. Verificamos que el nombre solo tenga letras
            val soloLetras = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$".toRegex()
            if (!valorNombre.matches(soloLetras)) {
                inputNombre.error = "Error: Solo se permiten letras" // Muestra error rojo en el texto
                Toast.makeText(this, "Corrige el nombre ingresado", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Si todo está bien, guardamos al estudiante
            val nuevoEstudiante = Estudiante(valorNombre, valorEdad, valorDepto)
            registroEstudiantes.add(nuevoEstudiante)

            // Actualizamos lista y limpiamos campos
            miAdaptador.notifyDataSetChanged()
            inputNombre.text.clear()
            inputEdad.text.clear()
            inputDepto.text.clear()

            // Mensaje de éxito
            Toast.makeText(this, "Datos guardados con éxito", Toast.LENGTH_SHORT).show()
        }

        // Evento al tocar un elemento del ListView
        listaUsuarios.setOnItemClickListener { _, vista, posicion, _ ->

            // Quitamos color anterior y ponemos un azul claro (#BBDEFB) al nuevo
            filaSeleccionada?.setBackgroundColor(Color.TRANSPARENT)
            vista.setBackgroundColor(Color.parseColor("#BBDEFB"))
            filaSeleccionada = vista

            // Extraemos los datos del estudiante tocado
            val estudianteElegido = registroEstudiantes[posicion]

            // Cambiamos el texto inferior con un formato diferente
            textoResultado.text = "INFORMACIÓN:\n- Tiene ${estudianteElegido.anios} años.\n- Vive en el departamento de ${estudianteElegido.area}."
        }
    }
}