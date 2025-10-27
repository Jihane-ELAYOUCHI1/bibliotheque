package com.example.TP6
import android.graphics.Color
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tp6.R
class MainActivity : AppCompatActivity() {
    private lateinit var editTextTitre: EditText
    private lateinit var editTextPrix: EditText
    private lateinit var editTextImageUrl: EditText
    private lateinit var checkBoxDisponible: CheckBox
    private lateinit var buttonAjouter: Button
    private lateinit var recyclerViewLivres: RecyclerView
    private lateinit var radioButtonModeSombre: RadioButton
    private lateinit var rootLayout: LinearLayout
    private lateinit var adapterLivres: AdapterLivres
    private val listeLivres = mutableListOf<Livre>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initialiserVues()
        initialiserRecyclerView()
        ajouterLivresExemples()
        configurerBoutonAjouter()
        configurerModeSombre()
    }

    private fun initialiserVues() {
        rootLayout = findViewById(R.id.rootLayout)
        editTextTitre = findViewById(R.id.editTextTitre)
        editTextPrix = findViewById(R.id.editTextPrix)
        editTextImageUrl = findViewById(R.id.editTextImageUrl)
        checkBoxDisponible = findViewById(R.id.checkBoxDisponibleAjout)
        buttonAjouter = findViewById(R.id.buttonAjouter)
        recyclerViewLivres = findViewById(R.id.recyclerViewLivres)
        radioButtonModeSombre = findViewById(R.id.radioButtonModeSombre)
    }

    private fun initialiserRecyclerView() {
        adapterLivres = AdapterLivres(listeLivres)
        recyclerViewLivres.layoutManager = LinearLayoutManager(this)
        recyclerViewLivres.adapter = adapterLivres
    }

    private fun ajouterLivresExemples() {
        // Ajouter quelques livres d'exemple
        listeLivres.add(
            Livre(
                "L'Étranger",
                150.0,
                "https://m.media-amazon.com/images/I/71cVNPWhu-L._AC_UF1000,1000_QL80_.jpg",
                true
            )
        )
        listeLivres.add(
            Livre(
                "1984",
                180.0,
                "https://m.media-amazon.com/images/I/71rpa1-kyvL._AC_UF1000,1000_QL80_.jpg",
                true
            )
        )
        listeLivres.add(
            Livre(
                "Le Petit Prince",
                120.0,
                "https://m.media-amazon.com/images/I/71OZY035FKL._AC_UF1000,1000_QL80_.jpg",
                false
            )
        )
        adapterLivres.notifyDataSetChanged()
    }

    private fun configurerBoutonAjouter() {
        buttonAjouter.setOnClickListener {
            ajouterLivre()
        }
    }

    private fun ajouterLivre() {
        // Récupérer les valeurs des champs
        val titre = editTextTitre.text.toString().trim()
        val prixTexte = editTextPrix.text.toString().trim()
        val imageUrl = editTextImageUrl.text.toString().trim()
        val disponible = checkBoxDisponible.isChecked

        if (titre.isEmpty()) {
            editTextTitre.error = "Le titre ne peut pas être vide"
            editTextTitre.requestFocus()
            return
        }

        if (prixTexte.isEmpty()) {
            editTextPrix.error = "Le prix ne peut pas être vide"
            editTextPrix.requestFocus()
            return
        }

        if (imageUrl.isEmpty()) {
            editTextImageUrl.error = "L'URL de l'image ne peut pas être vide"
            editTextImageUrl.requestFocus()
            return
        }

        if (!Patterns.WEB_URL.matcher(imageUrl).matches()) {
            editTextImageUrl.error = "URL invalide"
            editTextImageUrl.requestFocus()
            Toast.makeText(this, "Veuillez entrer une URL valide", Toast.LENGTH_SHORT).show()
            return
        }
        val prix = prixTexte.toDoubleOrNull()
        if (prix == null || prix <= 0) {
            editTextPrix.error = "Le prix doit être supérieur à 0"
            editTextPrix.requestFocus()
            Toast.makeText(this, "Le prix doit être supérieur à 0", Toast.LENGTH_SHORT).show()
            return
        }

        // Créer et ajouter le livre
        val nouveauLivre = Livre(titre, prix, imageUrl, disponible)
        adapterLivres.ajouterLivre(nouveauLivre)

        // Vider les champs après l'ajout
        editTextTitre.text.clear()
        editTextPrix.text.clear()
        editTextImageUrl.text.clear()
        checkBoxDisponible.isChecked = true

        // Faire défiler vers le nouveau livre
        recyclerViewLivres.smoothScrollToPosition(listeLivres.size - 1)

        Toast.makeText(this, "Livre ajouté avec succès", Toast.LENGTH_SHORT).show()
    }

    private fun configurerModeSombre() {
        radioButtonModeSombre.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Activer le mode sombre
                rootLayout.setBackgroundColor(Color.parseColor("#1E1E1E"))
            } else {
                // Désactiver le mode sombre
                rootLayout.setBackgroundColor(Color.WHITE)
            }
        }
    }
}