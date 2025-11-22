package gaddounamohamed.grp1.gestioncontact;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;

import java.util.List;

public class ContactAdapter extends BaseAdapter {

    private Context context;
    private List<Conntact> contacts;
    private DatabaseHelper db;

    public ContactAdapter(Context context, List<Conntact> contacts) {
        this.context = context;
        this.contacts = contacts;
        this.db = new DatabaseHelper(context);
    }

    @Override
    public int getCount() {
        return contacts.size();
    }

    @Override
    public Object getItem(int position) {
        return contacts.get(position);
    }

    @Override
    public long getItemId(int position) {
        return contacts.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.view_conntact, parent, false);
        }

        Conntact contact = contacts.get(position);

        TextView tvNom = convertView.findViewById(R.id.tv_nom);
        TextView tvPseudo = convertView.findViewById(R.id.tv_pesudo);
        TextView tvNumero = convertView.findViewById(R.id.tv_numero);
        ImageView btnCall = convertView.findViewById(R.id.btn_call);
        ImageView btnEdit = convertView.findViewById(R.id.btn_edit);
        ImageView btnDelete = convertView.findViewById(R.id.btn_delete);

        tvNom.setText(contact.getNom());
        tvPseudo.setText(contact.getPseudo());
        tvNumero.setText("Téléphone : " + contact.getNumero());

        // 🔹 Appeler
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:" + contact.getNumero()));

            if (ActivityCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                // Demander la permission si elle n'est pas accordée
                ActivityCompat.requestPermissions((Activity) context,
                        new String[]{Manifest.permission.CALL_PHONE}, 1);
                return;
            }
            context.startActivity(intent);
        });

        // 🔹 Modifier
        btnEdit.setOnClickListener(v -> {
            if (context instanceof Affiche) {
                ((Affiche) context).showEditDialog(contact);
            }
        });


        // 🔹 Supprimer
        btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Supprimer le contact")
                    .setMessage("Voulez-vous vraiment supprimer " + contact.getNom() + " ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        db.deleteContact(contact.getId());
                        contacts.remove(position);
                        notifyDataSetChanged();
                        Toast.makeText(context, "Contact supprimé", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });

        return convertView;
    }
}
