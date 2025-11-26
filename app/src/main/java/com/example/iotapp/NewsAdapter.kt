package com.example.iotapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NewsAdapter(
    private var lista: List<News>,
    private val clickListener: (News) -> Unit
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    class NewsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.txtTitulo)
        val resumen: TextView = itemView.findViewById(R.id.txtResumen)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_noticia, parent, false)
        return NewsViewHolder(vista)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val noticia = lista[position]
        holder.titulo.text = noticia.titulo
        holder.resumen.text = noticia.resumen

        holder.itemView.setOnClickListener {
            clickListener(noticia)
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<News>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}
