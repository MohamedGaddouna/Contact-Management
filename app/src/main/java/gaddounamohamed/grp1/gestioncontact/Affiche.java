package gaddounamohamed.grp1.gestioncontact;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class Affiche extends AppCompatActivity {

    private ListView listView;
    private Button btnRetour;
    private SearchView searchView;
    private DatabaseHelper db;
    private ContactAdapter adapter;
    private List<Conntact> contactsList; // liste complète
    private List<Conntact> filteredList; // liste filtrée pour recherche
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affiche);

        listView = findViewById(R.id.listViewContacts);
        btnRetour = findViewById(R.id.btn_aff_ret);
        searchView = findViewById(R.id.searchView);

        db = new DatabaseHelper(this);
      //  SQLiteDatabase database = db.getWritableDatabase();
       // db.onUpgrade(database, 1, 1); // Cela supprime et recrée la table


        // 🔹 Charger la liste initiale
        loadContacts();

        // 🔹 Retour à l’accueil
        btnRetour.setOnClickListener(v -> {
            Intent i = new Intent(Affiche.this, Accuiel.class);
            startActivity(i);
            finish();
        });

        // 🔍 Recherche dynamique
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterContacts(newText);
                return true;
            }
        });
    }


    @Override
    protected void onResume() {
        super.onResume();
        loadContacts(); // recharger après modification
    }

    private void loadContacts() {
        contactsList = db.getAllContacts();

        if (contactsList.isEmpty()) {
            Toast.makeText(this, "Aucun contact trouvé dans la base", Toast.LENGTH_SHORT).show();
        }

        filteredList = new ArrayList<>(contactsList);
        adapter = new ContactAdapter(this, filteredList);
        listView.setAdapter(adapter);
    }


    // 🔎 Fonction de filtrage
    private void filterContacts(String text) {
        filteredList.clear();

        if (text.isEmpty()) {
            filteredList.addAll(contactsList);
        } else {
            String query = text.toLowerCase();
            for (Conntact c : contactsList) {
                if (c.getNom().toLowerCase().contains(query) ||
                        c.getPseudo().toLowerCase().contains(query) ||
                        c.getNumero().contains(query)) {
                    filteredList.add(c);
                }
            }
        }

        adapter.notifyDataSetChanged();
    }
    public void showEditDialog(Conntact contact) {
        // Créer un layout personnalisé pour l'édition
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_edit_contact, null);
        EditText edtNom = dialogView.findViewById(R.id.edtNom);
        EditText edtPseudo = dialogView.findViewById(R.id.edtPseudo);
        EditText edtNumero = dialogView.findViewById(R.id.edtNumero);

        edtNom.setText(contact.getNom());
        edtPseudo.setText(contact.getPseudo());
        edtNumero.setText(contact.getNumero());

        new AlertDialog.Builder(this)
                .setTitle("Modifier le contact")
                .setView(dialogView)
                .setPositiveButton("Modifier", (dialog, which) -> {
                    String nom = edtNom.getText().toString().trim();
                    String pseudo = edtPseudo.getText().toString().trim();
                    String numero = edtNumero.getText().toString().trim();

                    contact.setNom(nom);
                    contact.setPseudo(pseudo);
                    contact.setNumero(numero);

                    db.updateContact(contact);
                    loadContacts(); // rafraîchir la liste
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

}
