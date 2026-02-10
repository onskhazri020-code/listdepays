package com.example.listdepays;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailPaysActivity extends AppCompatActivity {

    private ImageView imageViewDrapeau;
    private TextView textViewNom;
    private TextView textViewPopulation;
    private TextView textViewDetails;
    private Button buttonRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_pays);

        // Initialisation des vues
        initViews();

        // Récupération des données envoyées
        recupererDonnees();

        // Configuration des listeners
        configurerListeners();

        // Configuration de la toolbar
        configurerToolbar();
    }

    private void initViews() {
        imageViewDrapeau = findViewById(R.id.imageView_drapeau_detail);
        textViewNom = findViewById(R.id.textView_nom_detail);
        textViewPopulation = findViewById(R.id.textView_population_detail);
        textViewDetails = findViewById(R.id.textView_details);
        buttonRetour = findViewById(R.id.button_retour);
    }

    private void recupererDonnees() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nom = extras.getString("nom", "");
            int population = extras.getInt("population", 0);
            int image = extras.getInt("image", R.drawable.tunisie);
            long id = extras.getLong("id", -1);

            // Affichage des données
            afficherDetailsPays(nom, population, image, id);
        } else {
            // Données par défaut si aucun extra n'est trouvé
            afficherDetailsPays("Tunisie", 12, R.drawable.tunisie, 1);
        }
    }

    private void afficherDetailsPays(String nom, int population, int image, long id) {
        textViewNom.setText(nom);
        textViewPopulation.setText("Population : " + population + " millions d'habitants");
        imageViewDrapeau.setImageResource(image);

        // Affichage d'informations supplémentaires basées sur le pays
        String details = genererDetailsPays(nom, population);
        textViewDetails.setText(details);
    }

    private String genererDetailsPays(String nom, int population) {
        StringBuilder details = new StringBuilder();
        details.append("Informations sur ").append(nom).append(":\n\n");

        switch (nom.toLowerCase()) {
            case "tunisie":
                details.append("• Capitale : Tunis\n");
                details.append("• Langue : Arabe\n");
                details.append("• Monnaie : Dinar tunisien\n");
                details.append("• Superficie : 163 610 km²\n");
                details.append("• Continent : Afrique\n");
                break;
            case "algérie":
                details.append("• Capitale : Alger\n");
                details.append("• Langue : Arabe\n");
                details.append("• Monnaie : Dinar algérien\n");
                details.append("• Superficie : 2 381 741 km²\n");
                details.append("• Continent : Afrique\n");
                break;
            case "maroc":
                details.append("• Capitale : Rabat\n");
                details.append("• Langue : Arabe, Berbère\n");
                details.append("• Monnaie : Dirham marocain\n");
                details.append("• Superficie : 710 850 km²\n");
                details.append("• Continent : Afrique\n");
                break;
            case "lybie":
                details.append("• Capitale : Tripoli\n");
                details.append("• Langue : Arabe\n");
                details.append("• Monnaie : Dinar libyen\n");
                details.append("• Superficie : 1 759 540 km²\n");
                details.append("• Continent : Afrique\n");
                break;
            case "egypte":
                details.append("• Capitale : Le Caire\n");
                details.append("• Langue : Arabe\n");
                details.append("• Monnaie : Livre égyptienne\n");
                details.append("• Superficie : 1 010 408 km²\n");
                details.append("• Continent : Afrique\n");
                break;
            case "france":
                details.append("• Capitale : Paris\n");
                details.append("• Langue : Français\n");
                details.append("• Monnaie : Euro\n");
                details.append("• Superficie : 643 801 km²\n");
                details.append("• Continent : Europe\n");
                break;
            case "espagne":
                details.append("• Capitale : Madrid\n");
                details.append("• Langue : Espagnol\n");
                details.append("• Monnaie : Euro\n");
                details.append("• Superficie : 505 990 km²\n");
                details.append("• Continent : Europe\n");
                break;
            case "italie":
                details.append("• Capitale : Rome\n");
                details.append("• Langue : Italien\n");
                details.append("• Monnaie : Euro\n");
                details.append("• Superficie : 301 340 km²\n");
                details.append("• Continent : Europe\n");
                break;
            default:
                details.append("• Informations détaillées non disponibles\n");
                break;
        }

        details.append("\nDéveloppement :\n");
        if (population > 80) {
            details.append("• Pays très peuplé\n");
            details.append("• Économie développée\n");
        } else if (population > 30) {
            details.append("• Population moyenne\n");
            details.append("• Économie en développement\n");
        } else {
            details.append("• Population relativement faible\n");
            details.append("• Potentiel de croissance\n");
        }

        return details.toString();
    }

    private void configurerListeners() {
        buttonRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void configurerToolbar() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Détails du Pays");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}