package com.anchelia.controlfacial

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class VisitantesFragment : Fragment() {

    private lateinit var etNombre: EditText
    private lateinit var etDni: EditText
    private lateinit var etMotivo: EditText
    private lateinit var etFecha: EditText
    private lateinit var etHora: EditText
    private lateinit var btnRegistrar: Button
    private lateinit var tvSinVisitantes: TextView
    private lateinit var recyclerVisitantes: RecyclerView
    private lateinit var adapter: VisitantesAdapter

    private var visitanteEditando: Visitante? = null
    private val calendar = Calendar.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_visitantes, container, false)

        etNombre = view.findViewById(R.id.et_nombre_visitante)
        etDni = view.findViewById(R.id.et_dni_visitante)
        etMotivo = view.findViewById(R.id.et_motivo_visita)
        etFecha = view.findViewById(R.id.et_fecha_visita)
        etHora = view.findViewById(R.id.et_hora_visita)
        btnRegistrar = view.findViewById(R.id.btn_registrar_visitante)
        tvSinVisitantes = view.findViewById(R.id.tv_sin_visitantes)
        recyclerVisitantes = view.findViewById(R.id.recycler_visitantes)

        configurarRecyclerView()
        configurarDateTimePickers()

        btnRegistrar.setOnClickListener {
            if (visitanteEditando != null) {
                actualizarVisitante()
            } else {
                registrarVisitante()
            }
        }

        actualizarVista()
        return view
    }

    private fun configurarRecyclerView() {
        recyclerVisitantes.layoutManager = LinearLayoutManager(context)
        adapter = VisitantesAdapter(
            VisitantesData.visitantes,
            onEditClick = { visitante -> editarVisitante(visitante) },
            onDeleteClick = { visitante -> confirmarEliminar(visitante) }
        )
        recyclerVisitantes.adapter = adapter
    }

    private fun configurarDateTimePickers() {
        etFecha.setOnClickListener {
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    etFecha.setText(formato.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        etHora.setOnClickListener {
            TimePickerDialog(
                requireContext(),
                { _, hour, minute ->
                    calendar.set(Calendar.HOUR_OF_DAY, hour)
                    calendar.set(Calendar.MINUTE, minute)
                    val formato = SimpleDateFormat("HH:mm", Locale.getDefault())
                    etHora.setText(formato.format(calendar.time))
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()
        }
    }

    private fun registrarVisitante() {
        val nombre = etNombre.text.toString().trim()
        val dni = etDni.text.toString().trim()
        val motivo = etMotivo.text.toString().trim()
        val fecha = etFecha.text.toString().trim()
        val hora = etHora.text.toString().trim()

        if (!validarCampos(nombre, dni, motivo, fecha, hora)) return

        val nuevoVisitante = Visitante(
            id = UUID.randomUUID().toString(),
            nombre = nombre,
            dni = dni,
            motivo = motivo,
            fecha = fecha,
            hora = hora,
            estado = EstadoVisitante.PENDIENTE
        )

        VisitantesData.visitantes.add(0, nuevoVisitante)
        adapter.actualizarLista()
        limpiarFormulario()
        actualizarVista()

        Toast.makeText(context, "Visitante registrado exitosamente", Toast.LENGTH_SHORT).show()
    }

    private fun editarVisitante(visitante: Visitante) {
        visitanteEditando = visitante

        etNombre.setText(visitante.nombre)
        etDni.setText(visitante.dni)
        etMotivo.setText(visitante.motivo)
        etFecha.setText(visitante.fecha)
        etHora.setText(visitante.hora)

        btnRegistrar.text = "Actualizar visitante"

        // Scroll hacia arriba para ver el formulario
        view?.findViewById<androidx.core.widget.NestedScrollView>(R.id.scroll_visitantes)?.smoothScrollTo(0, 0)
    }

    private fun actualizarVisitante() {
        val nombre = etNombre.text.toString().trim()
        val dni = etDni.text.toString().trim()
        val motivo = etMotivo.text.toString().trim()
        val fecha = etFecha.text.toString().trim()
        val hora = etHora.text.toString().trim()

        if (!validarCampos(nombre, dni, motivo, fecha, hora)) return

        visitanteEditando?.apply {
            this.nombre = nombre
            this.dni = dni
            this.motivo = motivo
            this.fecha = fecha
            this.hora = hora
        }

        adapter.actualizarLista()
        limpiarFormulario()
        visitanteEditando = null
        btnRegistrar.text = "Registrar visitante"

        Toast.makeText(context, "Visitante actualizado exitosamente", Toast.LENGTH_SHORT).show()
    }

    private fun confirmarEliminar(visitante: Visitante) {
        AlertDialog.Builder(requireContext())
            .setTitle("Eliminar visitante")
            .setMessage("¿Estás seguro de eliminar a ${visitante.nombre}?")
            .setPositiveButton("Eliminar") { _, _ ->
                VisitantesData.visitantes.remove(visitante)
                adapter.actualizarLista()
                actualizarVista()
                Toast.makeText(context, "Visitante eliminado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun validarCampos(nombre: String, dni: String, motivo: String, fecha: String, hora: String): Boolean {
        if (nombre.isEmpty()) {
            Toast.makeText(context, "Ingrese el nombre del visitante", Toast.LENGTH_SHORT).show()
            return false
        }
        if (dni.isEmpty() || dni.length != 8) {
            Toast.makeText(context, "Ingrese un DNI válido de 8 dígitos", Toast.LENGTH_SHORT).show()
            return false
        }
        if (motivo.isEmpty()) {
            Toast.makeText(context, "Ingrese el motivo de la visita", Toast.LENGTH_SHORT).show()
            return false
        }
        if (fecha.isEmpty()) {
            Toast.makeText(context, "Seleccione la fecha de visita", Toast.LENGTH_SHORT).show()
            return false
        }
        if (hora.isEmpty()) {
            Toast.makeText(context, "Seleccione la hora de visita", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun limpiarFormulario() {
        etNombre.text.clear()
        etDni.text.clear()
        etMotivo.text.clear()
        etFecha.text.clear()
        etHora.text.clear()
    }

    private fun actualizarVista() {
        if (VisitantesData.visitantes.isEmpty()) {
            tvSinVisitantes.visibility = View.VISIBLE
            recyclerVisitantes.visibility = View.GONE
        } else {
            tvSinVisitantes.visibility = View.GONE
            recyclerVisitantes.visibility = View.VISIBLE
        }
    }
}