package com.ginasio;

import lombok.Getter;
import org.json.JSONObject;

public class TipoAula {
    // Getter para nome do Tipo de Aula
    @Getter
    public String nome;
    // Getter para descrição da aula
    @Getter
    public String descricao;
    // Getter para o nível de intensidade
    @Getter
    public String intensidade;

    public TipoAula(String nome, String descricao, String intensidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.intensidade = intensidade;
    }

    //TODO
    // Porque temos dois construtores?

    public TipoAula(JSONObject jsonObject) {
        this.nome = jsonObject.optString("nome");
        this.descricao = jsonObject.getString("descricao");
        this.intensidade = jsonObject.getString("intensidade");
    }

    // Mét0do que que retorna uma representação em String de TipoAula
    @Override
    public String toString() {
        return "TipoAula{" +
                "nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", intensidade='" + intensidade + '\'' +
                '}';
    }
}
