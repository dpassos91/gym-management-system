package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class Subscricao {

    // Getter e Setter para nome
    @Setter
    @Getter
    private String nome;
    // Getter para custo mensal
    @Getter
    private double custoMensal;
    // Getter para o limite de aulas
    @Getter
    private int limiteAulas;

    //TODO
    // Porque temos dois construtores?
    public Subscricao(String nome, double custoMensal, int limiteAulas) {
        this.nome = nome;
        this.custoMensal = custoMensal;
        this.limiteAulas = limiteAulas;
    }

    public Subscricao(JSONObject jsonObject){
        this.nome = jsonObject.getString("nome");
        this.custoMensal = jsonObject.getDouble("custoMensal");
        this.limiteAulas = jsonObject.getInt("limiteAulas");
    }

    // Mét0do para obter a descrição do limite de aulas
    public String getDescricaoLimiteAulas() {
        return switch (limiteAulas) {
            case -1 -> "Ilimitado";
            case 0 -> "Ilimitado (excepto entre as 17h e as 20h)";
            default -> limiteAulas + " aulas por semana";
        };
    }

    // Mét0do equals para verificação da subscrição de alunos
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Subscricao that = (Subscricao) obj;
        return Objects.equals(nome, that.nome);
    }

   // Mét0do que gera código hash baseado no nome
    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

    // Mét0do que converte dados de subscrição para ficheiro JSON
    public JSONObject toJSONObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("nome", this.getNome());
        map.put("custoMensal", this.getCustoMensal());
        map.put("limiteAulas", this.getLimiteAulas());
        return new JSONObject(map);
    }
}

