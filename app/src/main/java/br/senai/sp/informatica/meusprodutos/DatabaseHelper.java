package br.senai.sp.informatica.meusprodutos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "produtos.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_PRODUTOS = "produtos";
    private static final String COLUMN_ID ="id";
    private static final String COLUMN_NOME ="nome";
    private static final String COLUMN_PRECO ="preco";
    private static final String COLUMN_DESCRICAO ="descricao";
    private static final String COLUMN_QUANTIDADE ="quantidade";
    private static final String COLUMN_IMAGEM ="imagem";

    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        String createTable = "CREATE TABLE" + TABLE_PRODUTOS + "(" +
                COLUMN_ID + "INTEGER PRIMARY KEY AUTOINCREMET ,"+
                COLUMN_NOME + "TEXT"+
                COLUMN_PRECO + "REAL"+
                COLUMN_DESCRICAO + "TEXT"+
                COLUMN_QUANTIDADE + "INTEGER"+
                COLUMN_IMAGEM + "TEXT)";
        db.execSQL(createTable);
    }

    public boolean adicionarProduto(String nome, double preco, String descricao, int quantidade){
        if(nome == null || nome.isEmpty()) return false;
        if(preco <-0) return false;
        if(descricao == null || descricao.isEmpty()) return false;
        if(quantidade < 0) return false;

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_NOME, nome);
        values.put(COLUMN_PRECO, preco);
        values.put(COLUMN_DESCRICAO, descricao);
        values.put(COLUMN_QUANTIDADE, quantidade);
        values.put(COLUMN_QUANTIDADE, quantidade);
        long result = db.insert(TABLE_PRODUTOS, null, values);
        db.close();

        return result != -1;

    }

    public List<Produto> listarProdutos(){
        List<Produto> produtos = new ArrayList<>();
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUTOS, null););

        while (cursor.moveToNext()){
            String imagem = cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_IMAGEM)) ? null:
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGEM)) ;
            Produto produto = new Produto(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOME)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRECO)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRICAO)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTIDADE)),
                    imagem
            );
            produtos.add((produto));
        }
        cursor.close();
        db.close();
        return produtos;
    }







}
