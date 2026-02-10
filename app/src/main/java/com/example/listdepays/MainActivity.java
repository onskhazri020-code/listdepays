package com.example.listdepays;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listViewPays;
    private PaysAdapter adapter;
    private List<Pays> listePays;
    private PaysDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des composants
        listViewPays = findViewById(R.id.listePays);
        dbHelper = new PaysDbHelper(this);

        // Charger les données depuis la base de données
        chargerDonnees();

        // Configuration de l'adaptateur
        adapter = new PaysAdapter(this, listePays);
        listViewPays.setAdapter(adapter);

        // Gestion du clic simple sur un élément
        listViewPays.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Pays paysSelectionne = listePays.get(position);

                // Afficher un message Toast
                Toast.makeText(MainActivity.this,
                        "Vous avez cliqué sur " + paysSelectionne.getNom(),
                        Toast.LENGTH_SHORT).show();

                // Ouvrir l'activité de détail
                ouvrirDetailPays(paysSelectionne);
            }
        });

        // Gestion du clic long sur un élément
        listViewPays.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Pays paysSelectionne = listePays.get(position);

                // Afficher les options pour ce pays
                afficherOptionsPays(paysSelectionne, position);
                return true; // Consommer l'événement
            }
        });
    }

    private void chargerDonnees() {
        listePays = dbHelper.getAllPays();
        if (listePays.isEmpty()) {
            Toast.makeText(this, "Aucun pays trouvé dans la base de données", Toast.LENGTH_SHORT).show();
            listePays = new ArrayList<>();
        } else {
            Toast.makeText(this, dbHelper.getPaysCount() + " pays chargés", Toast.LENGTH_SHORT).show();
        }
    }

    private void ouvrirDetailPays(Pays pays) {
        Intent intent = new Intent(this, DetailPaysActivity.class);
        intent.putExtra("id", pays.get_id());
        intent.putExtra("nom", pays.getNom());
        intent.putExtra("population", pays.getPopulation());
        intent.putExtra("image", pays.getImage());

        startActivity(intent);
    }

    private void afficherOptionsPays(Pays pays, int position) {
        String[] options = {"Voir les détails", "Augmenter population", "Diminuer population", "Supprimer", "Annuler"};

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Options pour " + pays.getNom());
        builder.setItems(options, (dialog, which) -> {
            switch (which) {
                case 0: // Voir les détails
                    ouvrirDetailPays(pays);
                    break;
                case 1: // Augmenter population
                    modifierPopulation(pays, position, 1);
                    break;
                case 2: // Diminuer population
                    modifierPopulation(pays, position, -1);
                    break;
                case 3: // Supprimer
                    supprimerPays(pays, position);
                    break;
                case 4: // Annuler
                    dialog.dismiss();
                    break;
            }
        });
        builder.show();
    }

    private void modifierPopulation(Pays pays, int position, int changement) {
        int nouvellePopulation = pays.getPopulation() + changement;

        if (nouvellePopulation < 1) {
            Toast.makeText(this, "La population ne peut pas être inférieure à 1 million", Toast.LENGTH_SHORT).show();
            return;
        }

        pays.setPopulation(nouvellePopulation);
        dbHelper.updatePays(pays);

        // Rafraîchir la liste
        adapter.notifyDataSetChanged();

        Toast.makeText(this,
                "Population de " + pays.getNom() + " mise à jour: " + nouvellePopulation + " millions",
                Toast.LENGTH_SHORT).show();
    }

    private void supprimerPays(Pays pays, int position) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Confirmation de suppression")
                .setMessage("Êtes-vous sûr de vouloir supprimer " + pays.getNom() + " ?")
                .setPositiveButton("Supprimer", (dialog, which) -> {
                    // Supprimer de la base de données
                    dbHelper.deletePays(pays.get_id());

                    // Supprimer de la liste
                    listePays.remove(position);
                    adapter.notifyDataSetChanged();

                    Toast.makeText(MainActivity.this,
                            pays.getNom() + " a été supprimé",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Rafraîchir les données si nécessaire
        chargerDonnees();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}