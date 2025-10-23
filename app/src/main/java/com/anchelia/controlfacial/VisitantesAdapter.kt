package com.anchelia.controlfacial

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VisitantesAdapter(
    private val visitantes: MutableList<Visitante>,
    private val onEditClick: (Visitante) -> Unit,
    private val onDeleteClick: (Visitante) -> Unit
) : RecyclerView.Adapter<VisitantesAdapter.VisitanteViewHolder>() {

    class VisitanteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tv_nombre_visitante)
        val tvDni: TextView = view.findViewById(R.id.tv_dni_visitante)
        val tvMotivo: TextView = view.findViewById(R.id.tv_motivo_visitante)
        val tvFechaHora: TextView = view.findViewById(R.id.tv_fecha_hora_visitante)
        val tvEstado: TextView = view.findViewById(R.id.tv_estado_visitante)
        val btnEditar: ImageButton = view.findViewById(R.id.btn_editar_visitante)
        val btnEliminar: ImageButton = view.findViewById(R.id.btn_eliminar_visitante)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitanteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_visitante, parent, false)
        return VisitanteViewHolder(view)
    }

    override fun onBindViewHolder(holder: VisitanteViewHolder, position: Int) {
        val visitante = visitantes[position]

        holder.tvNombre.text = visitante.nombre
        holder.tvDni.text = "DNI: ${visitante.dni}"
        holder.tvMotivo.text = visitante.motivo
        holder.tvFechaHora.text = "${visitante.fecha} - ${visitante.hora}"

        // Configurar estado
        when (visitante.estado) {
            EstadoVisitante.PENDIENTE -> {
                holder.tvEstado.text = "Pendiente"
                holder.tvEstado.setTextColor(holder.itemView.context.getColor(android.R.color.holo_orange_dark))
                holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_pendiente)
                holder.btnEditar.visibility = View.VISIBLE
                holder.btnEliminar.visibility = View.VISIBLE
            }
            EstadoVisitante.ACCEDIO -> {
                holder.tvEstado.text = "Accedió"
                holder.tvEstado.setTextColor(holder.itemView.context.getColor(android.R.color.holo_green_dark))
                holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_permitido)
                holder.btnEditar.visibility = View.GONE
                holder.btnEliminar.visibility = View.GONE
            }
            EstadoVisitante.EXPIRADO -> {
                holder.tvEstado.text = "Expirado"
                holder.tvEstado.setTextColor(holder.itemView.context.getColor(android.R.color.holo_red_dark))
                holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_denegado)
                holder.btnEditar.visibility = View.GONE
                holder.btnEliminar.visibility = View.VISIBLE
            }
        }

        holder.btnEditar.setOnClickListener { onEditClick(visitante) }
        holder.btnEliminar.setOnClickListener { onDeleteClick(visitante) }
    }

    override fun getItemCount() = visitantes.size

    fun actualizarLista() {
        notifyDataSetChanged()
    }
}