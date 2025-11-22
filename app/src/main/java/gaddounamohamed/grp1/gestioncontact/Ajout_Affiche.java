package gaddounamohamed.grp1.gestioncontact;

import android.content.Intent;
import android.os.Bundle;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Ajout_Affiche extends AppCompatActivity {
    private EditText edtNom, edtTel,edtpes;
    private Button btnAjouter,bt_ann_con,btn_ajou_ret;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ajout_affiche);



        // Récupération des vues
        edtNom = findViewById(R.id.ed_nom_con);
        edtpes = findViewById(R.id.ed_pes_con);
        edtTel = findViewById(R.id.ed_num_con);
        btnAjouter = findViewById(R.id.bt_ajoute_con);
        bt_ann_con = findViewById(R.id.bt_ann_con);
        btn_ajou_ret=findViewById(R.id.btn_ajou_ret);
        // Action sur le bouton
        btnAjouter.setOnClickListener(v -> {
            String nom = edtNom.getText().toString().trim();
            String pseudo = edtpes.getText().toString().trim();
            String numero = edtTel.getText().toString().trim();

            if (nom.isEmpty() || numero.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            // Ajouter dans la BD
            DatabaseHelper db = new DatabaseHelper(this);
            db.addContact(new Conntact(0, nom, pseudo, numero));

            Toast.makeText(this, "Contact ajouté", Toast.LENGTH_SHORT).show();

            // Fin de l'activité et retour à Affiche
            finish();
        });


        btn_ajou_ret.setOnClickListener(v -> {

            Intent i=new Intent(Ajout_Affiche.this,Accuiel.class);
            Ajout_Affiche.this.startActivity(i);
            Ajout_Affiche.this.finish();
        });
        bt_ann_con.setOnClickListener(v -> {

            edtNom.setText("");
            edtTel.setText("");
            edtpes.setText("");
        });

    }

    }