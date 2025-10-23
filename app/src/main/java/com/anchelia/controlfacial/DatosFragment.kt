package com.anchelia.controlfacial

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment

class DatosFragment : Fragment() {

    private var imgPerfil: ImageView? = null
    private var tvNombre: TextView? = null
    private var tvNombreDato: TextView? = null
    private var tvDni: TextView? = null
    private var tvCorreo: TextView? = null
    private var tvCasa: TextView? = null
    private var btnEditar: Button? = null
    private var btnActualizarFoto: Button? = null

    private val editarLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        try {
            Log.d("DatosFragment", "Result code: ${result.resultCode}")
            if (result.resultCode == Activity.RESULT_OK) {
                actualizarDatos()
                Toast.makeText(context, "Datos actualizados correctamente", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            Log.e("DatosFragment", "Error en editarLauncher: ${e.message}", e)
            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d("DatosFragment", "onCreateView iniciado")

        val view = inflater.inflate(R.layout.fragment_datos, container, false)

        try {
            // Inicializar vistas
            imgPerfil = view.findViewById(R.id.img_perfil)
            tvNombre = view.findViewById(R.id.tv_nombre)
            tvNombreDato = view.findViewById(R.id.tv_nombre_dato)
            tvDni = view.findViewById(R.id.tv_dni)
            tvCorreo = view.findViewById(R.id.tv_correo)
            tvCasa = view.findViewById(R.id.tv_casa)
            btnEditar = view.findViewById(R.id.btn_editar)
            btnActualizarFoto = view.findViewById(R.id.btn_actualizar_foto)

            Log.d("DatosFragment", "Vistas inicializadas correctamente")

            // Verificar que todas las vistas se encontraron
            if (imgPerfil == null || tvNombre == null || tvDni == null ||
                tvCorreo == null || tvCasa == null || btnEditar == null ||
                btnActualizarFoto == null) {
                Log.e("DatosFragment", "Algunas vistas son null")
                Toast.makeText(context, "Error: No se pudieron cargar las vistas", Toast.LENGTH_LONG).show()
                return view
            }

            actualizarDatos()

            btnEditar?.setOnClickListener {
                try {
                    Log.d("DatosFragment", "Botón editar clickeado")
                    val intent = Intent(requireContext(), EditarDatosActivity::class.java)
                    editarLauncher.launch(intent)
                } catch (e: Exception) {
                    Log.e("DatosFragment", "Error al abrir EditarDatosActivity: ${e.message}", e)
                    Toast.makeText(context, "Error al abrir editor: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }

            btnActualizarFoto?.setOnClickListener {
                Toast.makeText(context, "Función para actualizar foto facial", Toast.LENGTH_SHORT).show()
            }

        } catch (e: Exception) {
            Log.e("DatosFragment", "Error en onCreateView: ${e.message}", e)
            Toast.makeText(context, "Error al cargar vista: ${e.message}", Toast.LENGTH_LONG).show()
        }

        return view
    }

    private fun actualizarDatos() {
        try {
            Log.d("DatosFragment", "Actualizando datos...")
            val usuario = UsuarioData.usuario

            tvNombre?.text = usuario.nombreCompleto
            tvNombreDato?.text = usuario.nombreCompleto
            tvDni?.text = usuario.dni
            tvCorreo?.text = usuario.correo
            tvCasa?.text = usuario.numeroCasa
            imgPerfil?.setImageResource(usuario.fotoPerfilResId)

            Log.d("DatosFragment", "Datos actualizados: ${usuario.nombreCompleto}")
        } catch (e: Exception) {
            Log.e("DatosFragment", "Error al actualizar datos: ${e.message}", e)
            Toast.makeText(context, "Error al actualizar: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d("DatosFragment", "onResume llamado")
        actualizarDatos()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Limpiar referencias
        imgPerfil = null
        tvNombre = null
        tvNombreDato = null
        tvDni = null
        tvCorreo = null
        tvCasa = null
        btnEditar = null
        btnActualizarFoto = null
    }
}