package gaddounamohamed.grp1.gestioncontact;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyRecyclerContactAdapter extends RecyclerView.Adapter<MyRecyclerContactAdapter.MyViewHolder> {

    Context conn;
    ArrayList<Conntact> data ;

    public MyRecyclerContactAdapter(Context conn, ArrayList<Conntact> data) {
        this.conn = conn;
        this.data = data;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View convertView = LayoutInflater.from(conn).inflate(R.layout.view_conntact, parent, false);
        return new MyViewHolder(convertView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Conntact contact = data.get(position);
        holder.tvNom.setText(contact.getNom());
        holder.tvPseudo.setText(contact.getPseudo());
        holder.tvNumero.setText(contact.getNumero());
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView tvNom, tvPseudo, tvNumero;
        ImageView imgContact, imgDelete, imgEdit;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNom = itemView.findViewById(R.id.tv_nom);
            tvPseudo = itemView.findViewById(R.id.tv_pesudo);
            tvNumero = itemView.findViewById(R.id.tv_numero);
            imgContact = itemView.findViewById(R.id.img_contact);
            imgDelete = itemView.findViewById(R.id.btn_delete);
            imgEdit = itemView.findViewById(R.id.btn_edit);
            imgContact.setImageResource(R.drawable.baseline_account_box_24);
            imgContact.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int indice = getAbsoluteAdapterPosition();
                    Conntact c = data.get(indice);
                    Intent i = new Intent();
                    i.setAction(Intent.ACTION_DIAL);
                    i.setData(Uri.parse("tel:" + c.getNumero()));
                    conn.startActivity(i);
                }
            });
            imgDelete.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View view) {
                    AlertDialog.Builder alert = new AlertDialog.Builder(conn);
                    alert.setTitle("suppression");
                    alert.setMessage("confirmer la suppression");
                    alert.setPositiveButton("OK", new DialogInterface.OnClickListener() {

                        //@SuppressLint("NotifyDataSetChanged")
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            int indice = getAbsoluteAdapterPosition();
                            data.remove(indice);
                            notifyDataSetChanged();
                        }
                    });
                    alert.setNegativeButton("Non",null);
                    alert.setNeutralButton("Annuler", null);
                    alert.show();

                }
            });
            imgEdit.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View view) {
                    AlertDialog.Builder alert = new AlertDialog.Builder(conn);
                    alert.setTitle("Edition");
                    alert.setMessage("Modifier les infos");
                    LayoutInflater inf = LayoutInflater.from(conn);
                    View vd = inf.inflate(R.layout.view_conntact, null);
                    alert.setView(vd);
                    alert.show();
                }
            });
        }
    }
}
