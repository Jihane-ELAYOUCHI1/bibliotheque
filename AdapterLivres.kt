package com.example.TP6

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tp6.R

class AdapterLivres(
    private val livres: MutableList<Livre>
) : RecyclerView.Adapter<AdapterLivres.LivreViewHolder>() {

    class LivreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageViewLivre: ImageView = itemView.findViewById(R.id.imageViewLivre)
        val textViewTitre: TextView = itemView.findViewById(R.id.textViewTitre)
        val textViewPrix: TextView = itemView.findViewById(R.id.textViewPrix)
        val checkBoxDisponible: CheckBox = itemView.findViewById(R.id.checkBoxDisponible)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.livre_item, parent, false)
        return LivreViewHolder(view)
    }
    override fun onBindViewHolder(holder: LivreViewHolder, position: Int) {
        val livre = livres[position]
        holder.textViewTitre.text = livre.titre
        holder.textViewPrix.text = "${livre.prix} DH"
        holder.checkBoxDisponible.isChecked = livre.disponible
        Glide.with(holder.itemView.context)
            .load(livre.imageUrl)
            .placeholder(R.drawable.ic_book_placeholder)
            .error(R.drawable.ic_book_placeholder)
            .into(holder.imageViewLivre)

        holder.itemView.setOnClickListener {
            afficherDialogueInfos(holder.itemView, livre)
        }
    }
    override fun getItemCount(): Int = livres.size
    private fun afficherDialogueInfos(view: View, livre: Livre) {
        val context = view.context
        val message = buildString {
            append("Titre : ${livre.titre}\n\n")
            append("Prix : ${livre.prix} DH\n\n")
            append("Disponibilité : ")
        }
        val dialogView = LayoutInflater.from(context).inflate(
            android.R.layout.simple_list_item_1, null
        )
        val textView = dialogView.findViewById<TextView>(android.R.id.text1)
        textView.text = message
        val disponibiliteText = if (livre.disponible) {
            "Disponible"
        } else {
            "Non disponible"
        }
        val couleur = if (livre.disponible) Color.GREEN else Color.RED
        val messageComplet = "$message$disponibiliteText"

        AlertDialog.Builder(context)
            .setTitle("Informations du livre")
            .setMessage(messageComplet)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
            .apply {
                show()
                findViewById<TextView>(android.R.id.message)?.apply {
                    val texte = text.toString()
                    val index = texte.indexOf(disponibiliteText)
                    if (index != -1) {
                        val spannable = android.text.SpannableString(texte)
                        spannable.setSpan(
                            android.text.style.ForegroundColorSpan(couleur),
                            index,
                            index + disponibiliteText.length,
                            android.text.Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                        )
                        text = spannable
                    }
                }
            }
    }

    fun ajouterLivre(livre: Livre) {
        livres.add(livre)
        notifyItemInserted(livres.size - 1)
    }
}