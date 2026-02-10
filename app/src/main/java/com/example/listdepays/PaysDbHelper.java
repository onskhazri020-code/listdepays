package com.example.listdepays;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class PaysDbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "paysdb";
    private static final int DATABASE_VERSION = 1;

    // Nom de la table et colonnes
    private static final String TABLE_PAYS = "Pays";
    private static final String KEY_ID = "_id";
    private static final String KEY_NOM = "nom";
    private static final String KEY_POPULATION = "population";
    private static final String KEY_IMAGE = "image";

    public PaysDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_PAYS_TABLE = "CREATE TABLE " + TABLE_PAYS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NOM + " TEXT NOT NULL,"
                + KEY_POPULATION + " INTEGER,"
                + KEY_IMAGE + " INTEGER" + ")";
        db.execSQL(CREATE_PAYS_TABLE);

        // Ajouter des données initiales
        ajouterPaysInitiaux(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PAYS);
        onCreate(db);
    }

    // Méthode pour ajouter des pays initiaux
    private void ajouterPaysInitiaux(SQLiteDatabase db) {
        ajouterPays(db, new Pays("Tunisie", 12, R.drawable.tunisie));
        ajouterPays(db, new Pays("Algérie", 41, R.drawable.algerie));

        ajouterPays(db, new Pays("Egypte", 102, R.drawable.egypte));

    }

    // CRUD Operations

    // Ajouter un pays
    public void ajouterPays(SQLiteDatabase db, Pays pays) {
        ContentValues values = new ContentValues();
        values.put(KEY_NOM, pays.getNom());
        values.put(KEY_POPULATION, pays.getPopulation());
        values.put(KEY_IMAGE, pays.getImage());

        db.insert(TABLE_PAYS, null, values);
    }

    // Récupérer tous les pays
    public List<Pays> getAllPays() {
        List<Pays> paysList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectQuery = "SELECT * FROM " + TABLE_PAYS + " ORDER BY " + KEY_NOM + " ASC";
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Pays pays = new Pays();
                pays.set_id(cursor.getInt(0));
                pays.setNom(cursor.getString(1));
                pays.setPopulation(cursor.getInt(2));
                pays.setImage(cursor.getInt(3));

                paysList.add(pays);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return paysList;
    }

    // Récupérer un pays par ID
    public Pays getPaysById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PAYS, new String[] { KEY_ID, KEY_NOM, KEY_POPULATION, KEY_IMAGE },
                KEY_ID + "=?", new String[] { String.valueOf(id) }, null, null, null, null);

        if (cursor != null)
            cursor.moveToFirst();

        Pays pays = new Pays(
                cursor.getInt(0),
                cursor.getString(1),
                cursor.getInt(2),
                cursor.getInt(3));

        cursor.close();
        db.close();
        return pays;
    }

    // Mettre à jour un pays
    public void updatePays(Pays pays) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NOM, pays.getNom());
        values.put(KEY_POPULATION, pays.getPopulation());
        values.put(KEY_IMAGE, pays.getImage());

        db.update(TABLE_PAYS, values, KEY_ID + " = ?",
                new String[]{String.valueOf(pays.get_id())});
        db.close();
    }

    // Supprimer un pays
    public void deletePays(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PAYS, KEY_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }

    // Compter le nombre de pays
    public int getPaysCount() {
        String countQuery = "SELECT * FROM " + TABLE_PAYS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count;
    }
}