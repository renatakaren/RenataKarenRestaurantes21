package com.professoraecio.ffagendamobile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.professoraecio.ffagendamobile.api.CarroApi;
import com.professoraecio.ffagendamobile.model.Carro;

public class CadastroCarroActivity extends AppCompatActivity {

    private EditText editModelo, editFabricante, editAno;
    private Button btnSalvarCarro;
    private CarroApi carroApi = new CarroApi();

    // Variável para controle: se for 0 é cadastro, se for maior que 0 é edição
    private int idCarroEdicao = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_carro);

        editModelo = findViewById(R.id.editModelo);
        editFabricante = findViewById(R.id.editFabricante);
        editAno = findViewById(R.id.editAno);
        btnSalvarCarro = findViewById(R.id.btnSalvarCarro);

        // Verificando se vieram dados de edição da lista
        if (getIntent().hasExtra("id_carro")) {
            idCarroEdicao = getIntent().getIntExtra("id_carro", 0);
            editModelo.setText(getIntent().getStringExtra("modelo"));
            editFabricante.setText(getIntent().getStringExtra("fabricante"));
            editAno.setText(String.valueOf(getIntent().getIntExtra("ano", 0)));

            // Muda os textos da tela para o usuário saber que está editando
            btnSalvarCarro.setText("ATUALIZAR CARRO");
            btnSalvarCarro.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#2196F3")));
        }

        btnSalvarCarro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                salvarOuAtualizarNoBackend();
            }
        });
    }

    private void salvarOuAtualizarNoBackend() {
        final String modelo = editModelo.getText().toString().trim();
        final String fabricante = editFabricante.getText().toString().trim();
        final String anoStr = editAno.getText().toString().trim();

        if (modelo.isEmpty() || fabricante.isEmpty() || anoStr.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        final int ano = Integer.parseInt(anoStr);

        // Monta o objeto carro com o ID guardado (0 para novo, ou o ID real para edição)
        final Carro carroObjeto = new Carro(idCarroEdicao, modelo, fabricante, ano);

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String resposta;

                    // Se idCarroEdicao for maior que 0, chama atualizar, senão chama inserir
                    if (idCarroEdicao > 0) {
                        resposta = carroApi.atualizar(carroObjeto);
                    } else {
                        resposta = carroApi.inserir(carroObjeto);
                    }

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(CadastroCarroActivity.this, "Operação realizada com sucesso!", Toast.LENGTH_SHORT).show();
                            finish(); // Volta para a listagem principal, disparando o onResume()
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(CadastroCarroActivity.this, "Erro ao processar dados!", Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        }).start();
    }
}