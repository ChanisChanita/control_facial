package com.anchelia.controlfacial

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AccesosAdapter(private val accesos: List<Acceso>) :
    RecyclerView.Adapter<AccesosAdapter.AccesoViewHolder>() {

    class AccesoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgFoto: ImageView = view.findViewById(R.id.img_foto_acceso)
        val tvFecha: TextView = view.findViewById(R.id.tv_fecha_acceso)
        val tvHora: TextView = view.findViewById(R.id.tv_hora_acceso)
        val tvEstado: TextView = view.findViewById(R.id.tv_estado_acceso)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccesoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_acceso, parent, false)
        return AccesoViewHolder(view)
    }

    override fun onBindViewHolder(holder: AccesoViewHolder, position: Int) {
        val acceso = accesos[position]

        holder.imgFoto.setImageResource(acceso.fotoResId)
        holder.tvFecha.text = acceso.fecha
        holder.tvHora.text = acceso.hora

        if (acceso.permitido) {
            holder.tvEstado.text = "Permitido"
            holder.tvEstado.setTextColor(holder.itemView.context.getColor(android.R.color.holo_green_dark))
            holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_permitido)
        } else {
            holder.tvEstado.text = "Denegado"
            holder.tvEstado.setTextColor(holder.itemView.context.getColor(android.R.color.holo_red_dark))
            holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_denegado)
        }
    }

    override fun getItemCount() = accesos.size
}