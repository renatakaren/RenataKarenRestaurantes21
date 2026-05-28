package com.professoraecio.ffagendamobile.api;

import com.google.gson.Gson;
import com.professoraecio.ffagendamobile.http.HttpHelper;
import com.professoraecio.ffagendamobile.model.Restaurante;

public class RestauranteApi {

    // Converte o objeto Restaurante para uma String JSON usando Gson
    public String toJson(Restaurante restaurante){
        Gson gson = new Gson();
        return gson.toJson(restaurante);
    }

    // POST: http://10.0.2.2:3000/api.restaurante/restaurante-dao/create
    public String inserir(Restaurante restaurante){
        String restauranteJson = this.toJson(restaurante);
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.post(restauranteJson, "/api.restaurante/restaurante-dao/create");
    }

    // GET: http://10.0.2.2:3000/api.restaurante/restaurante-dao/getId?id=1
    public String buscar(Restaurante restaurante){
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.get("/api.restaurante/restaurante-dao/getId?id=" + restaurante.getId());
    }

    // GET: http://10.0.2.2:3000/api.restaurante/restaurante-dao/getAll
    public String todos(){
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.get("/api.restaurante/restaurante-dao/getAll");
    }

    // POST: http://10.0.2.2:3000/api.restaurante/restaurante-dao/update
    public String atualizar(Restaurante restaurante){
        String restauranteJson = this.toJson(restaurante);
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.post(restauranteJson, "/api.restaurante/restaurante-dao/update");
    }

    // POST: http://10.0.2.2:3000/api.restaurante/restaurante-dao/delete
    public String excluir(Restaurante restaurante){
        String restauranteJson = this.toJson(restaurante);
        HttpHelper httpHelper = new HttpHelper();
        return httpHelper.post(restauranteJson, "/api.restaurante/restaurante-dao/delete");
    }
}