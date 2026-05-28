package com.professoraecio.ffagendamobile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.professoraecio.ffagendamobile.adapter.CarroAdapter;
import com.professoraecio.ffagendamobile.api.CarroApi;
import com.professoraecio.ffagendamobile.model.Carro;

import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listViewCarros;
    private List<Carro> listaDeCarros = new ArrayList<>();
    private CarroAdapter adapter;
    private CarroApi carroApi = new CarroApi();

    @Override
    protected void onCreate (Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincular a ListView do XML
        listViewCarros = findViewById(R.id.listViewCarros);

        // Configuração do clique do botão de ir para o cadastro
        Button btnIrParaCadastro = findViewById(R.id.btnIrParaCadastro);
        btnIrParaCadastro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                android.content.Intent intent = new android.content.Intent(MainActivity.this, CadastroCarroActivity.class);
                startActivity(intent);
            }
        });

        // REPARE: O carregarCarrosDoBackend() NÃO FICA MAIS AQUI!
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Toda vez que a tela voltar a ficar ativa (foco do usuário), ela recarrega a lista
        carregarCarrosDoBackend();
    }

    private void carregarCarrosDoBackend() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // 1. Chama o método da API que criamos (retorna o JSON string)
                    String jsonResposta = carroApi.todos();

                    // 2. Trata o JSON que vem no formato { "response": [...] }
                    JSONObject jsonObject = new JSONObject(jsonResposta);
                    String arrayCarrosJson = jsonObject.getString("response");

                    // 3. Converte o array JSON para uma Lista Java de Objetos Carro usando Gson
                    Gson gson = new Gson();
                    Type tipoLista = new TypeToken<ArrayList<Carro>>(){}.getType();
                    final List<Carro> carrosRetornados = gson.fromJson(arrayCarrosJson, tipoLista);

                    // 4. Atualiza a interface gráfica de volta na UI Thread
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (carrosRetornados != null) {
                                listaDeCarros.clear();
                                listaDeCarros.addAll(carrosRetornados);

                                // Instancia e define o adapter na ListView
                                adapter = new CarroAdapter(MainActivity.this, listaDeCarros);
                                listViewCarros.setAdapter(adapter);
                            }
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(MainActivity.this, "Erro ao buscar carros do servidor", Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        }).start();
    }
}
