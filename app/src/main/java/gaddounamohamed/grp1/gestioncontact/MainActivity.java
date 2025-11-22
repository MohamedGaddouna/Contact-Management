package gaddounamohamed.grp1.gestioncontact;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText ed_nom, ed_pass;
    Button btn_valider, btn_quitter;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ed_nom = findViewById(R.id.ed_nom);
        ed_pass = findViewById(R.id.ed_pass);
        btn_valider = findViewById(R.id.btn_ajouter);
        btn_quitter = findViewById(R.id.btn_afficher);
        CheckBox chkRemember = findViewById(R.id.chk_remember);
        // 🔹 Vérifier si l’utilisateur est déjà connecté
        prefs = getSharedPreferences("loginPrefs", MODE_PRIVATE);
        boolean stayConnected = prefs.getBoolean("stayConnected", false);
        if (stayConnected) {
            startActivity(new Intent(MainActivity.this, Accuiel.class));
            finish(); // fermer MainActivity
        }

        btn_valider.setOnClickListener(view -> {
            String nom = ed_nom.getText().toString();
            String pass = ed_pass.getText().toString();

            if (nom.equalsIgnoreCase("user") && pass.equalsIgnoreCase("123")) {

                //  Sauvegarder la connexion si l'utilisateur veut rester connecté
                SharedPreferences.Editor editor = prefs.edit();
                editor.putBoolean("stayConnected", chkRemember.isChecked());
                editor.apply();

                Intent intent = new Intent(MainActivity.this, Accuiel.class);
                intent.putExtra("user", nom);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(MainActivity.this,
                        "Vérifiez vos informations",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btn_quitter.setOnClickListener(v -> {
            finishAffinity();
            System.exit(0);
        });
    }


@Override
    protected void onStart() { super.onStart(); }

    @Override
    protected void onStop() { super.onStop(); }

    @Override
    protected void onDestroy() { super.onDestroy(); }
}
