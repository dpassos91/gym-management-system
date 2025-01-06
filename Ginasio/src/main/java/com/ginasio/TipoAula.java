package com.ginasio;

import org.json.JSONObject;

public class TipoAula {
    public String nome;
    public String descricao;
    public String intensidade;

    public TipoAula(String nome, String descricao, String intensidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.intensidade = intensidade;
    }

    public TipoAula(JSONObject jsonObject) {
        this.nome = jsonObject.optString("nome");
        this.descricao = jsonObject.getString("descricao");
        this.intensidade = jsonObject.getString("intensidade");
    }

    public String getNomeAula() {
        return nome;
    }

    public String getDescricaoAula() {
        return descricao;
    }

    public String getIntensidadeAula() {
        return intensidade;
    }

    @Override
    public String toString() {
        return "TipoAula{" +
                "nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", intensidade='" + intensidade + '\'' +
                '}';
    }
}
