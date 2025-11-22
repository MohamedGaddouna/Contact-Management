package gaddounamohamed.grp1.gestioncontact;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Accuiel extends AppCompatActivity {
    public static ArrayList<Conntact> listconntact = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accuiel);

        Button btnAjouter = findViewById(R.id.btn_ajouter);
        Button btnAffiche = findViewById(R.id.btn_afficher);
        Button btnQuitter = findViewById(R.id.btn_quitter);
        Button btnDeconnction = findViewById(R.id.btn_deconnecter);

        SharedPreferences prefs = getSharedPreferences("loginPrefs", MODE_PRIVATE);

        // Ajouter un contact
        btnAjouter.setOnClickListener(v -> startActivity(new Intent(Accuiel.this, Ajout_Affiche.class)));

        // Afficher la liste
        btnAffiche.setOnClickListener(v -> startActivity(new Intent(Accuiel.this, Affiche.class)));

        // Déconnexion
        btnDeconnction.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("stayConnected", false);
            editor.apply();

            Intent i = new Intent(Accuiel.this, MainActivity.class);
             startActivity(i);
            finish();
        });

        // Quitter
        btnQuitter.setOnClickListener(v -> {
            boolean stayConnected = prefs.getBoolean("stayConnected", false);

            if (!stayConnected) {
                // Si l'utilisateur n'a pas choisi rester connecté, fermer toute l'appli
                finishAffinity();
                System.exit(0);
            } else {
                // Sinon, juste fermer Accuiel
                finish();
            }
        });
    }
}
