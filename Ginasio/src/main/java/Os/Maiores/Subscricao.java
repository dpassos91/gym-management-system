package Os.Maiores;

import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

public class Subscricao {

    private String nome;
    private double custoMensal;
    private int limiteAulas;
    protected double custo;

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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getCustoMensal() {
        return custoMensal;
    }

    public void setCustoMensal(double custoMensal) {
        this.custoMensal = custoMensal;
    }

    public int getLimiteAulas() {
        return limiteAulas;
    }

    public void setLimiteAulas(int limiteAulas) {
        this.limiteAulas = limiteAulas;
    }

    public JSONObject toJSONObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("nome", this.getNome());
        map.put("custoMensal", this.getCustoMensal());
        map.put("limiteAulas", this.getLimiteAulas());

        return new JSONObject(map);
    }

    /*

    public JSONObject toJSONObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("nome", this.getNome());
        jsonObject.put("limiteAulas", this.getLimiteAulas());
        jsonObject.put("custoMensal", this.getCustoMensal());

        return jsonObject;
    }

     */

}

