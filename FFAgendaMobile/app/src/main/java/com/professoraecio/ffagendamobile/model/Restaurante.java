package com.professoraecio.ffagendamobile.model;



import java.io.Serializable;



public class Restaurante implements Serializable {

    private int id;

    private String nome;

    private String endereco;

    private String culinaria;



// Construtor vazio (necessário para bibliotecas de conversão JSON)

    public Restaurante() {

    }



// Construtor completo

    public Restaurante(int id, String nome, String endereco, String culinaria) {

        this.id = id;

        this.nome = nome;

        this.endereco = endereco;

        this.culinaria = culinaria;

    }



// Getters e Setters

    public int getId() {

        return id;

    }



    public void setId(int id) {

        this.id = id;

    }



    public String getNome() {

        return nome;

    }



    public void setNome(String nome) {

        this.nome = nome;

    }



    public String getEndereco() {

        return endereco;

    }



    public void setEndereco(String endereco) {

        this.endereco = endereco;

    }



    public String getCulinaria() {

        return culinaria;

    }



    public void setCulinaria(String culinaria) {

        this.culinaria = culinaria;

    }

}

