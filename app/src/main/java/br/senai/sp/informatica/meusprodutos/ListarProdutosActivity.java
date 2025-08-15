package br.senai.sp.informatica.meusprodutos;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.meuprimeiroapp.R;

import java.util.List;

public class ListarProdutosActivity extends AppCompatActivity {

    private ListView listProdutos;
    private DatabaseHelper dbHelper;

    protected void OnCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        setContentView(R.layout.activity_listar_produtos);

        listProdutos = findViewById(R.id.listProdutos);
        dbHelper = new DatabaseHelper(this);

        carregarProdutos();
    }

    private void carregarProdutos(){
        List<Produto> produtos = dbHelper.listarProdutos();
        ProdutoAdapter adapter = new ProdutoAdapter(this, produtos);

        listProdutos.setAdapter(adapter);
    }
}
