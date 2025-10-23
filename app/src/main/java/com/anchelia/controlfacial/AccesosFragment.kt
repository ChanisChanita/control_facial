package com.anchelia.controlfacial

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class AccesosFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AccesosAdapter
    private lateinit var etFechaInicio: EditText
    private lateinit var etFechaFin: EditText
    private lateinit var spinnerEstado: Spinner
    private lateinit var btnFiltrar: Button
    private lateinit var btnLimpiar: Button

    private val calendar = Calendar.getInstance()
    private val todosLosAccesos = listOf(
        Acceso("19 Oct 2025", "08:45 AM", true, R.drawable.ic_profile_placeholder),
        Acceso("18 Oct 2025", "06:30 PM", true, R.drawable.ic_profile_placeholder),
        Acceso("18 Oct 2025", "02:15 PM", false, R.drawable.ic_profile_placeholder),
        Acceso("17 Oct 2025", "07:20 AM", true, R.drawable.ic_profile_placeholder),
        Acceso("16 Oct 2025", "09:00 AM", true, R.drawable.ic_profile_placeholder),
        Acceso("15 Oct 2025", "03:45 PM", false, R.drawable.ic_profile_placeholder),
        Acceso("14 Oct 2025", "08:30 AM", true, R.drawable.ic_profile_placeholder)
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_accesos, container, false)

        recyclerView = view.findViewById(R.id.recycler_accesos)
        etFechaInicio = view.findViewById(R.id.et_fecha_inicio)
        etFechaFin = view.findViewById(R.id.et_fecha_fin)
        spinnerEstado = view.findViewById(R.id.spinner_estado)
        btnFiltrar = view.findViewById(R.id.btn_filtrar)
        btnLimpiar = view.findViewById(R.id.btn_limpiar)

        recyclerView.layoutManager = LinearLayoutManager(context)

        configurarSpinner()
        configurarDatePickers()

        adapter = AccesosAdapter(todosLosAccesos)
        recyclerView.adapter = adapter

        btnFiltrar.setOnClickListener {
            aplicarFiltros()
        }

        btnLimpiar.setOnClickListener {
            limpiarFiltros()
        }

        return view
    }

    private fun configurarSpinner() {
        val estados = arrayOf("Todos", "Permitido", "Denegado")
        val adapterSpinner = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, estados)
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerEstado.adapter = adapterSpinner
    }

    private fun configurarDatePickers() {
        etFechaInicio.setOnClickListener {
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    val formato = SimpleDateFormat("dd MMM yyyy", Locale("es", "ES"))
                    etFechaInicio.setText(formato.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        etFechaFin.setOnClickListener {
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    val formato = SimpleDateFormat("dd MMM yyyy", Locale("es", "ES"))
                    etFechaFin.setText(formato.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun aplicarFiltros() {
        var accesosFiltrados = todosLosAccesos.toList()

        // Filtrar por estado
        val estadoSeleccionado = spinnerEstado.selectedItem.toString()
        when (estadoSeleccionado) {
            "Permitido" -> accesosFiltrados = accesosFiltrados.filter { it.permitido }
            "Denegado" -> accesosFiltrados = accesosFiltrados.filter { !it.permitido }
        }

        // Filtrar por rango de fechas
        val fechaInicio = etFechaInicio.text.toString()
        val fechaFin = etFechaFin.text.toString()

        if (fechaInicio.isNotEmpty() && fechaFin.isNotEmpty()) {
            accesosFiltrados = accesosFiltrados.filter { acceso ->
                compararFechas(acceso.fecha, fechaInicio, fechaFin)
            }
        }

        adapter = AccesosAdapter(accesosFiltrados)
        recyclerView.adapter = adapter
    }

    private fun limpiarFiltros() {
        etFechaInicio.text.clear()
        etFechaFin.text.clear()
        spinnerEstado.setSelection(0)

        adapter = AccesosAdapter(todosLosAccesos)
        recyclerView.adapter = adapter
    }

    private fun compararFechas(fecha: String, inicio: String, fin: String): Boolean {
        try {
            val formato = SimpleDateFormat("dd MMM yyyy", Locale("es", "ES"))
            val fechaAcceso = formato.parse(fecha) ?: return false
            val fechaInicio = formato.parse(inicio) ?: return false
            val fechaFin = formato.parse(fin) ?: return false

            return fechaAcceso in fechaInicio..fechaFin
        } catch (e: Exception) {
            return true
        }
    }
}