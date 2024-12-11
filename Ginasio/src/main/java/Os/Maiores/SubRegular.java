package Os.Maiores;

//○ Cada aluno pode inscrever-se em um máximo de 2 aulas por semana
//○ Não existe limite ao horário das aulas
//○ Custo de 59.90€ / mês

public class SubRegular extends Subscricao {

    public SubRegular(String nome, double custoMensal, int limiteAulas) {
        super("Regular", 59.90, 2);


    }

}