package Os.Maiores;

public class TipoAula {
    public String nome;
    public String descricao;
    public String intensidade;

    public TipoAula(String nome, String descricao, String intensidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.intensidade = intensidade;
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

