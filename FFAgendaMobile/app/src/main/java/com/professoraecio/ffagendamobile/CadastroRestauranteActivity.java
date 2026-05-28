package com.professoraecio.ffagendamobile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.professoraecio.ffagendamobile.api.RestauranteApi;
import com.professoraecio.ffagendamobile.model.Restaurante;

public class CadastroRestauranteActivity extends AppCompatActivity {

    private EditText editNomeRestaurante, editEnderecoRestaurante, editCulinariaRestaurante;
    private Button btnSalvarRestaurante;
    private RestauranteApi restauranteApi = new RestauranteApi();

    // Controle: 0 para cadastro, maior que 0 para edição
    private int idRestauranteEdicao = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_restaurante); // Aponta para o novo XML

        // Mapeando os componentes com os novos IDs específicos de restaurante
        editNomeRestaurante = findViewById(R.id.editNomeRestaurante);
        editEnderecoRestaurante = findViewById(R.id.editEnderecoRestaurante);
        editCulinariaRestaurante = findViewById(R.id.editCulinariaRestaurante);
        btnSalvarRestaurante = findViewById(R.id.btnSalvarRestaurante);

        // Verifica se vieram dados da Intent para edição
        if (getIntent().hasExtra("id")) {
            idRestauranteEdicao = getIntent().getIntExtra("id", 0);
            editNomeRestaurante.setText(getIntent().getStringExtra("nome"));
            editEnderecoRestaurante.setText(getIntent().getStringExtra("endereco"));
            editCulinariaRestaurante.setText(getIntent().getStringExtra("culinaria"));

            // Muda o texto do botão para o modo de edição
            btnSalvarRestaurante.setText("ATUALIZAR RESTAURANTE");
            btnSalvarRestaurante.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#2196F3")));
        }

        btnSalvarRestaurante.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                salvarOuAtualizarNoBackend();
            }
        });
    }

    private void salvarOuAtualizarNoBackend() {
        final String nome = editNomeRestaurante.getText().toString().trim();
        final String endereco = editEnderecoRestaurante.getText().toString().trim();
        final String culinaria = editCulinariaRestaurante.getText().toString().trim();

        if (nome.isEmpty() || endereco.isEmpty() || culinaria.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Instancia o objeto restaurante com os novos dados informados
        final Restaurante restauranteObjeto = new Restaurante(idRestauranteEdicao, nome, endereco, culinaria);

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String resposta;

                    if (idRestauranteEdicao > 0) {
                        resposta = restauranteApi.atualizar(restauranteObjeto);
                    } else {
                        resposta = restauranteApi.inserir(restauranteObjeto);
                    }

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(CadastroRestauranteActivity.this, "Operação realizada com sucesso!", Toast.LENGTH_SHORT).show();
                            finish(); // Encerra a tela e retorna para a listagem principal
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(CadastroRestauranteActivity.this, "Erro ao processar dados!", Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        }).start();
    }
}