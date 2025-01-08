package com.ginasio;

import java.util.*;

public class Estatisticas {

    protected List<Aula> aulas;

    public Estatisticas(List<Aula> aulas) {
        this.aulas = aulas;
    }

    public void mostrarEstatisticas() {
        // GestaoGinasio ginasio = Ginasio.getInstance();
        // boolean continua = true;

        System.out.println("O que deseja ver?");
        System.out.println("1. Top 5 Aulas com maior presença");
        System.out.println("2. Top 5 Aulas com menor presença");
        System.out.println("3. Lista de Alunos que nunca participaram numa aula");
        System.out.println("4. Lista de Alunos com mais presenças em aulas");
        System.out.println("5. Top 5 de Alunos com maior saldo de dívida");
        System.out.println("6. Top 5 de Professores com maior número de horas de aulas lecionadas");
        System.out.println("7. Top 5 de Professores com menor número de horas de aulas lecionadas");
        System.out.println("8. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = Utilizador.leOpcao(8);

        switch (opcao) {
            case 1 -> {
                GestaoGinasio.clearScreen();
                mostrarTop5AulasMaisPresencas();
            }
            case 2 -> {}
            case 3 -> {}
            case 4 -> {}
            case 5 -> {}
            case 6 -> {}
            case 7 -> {}
            case 8 -> {}
        }


        System.out.println();
        mostrarTop5AulasMenosPresencas();
    }

    private void mostrarTop5AulasMaisPresencas() {
        System.out.println("Top 5 Aulas com Mais Presenças:");
        List<Aula> aulasSorted = new ArrayList<>(aulas);
        aulasSorted.sort((a1, a2) -> Integer.compare(a2.getNumeroPresencas(), a1.getNumeroPresencas()));
        mostrarTop5(aulasSorted);
    }

    private void mostrarTop5AulasMenosPresencas() {
        System.out.println("Top 5 Aulas com Menos Presenças:");
        List<Aula> aulasSorted = new ArrayList<>(aulas);
        aulasSorted.sort(Comparator.comparingInt(Aula::getNumeroPresencas));

        mostrarTop5(aulasSorted);
    }

    private void mostrarTop5(List<Aula> aulasSorted) {
        for (int i = 0; i < Math.min(5, aulasSorted.size()); i++) {
            Aula aula = aulasSorted.get(i);
            System.out.printf("%d. %s - %d presenças%n",
                    i + 1, aula.getTipoAula().getNome(), aula.getNumeroPresencas());
        }
    }
}
