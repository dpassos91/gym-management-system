package com.ginasio;

import lombok.Getter;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A classe TipoAula representa a estrutura de um tipo de aula, encapsulando o seu
 * nome, descrição e nível de intensidade.
 *
 * <p>
 * Fornece mét0dos para manipular os seus dados e realizar a conversão entre os formatos
 * de texto e JSON.
 * </p>
 */
@Getter
public class TipoAula {
    // Getter para nome do Tipo de Aula
    public String nome;
    // Getter para descrição da aula
    public String descricao;
    // Getter para o nível de intensidade
    public String intensidade;

    /**
     * Construtor para a classe TipoAula.
     *
     * @param nome        o nome do tipo de aula
     * @param descricao   uma breve descrição do tipo de aula
     * @param intensidade o nível de intensidade associado ao tipo de aula
     */
    public TipoAula(String nome, String descricao, String intensidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.intensidade = intensidade;
    }

    /**
     * Construtor que cria uma instância de TipoAula com base num objeto JSONObject.
     *
     * <p>
     *
     * @param jsonObject O objeto JSON contendo os dados do tipo de aula.
     *                   Deve conter as chaves "nome", "descricao" e "intensidade", sendo que "nome" é opcional
     *                   e pode retornar uma string vazia caso não exista.
     *                   </p>
     */
    public TipoAula(JSONObject jsonObject) {
        this.nome = jsonObject.optString("nome");
        this.descricao = jsonObject.getString("descricao");
        this.intensidade = jsonObject.getString("intensidade");
    }

    /**
     * Converte a instância atual de TipoAula num JSONObject, mapeando as suas propriedades
     * para pares chave-valor correspondentes em JSON.
     *
     * <p>
     *
     * @return Um JSONObject que representa a instância atual, onde as chaves são "nome",
     * "descricao" e "intensidade", e os seus valores são preenchidos com base nos
     * atributos respetivos de TipoAula.
     * </p>
     */
    public JSONObject toJSONObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("nome", this.getNome());
        map.put("descricao", this.getDescricao());
        map.put("intensidade", this.getIntensidade());
        return new JSONObject(map);
    }

    /**
     * Retorna uma representação em forma de string do objeto TipoAula.
     *
     * <p>
     *
     * @return Uma string contendo os valores dos atributos "nome", "descricao" e
     * "intensidade", formatados como pares chave-valor dentro de parênteses curvos.
     * </p>
     */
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
