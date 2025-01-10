package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Uma classe que representa diferentes tipos de subscrições, encapsulando
 * os detalhes da subscrição, como o nome, custo mensal e o limite de aulas.
 *
 * <p>
 * Também fornece funcionalidade para converter uma subscrição em formato JSON e
 * oferece mét0dos personalizados de igualdade e hash para comparar e gerir subscrições.
 * </p>
 */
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

    /**
     * Construtor para criar uma instância de Subscricao.
     *
     * <p>
     * @param nome O nome da subscrição.
     * </p>
     * <p>
     * @param custoMensal O custo mensal associado à subscrição.
     * </p>
     * <p>
     * @param limiteAulas O limite de aulas permitido na subscrição.
     * Use -1 para um número ilimitado.
     * </p>
     */
    public Subscricao(String nome, double custoMensal, int limiteAulas) {
        this.nome = nome;
        this.custoMensal = custoMensal;
        this.limiteAulas = limiteAulas;
    }

    /**
     * Construtor que cria uma instância da classe Subscricao a partir de um objeto JSON.
     *
     * <p>
     * @param jsonObject O objeto JSON que contém os detalhes da subscrição.
     * Deve incluir as chaves "nome" (String), "custoMensal" (double) e "limiteAulas" (int).
     * </p>
     */
    public Subscricao(JSONObject jsonObject){
        this.nome = jsonObject.getString("nome");
        this.custoMensal = jsonObject.getDouble("custoMensal");
        this.limiteAulas = jsonObject.getInt("limiteAulas");
    }

    /**
     * Obtém a descrição do limite de aulas permitidas na subscrição.
     *
     * <p>
     * As descrições possíveis incluem:
     * </p>
     * <ul>
     *   <li>"Ilimitado" para um limite de aulas igual a -1.</li>
     *   <li>"Ilimitado (exceto entre as 17h e as 20h)" para um limite de aulas igual a 0.</li>
     *   <li>Uma descrição indicando o número de aulas por semana para limites positivos.</li>
     * </ul>
     *
     * <p>
     * @return Uma string que representa a descrição do limite de aulas da subscrição.
     * </p>
     */
    // Mét0do para obter a descrição do limite de aulas
    public String getDescricaoLimiteAulas() {
        return switch (limiteAulas) {
            case -1 -> "Ilimitado";
            case 0 -> "Ilimitado (excepto entre as 17h e as 20h)";
            default -> limiteAulas + " aulas por semana";
        };
    }

    /**
     * Verifica se o objeto atual é igual a outro objeto dado.
     *
     * <p>
     * @param obj O objeto a ser comparado com o objeto atual.
     * </p>
     * <p>
     * @return true se os objetos forem iguais; false caso contrário.
     * </p>
     */
    // Mét0do equals para verificação da subscrição de alunos
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Subscricao that = (Subscricao) obj;
        return Objects.equals(nome, that.nome);
    }

    /**
     * Gera o código hash para esta subscrição com base no seu nome.
     *
     * <p>
     * @return Um número inteiro que representa o código hash deste objeto.
     * </p>
     */
   // Mét0do que gera código hash baseado no nome
    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

    /**
     * Converte os dados da subscrição num objeto JSON.
     *
     * <p>
     * @return Um JSONObject que contém o nome da subscrição ("nome"),
     * o custo mensal ("custoMensal") e o limite de aulas ("limiteAulas").
     * </p>
     */
    // Mét0do que converte dados de subscrição para ficheiro JSON
    public JSONObject toJSONObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("nome", this.getNome());
        map.put("custoMensal", this.getCustoMensal());
        map.put("limiteAulas", this.getLimiteAulas());
        return new JSONObject(map);
    }
}

