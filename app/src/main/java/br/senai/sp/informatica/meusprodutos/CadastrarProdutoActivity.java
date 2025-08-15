package br.senai.sp.informatica.meusprodutos;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.meuprimeiroapp.R;

public class CadastrarProdutoActivity extends AppCompatActivity {
    private static final int REQUEST_CAMERA = 100;
    private static final int REQUEST_GALERIA = 101;
    private static final int REQUEST_PERMISSOES = 200;

    private EditText editNome, editPreco, editDescricao, editQuantidade;
    private Button btnSalvar;
    private ImagemView imgProduto;
    private Uri imagemSelecionadaUri;
    private String caminhoImagemAtual;
    private DatabaseHelper dbHelper;

    protected void onCreate(Bundle saveInstanceState){
        super.onCreate();
        setContentView(R.layout.activity_cadastrar_produtos);

        dbHelper = new DatabaseHelper(this);

        editNome = findViewById(R.id.editNome);
        editPreco = findViewById(R.id.editPreco);
        editDescricao = findViewById(R.id.editDescricao);
        editQuantidade = findViewById(R.id.editQuantidade);
        btnSalvar = findViewById(R.id.btnSalvar);

        btnSalvar.setOnClickListener(view -> {

            String nome = editNome.getText().toString().trim();
            String precoStr = editPreco.getText().toString().trim();
            String descricao = editDescricao.getText().toString().trim();
            String quantidadeStr = editQuantidade.getText().toString().trim();

            if(nome.isEmpty() || precoStr.isEmpty() || quantidadeStr.isEmpty()){
                Toast.makeText(this, "Preencha todos os campos obrigatórios", Toast.LENGTH_SHORT).show();
                return;
            }
            double preco;
            int quantidade;

            try {
                preco = Double.parseDouble(precoStr);
                quantidade = Integer.parseInt(quantidadeStr);
            }catch (NumberFormatException e){
               Toast.makeText(this, "Informe preço e quantidade válidos", Toast.LENGTH_SHORT).show();
               return;
            }
            boolean sucesso = dbHelper.adicionarProduto(nome, preco, descricao, quantidade);
            if (sucesso){
                Toast.makeText(this, "Produto salvo com sucesso", Toast.LENGTH_SHORT).show();
            }
        });
    }




}
