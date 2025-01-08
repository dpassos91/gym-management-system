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
            case 2 -> {
                GestaoGinasio.clearScreen();
                mostrarTop5AulasMenosPresencas();
            }
            case 3 -> {
                GestaoGinasio.clearScreen();
                listarAlunosSemParticipacao();
            }
            case 4 -> {
                GestaoGinasio.clearScreen();
                listarAlunosComMaisPresencas();
            }
            case 5 -> {}
            case 6 -> {
                GestaoGinasio.clearScreen();
                mostrarTop5ProfessoresMaisHoras();
            }
            case 7 -> {}
            case 8 -> {}
        }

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

    public void listarAlunosSemParticipacao() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        List<Aluno> todosAlunos = ginasio.getUtilizadores().values().stream()
                .filter(u -> u instanceof Aluno)
                .map(u -> (Aluno) u)
                .toList();

        List<Aluno> alunosNuncaParticiparam = new ArrayList<>(todosAlunos);

        for (Aula aula : aulas) {
            for (Map.Entry<Aluno, Boolean> entrada : aula.getPresencas().entrySet()) {
                if (entrada.getValue()) {
                    alunosNuncaParticiparam.remove(entrada.getKey());
                }
            }
        }

        System.out.println("Alunos que nunca participaram em uma aula:");
        if (alunosNuncaParticiparam.isEmpty()) {
            System.out.println("Todos os alunos participaram em pelo menos uma aula.");
        } else {
            for (Aluno aluno : alunosNuncaParticiparam) {
                System.out.println(aluno.getNome());
            }
        }
    }

    public void listarAlunosComMaisPresencas() {
        Map<Aluno, Integer> presencasPorAluno = new HashMap<>();

        // Contar presenças
        for (Aula aula : aulas) {
            for (Map.Entry<Aluno, Boolean> entrada : aula.getPresencas().entrySet()) {
                if (entrada.getValue()) {
                    presencasPorAluno.merge(entrada.getKey(), 1, Integer::sum);
                }
            }
        }

        // Ordenar alunos por número de presenças
        List<Map.Entry<Aluno, Integer>> alunosOrdenados = new ArrayList<>(presencasPorAluno.entrySet());
        alunosOrdenados.sort((a1, a2) -> a2.getValue().compareTo(a1.getValue()));

        // Exibir lista
        System.out.println("Alunos com mais presenças em aulas:");
        for (Map.Entry<Aluno, Integer> entrada : alunosOrdenados) {
            System.out.printf("%s - %d presenças%n", entrada.getKey().getNome(), entrada.getValue());
        }
    }

    public void mostrarTop5ProfessoresMaisHoras() {
        System.out.println("Top 5 de Professores com maior número de aulas lecionadas:");

        // Criar um mapa para armazenar o total de aulas por ID de professor
        Map<String, Integer> aulasPorProfessorId = new HashMap<>();

        // Contar o número de aulas para cada ID de professor
        for (Aula aula : aulas) {
            String professorId = aula.getProfessorId(); // Obtém o ID do professor como String
            aulasPorProfessorId.put(professorId, aulasPorProfessorId.getOrDefault(professorId, 0) + 1);
        }

        // Ordenar os IDs dos professores pelo número de aulas (decrescente)
        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(aulasPorProfessorId.entrySet());
        listaOrdenada.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // Exibir os top 5 professores
        int contador = 0;
        for (Map.Entry<String, Integer> entry : listaOrdenada) {
            if (contador >= 5) break;
            String professorId = entry.getKey();
            int totalAulas = entry.getValue();

            // Aqui você pode buscar o nome do professor a partir do ID
            Professor professor = encontrarProfessorPorId(professorId); // Método fictício para obter o Professor pelo ID
            String nomeProfessor = (professor != null) ? professor.getNome() : "Desconhecido";

            System.out.printf("%d. %s (ID: %s) - %d aulas\n", contador + 1, nomeProfessor, professorId, totalAulas);
            contador++;
        }
    }

    public Professor encontrarProfessorPorId(String id) {
        Map<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();
        Utilizador utilizador = utilizadores.get(id);
        if (utilizador instanceof Professor) {
            return (Professor) utilizador;
        }
        return null; // Retorna null se não encontrar ou se não for um Professor
    }

    /*public void mostrarTop5ProfessoresMaisHoras() {
        System.out.println("Top 5 de Professores com maior número de aulas lecionadas:");

        // Criar um mapa para armazenar o total de aulas por professor
        Map<Professor, Integer> aulasPorProfessor = new HashMap<>();

        // Contar o número de aulas para cada professor
        for (Aula aula : aulas) {
            Professor professor = aula.getProfessor();
            aulasPorProfessor.put(professor, aulasPorProfessor.getOrDefault(professor, 0) + 1);
        }

        // Ordenar os professores pelo número de aulas (decrescente)
        List<Map.Entry<Professor, Integer>> listaOrdenada = new ArrayList<>(aulasPorProfessor.entrySet());
        listaOrdenada.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // Exibir os top 5 professores
        int contador = 0;
        for (Map.Entry<Professor, Integer> entry : listaOrdenada) {
            if (contador >= 5) break;
            Professor professor = entry.getKey();
            int totalAulas = entry.getValue();
            System.out.printf("%d. %s - %d aulas\n", contador + 1, professor.getNome(), totalAulas);
            contador++;
        }
    }*/

    /*public void mostrarTop5ProfessoresMaisHoras() {
        System.out.println("Top 5 de Professores com maior número de horas de aulas lecionadas:");

        // Criar um mapa para armazenar o total de horas por professor
        Map<Professor, Integer> horasPorProfessor = new HashMap<>();

        // Calcular o total de horas para cada professor
        for (Aula aula : aulas) {
            Professor professor = aula.getProfessorId();
            int duracaoAula = aula.getDuracao(); // Assumindo que a duração está em horas
            horasPorProfessor.put(professor, horasPorProfessor.getOrDefault(professor, 0) + duracaoAula);
        }

        // Ordenar os professores pelo número de horas (decrescente)
        List<Map.Entry<Professor, Integer>> listaOrdenada = new ArrayList<>(horasPorProfessor.entrySet());
        listaOrdenada.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // Exibir os top 5 professores
        int contador = 0;
        for (Map.Entry<Professor, Integer> entry : listaOrdenada) {
            if (contador >= 5) break;
            Professor professor = entry.getKey();
            int totalHoras = entry.getValue();
            System.out.printf("%d. %s - %d horas\n", contador + 1, professor.getNome(), totalHoras);
            contador++;
        }
    }*/
}
