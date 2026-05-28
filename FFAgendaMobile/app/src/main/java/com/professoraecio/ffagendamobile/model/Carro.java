package com.professoraecio.ffagendamobile.model;
import com.google.gson.annotations.SerializedName;
public class Carro {
    @SerializedName("id")
    private int id_carro;
    private String modelo;
    private String fabricante;
    private int ano;

    // Construtor vazio (necessário para o Gson)
    public Carro() {
    }

    // Construtor completo
    public Carro(int id_carro, String modelo, String fabricante, int ano) {
        this.id_carro = id_carro;
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.ano = ano;
    }

    // Getters e Setters
    public int getId_carro() { return id_carro; }
    public void setId_carro(int id_carro) { this.id_carro = id_carro; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
}