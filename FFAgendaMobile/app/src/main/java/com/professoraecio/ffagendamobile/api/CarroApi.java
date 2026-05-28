package com.professoraecio.ffagendamobile.api;

import com.google.gson.Gson;
import com.professoraecio.ffagendamobile.http.HttpHelper;
import com.professoraecio.ffagendamobile.model.Carro; // Vamos criar esse model a seguir

public class CarroApi {

    // Converte o objeto Carro para uma String JSON usando Gson
    public String toJson(Carro carro){
        Gson gson = new Gson();
        return gson.toJson(carro);
    }

    // POST: http://10.0.2.2:3000/api.concessionaria/carro-dao/create
    public String inserir(Carro carro){
        String carroJson = this.toJson(carro);
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.post(carroJson, "/api.concessionaria/carro-dao/create");
    }

    // GET: http://10.0.2.2:3000/api.concessionaria/carro-dao/getId?id=1
    public String buscar(Carro carro){
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.get("/api.concessionaria/carro-dao/getId?id=" + carro.getId_carro());
    }

    // GET: http://10.0.2.2:3000/api.concessionaria/carro-dao/getAll
    public String todos(){
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.get("/api.concessionaria/carro-dao/getAll");
    }

    // POST: http://10.0.2.2:3000/api.concessionaria/carro-dao/update
    public String atualizar(Carro carro){
        String carroJson = this.toJson(carro);
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.post(carroJson, "/api.concessionaria/carro-dao/update");
    }

    // POST: http://10.0.2.2:3000/api.concessionaria/carro-dao/delete
    public String excluir(Carro carro){
        String carroJson = this.toJson(carro);
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.post(carroJson, "/api.concessionaria/carro-dao/delete");
    }
}