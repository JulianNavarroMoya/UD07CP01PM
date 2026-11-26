package com.example.ud07cp01pm.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ud07cp01pm.databinding.ItemPeliculaBinding
import com.example.ud07cp01pm.model.Pelicula

class PeliculaAdapter(
    private val onClick: (Pelicula) -> Unit,
    private val onLongClick: (View, Pelicula) -> Unit
) : RecyclerView.Adapter<PeliculaAdapter.ViewHolder>() {

    // Copia de trabajo: los cambios no tocan PeliculaProvider.listaCarga
    private val peliculas = mutableListOf<Pelicula>()

    inner class ViewHolder(private val binding: ItemPeliculaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(pelicula: Pelicula) {
            binding.ivPoster.setImageResource(pelicula.imagen)
            binding.tvTitulo.text = pelicula.titulo
            itemView.setOnClickListener { onClick(pelicula) }
            itemView.setOnLongClickListener { view ->
                onLongClick(view, pelicula)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPeliculaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(peliculas[position])
    }

    override fun getItemCount(): Int = peliculas.size

    fun recargar(nuevas: List<Pelicula>) {
        peliculas.clear()
        peliculas.addAll(nuevas)
        notifyDataSetChanged()
    }

    fun eliminar(pelicula: Pelicula) {
        val pos = peliculas.indexOfFirst { it.id == pelicula.id }
        if (pos != -1) {
            peliculas.removeAt(pos)
            notifyItemRemoved(pos)
        }
    }

    fun limpiar() {
        val total = peliculas.size
        peliculas.clear()
        notifyItemRangeRemoved(0, total)
    }

    fun actualizarTitulo(id: Int, nuevoTitulo: String) {
        val pos = peliculas.indexOfFirst { it.id == id }
        if (pos != -1) {
            peliculas[pos] = peliculas[pos].copy(titulo = nuevoTitulo)
            notifyItemChanged(pos)
        }
    }
}