package com.anchelia.controlfacial

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditarDatosActivity : AppCompatActivity() {

    private lateinit var etCorreo: EditText
    private lateinit var etCasa: EditText
    private lateinit var tvNombre: TextView
    private lateinit var tvDni: TextView
    private lateinit var btnGuardar: Button
    private lateinit var btnCancelar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            Log.d("EditarDatosActivity", "onCreate iniciado")
            setContentView(R.layout.activity_editar_datos)

            supportActionBar?.title = "Editar Información"
            supportActionBar?.setDisplayHomeAsUpEnabled(true)

            // Inicializar vistas
            etCorreo = findViewById(R.id.et_correo)
            etCasa = findViewById(R.id.et_casa)
            tvNombre = findViewById(R.id.tv_nombre_no_editable)
            tvDni = findViewById(R.id.tv_dni_no_editable)
            btnGuardar = findViewById(R.id.btn_guardar)
            btnCancelar = findViewById(R.id.btn_cancelar)

            Log.d("EditarDatosActivity", "Vistas inicializadas")

            // Cargar datos actuales
            cargarDatos()

            btnGuardar.setOnClickListener {
                guardarCambios()
            }

            btnCancelar.setOnClickListener {
                finish()
            }

        } catch (e: Exception) {
            Log.e("EditarDatosActivity", "Error en onCreate: ${e.message}", e)
            Toast.makeText(this, "Error al cargar: ${e.message}", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun cargarDatos() {
        try {
            val usuario = UsuarioData.usuario
            tvNombre.text = usuario.nombreCompleto
            tvDni.text = usuario.dni
            etCorreo.setText(usuario.correo)
            etCasa.setText(usuario.numeroCasa)
            Log.d("EditarDatosActivity", "Datos cargados correctamente")
        } catch (e: Exception) {
            Log.e("EditarDatosActivity", "Error al cargar datos: ${e.message}", e)
            Toast.makeText(this, "Error al cargar datos: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun guardarCambios() {
        try {
            val nuevoCorreo = etCorreo.text.toString().trim()
            val nuevaCasa = etCasa.text.toString().trim()

            // Validaciones
            if (nuevoCorreo.isEmpty() || nuevaCasa.isEmpty()) {
                Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show()
                return
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(nuevoCorreo).matches()) {
                Toast.makeText(this, "Ingrese un correo válido", Toast.LENGTH_SHORT).show()
                return
            }

            // Actualizar datos
            UsuarioData.usuario.correo = nuevoCorreo
            UsuarioData.usuario.numeroCasa = nuevaCasa

            Log.d("EditarDatosActivity", "Datos guardados: correo=$nuevoCorreo, casa=$nuevaCasa")

            setResult(Activity.RESULT_OK)
            Toast.makeText(this, "Datos actualizados", Toast.LENGTH_SHORT).show()
            finish()

        } catch (e: Exception) {
            Log.e("EditarDatosActivity", "Error al guardar: ${e.message}", e)
            Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}