package gaddounamohamed.grp1.gestioncontact;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "contacts.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_CONTACTS = "contacts";
    private static final String COL_ID = "id";
    private static final String COL_NOM = "nom";
    private static final String COL_PSEUDO = "pseudo";
    private static final String COL_NUMERO = "numero";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Créer la table
        String createTable = "CREATE TABLE " + TABLE_CONTACTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOM + " TEXT, " +
                COL_PSEUDO + " TEXT, " +
                COL_NUMERO + " TEXT)";
        db.execSQL(createTable);

          }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTS);
        onCreate(db);
    }

    // ➕ Ajouter un contact
    public void addContact(Conntact contact) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOM, contact.getNom());
        values.put(COL_PSEUDO, contact.getPseudo());
        values.put(COL_NUMERO, contact.getNumero());
        db.insert(TABLE_CONTACTS, null, values);
        db.close();
    }

    // 📋 Récupérer tous les contacts
    public List<Conntact> getAllContacts() {
        List<Conntact> contactList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_CONTACTS, null);

        if (cursor.moveToFirst()) {
            do {
                contactList.add(new Conntact(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NOM)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_PSEUDO)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NUMERO))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return contactList;
    }

    //  Supprimer un contact par ID
    public void deleteContact(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CONTACTS, COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // ✏️ Mettre à jour un contact
    public void updateContact(Conntact contact) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOM, contact.getNom());
        values.put(COL_PSEUDO, contact.getPseudo());
        values.put(COL_NUMERO, contact.getNumero());
        db.update(TABLE_CONTACTS, values, COL_ID + " = ?", new String[]{String.valueOf(contact.getId())});
        db.close();
    }

    // 🔹 Méthode pour tester la BD
    public boolean isDatabaseWorking() {
        List<Conntact> contacts = getAllContacts();
        return contacts != null && !contacts.isEmpty();
    }
}
