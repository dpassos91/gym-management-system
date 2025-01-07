package com.ginasio;

import lombok.Getter;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public class TipoAula {
    // Getter para nome do Tipo de Aula
    public String nome;
    // Getter para descrição da aula
    public String descricao;
    // Getter para o nível de intensidade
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

    public JSONObject toJSONObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("nome", this.getNome());
        map.put("descricao", this.getDescricao());
        map.put("intensidade", this.getIntensidade());
        return new JSONObject(map);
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
