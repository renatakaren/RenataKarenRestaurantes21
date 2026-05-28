package com.professoraecio.ffagendamobile.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.professoraecio.ffagendamobile.R;
import com.professoraecio.ffagendamobile.model.Carro;

import java.util.List;

public class CarroAdapter extends BaseAdapter {

    private Context context;
    private List<Carro> listaCarros;

    public CarroAdapter(Context context, List<Carro> listaCarros) {
        this.context = context;
        this.listaCarros = listaCarros;
    }

    @Override
    public int getCount() {
        return listaCarros.size();
    }

    @Override
    public Object getItem(int position) {
        return listaCarros.get(position);
    }

    @Override
    public long getItemId(int position) {
        return listaCarros.get(position).getId_carro();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Infla o layout xml do item_carro que desenhamos
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_carro, parent, false);
        }

        // Pega o carro atual da lista
        final Carro carro = listaCarros.get(position);

        // Vincula os componentes do XML do item
        TextView txtModelo = convertView.findViewById(R.id.txtModelo);
        TextView txtFabricante = convertView.findViewById(R.id.txtFabricante);
        TextView txtAno = convertView.findViewById(R.id.txtAno);
        Button btnEditar = convertView.findViewById(R.id.btnEditar);
        Button btnRemover = convertView.findViewById(R.id.btnRemover);

        // Preenche os dados do carro no XML
        txtModelo.setText(carro.getModelo());
        txtFabricante.setText(carro.getFabricante());
        txtAno.setText("Ano: " + carro.getAno());

        // Configura a ação do botão Editar
        // Configura a ação do botão Editar
        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Cria a intenção para abrir a tela de Cadastro
                android.content.Intent intent = new android.content.Intent(context, com.professoraecio.ffagendamobile.CadastroCarroActivity.class);

                // Passa os dados do carro atual para a próxima tela
                intent.putExtra("id_carro", carro.getId_carro());
                intent.putExtra("modelo", carro.getModelo());
                intent.putExtra("fabricante", carro.getFabricante());
                intent.putExtra("ano", carro.getAno());

                // Abre a tela
                context.startActivity(intent);
            }
        });

        // Configura a ação do botão Remover
        // Configura a ação do botão Remover
        btnRemover.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Dispara a remoção em uma Thread separada para não travar o app
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            // Instancia a API de carros e chama o método excluir
                            com.professoraecio.ffagendamobile.api.CarroApi carroApi = new com.professoraecio.ffagendamobile.api.CarroApi();
                            String resposta = carroApi.excluir(carro);

                            // Atualiza a interface do usuário após deletar no banco
                            if (context instanceof android.app.Activity) {
                                ((android.app.Activity) context).runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Toast.makeText(context, "Carro removido com sucesso!", Toast.LENGTH_SHORT).show();

                                        // Remove o carro da lista local do Adapter e atualiza a tela
                                        listaCarros.remove(position);
                                        notifyDataSetChanged();
                                    }
                                });
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            if (context instanceof android.app.Activity) {
                                ((android.app.Activity) context).runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Toast.makeText(context, "Erro ao remover o carro!", Toast.LENGTH_LONG).show();
                                    }
                                });
                            }
                        }
                    }
                }).start();
            }
        });

        return convertView;
    }
}