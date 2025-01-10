package com.ginasio;

import java.util.*;

public class Estatisticas {

    protected List<Aula> aulas;

    public Estatisticas(List<Aula> aulas) {
        this.aulas = aulas;
    }

    public void mostrarEstatisticas() {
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
            case 5 -> {
                GestaoGinasio.clearScreen();
                listarTop5AlunosComMaiorDivida();
            }
            case 6 -> {
                GestaoGinasio.clearScreen();
                mostrarTop5ProfessoresMaisHoras();
            }
            case 7 -> {
                GestaoGinasio.clearScreen();
                mostrarTop5ProfessoresMenosHoras();
            }
            case 8 -> {
                GestaoGinasio.clearScreen();
                mostrarEstatisticas(); // TODO corrigir este voltar atrás
            }
        }

    }

    // Mét0do para mostrar top5 de aulas com mais presenças
    private void mostrarTop5AulasMaisPresencas() {
        System.out.println("Top 5 Aulas com Mais Presenças:");
        List<Aula> aulasSorted = new ArrayList<>(aulas);
        aulasSorted.sort((a1, a2) -> Integer.compare(a2.getNumeroPresencas(), a1.getNumeroPresencas()));
        mostrarTop5(aulasSorted);
    }

    // Mét0do para mostrar top5 de aulas com menos presenças
    private void mostrarTop5AulasMenosPresencas() {
        System.out.println("Top 5 Aulas com Menos Presenças:");
        List<Aula> aulasSorted = new ArrayList<>(aulas);
        aulasSorted.sort(Comparator.comparingInt(Aula::getNumeroPresencas));

        mostrarTop5(aulasSorted);
    }

    // Mét0do para mostrar top 5
    private void mostrarTop5(List<Aula> aulasSorted) {
        for (int i = 0; i < Math.min(5, aulasSorted.size()); i++) {
            Aula aula = aulasSorted.get(i);
            System.out.printf("%d. %s - %d presenças%n",
                    i + 1, aula.getTipoAula().getNome(), aula.getNumeroPresencas());
        }
    }

    // Mét0do para mostrar alunos que nunca participaram numa aula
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

    // Mét0do para mostrar alunos com mais presenças em aulas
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

    // Mét0do para mostrar o top5 alunos com maior dívida
    public void listarTop5AlunosComMaiorDivida() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        List<Aluno> todosAlunos = ginasio.getUtilizadores().values().stream()
                .filter(u -> u instanceof Aluno)
                .map(u -> (Aluno) u)
                .sorted(Comparator.comparing(Aluno::getSaldoDivida).reversed())
                .limit(5)
                .toList();

        System.out.println("5. Top 5 de Alunos com maior saldo de dívida");
        if (todosAlunos.isEmpty()) {
            System.out.println("Não há alunos com dívidas registradas.");
        } else {
            for (int i = 0; i < todosAlunos.size(); i++) {
                Aluno aluno = todosAlunos.get(i);
                System.out.printf("%d. %s - Dívida: %.2f€%n",
                        i + 1, aluno.getNome(), aluno.getSaldoDivida());
            }
        }
    }


    // Mét0do para mostrar professores com mais aulas lecionadas
    public void mostrarTop5ProfessoresMaisHoras() {
        System.out.println("Top 5 de Professores com maior número de aulas lecionadas:");

        Map<String, Integer> aulasPorProfessorUsername = new HashMap<>();

        // Contabiliza o número de aulas por professor usando username
        for (Aula aula : aulas) {
            String professorUsername = aula.professor.getUsername(); // Usando getUsername
            aulasPorProfessorUsername.put(professorUsername, aulasPorProfessorUsername.getOrDefault(professorUsername, 0) + 1);
        }

        // Ordena a lista de professores com base no número de aulas
        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(aulasPorProfessorUsername.entrySet());
        listaOrdenada.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        int contador = 0;
        for (Map.Entry<String, Integer> entry : listaOrdenada) {
            if (contador >= 5) break;

            String professorUsername = entry.getKey();
            int totalAulas = entry.getValue();

            // Obtém o utilizador correspondente ao username do professor
            Utilizador utilizador = encontrarProfessorPorUsername(professorUsername);

            // Verifica se o utilizador foi encontrado e obtém o nome
            String nomeProfessor = (utilizador instanceof Professor) ? utilizador.getNome() : "Desconhecido";

            // Se o nome for "Desconhecido", loga um erro para depuração
            if (nomeProfessor.equals("Desconhecido")) {
                System.out.println("Erro: Professor com username " + professorUsername + " não encontrado.");
            }

            System.out.printf("%d. %s (ID: %s) - %d aulas\n", contador + 1, nomeProfessor, utilizador.getId(), totalAulas);
            contador++;
        }
    }

    // Mét0do para mostrar professores com menos aulas lecionadas
    public void mostrarTop5ProfessoresMenosHoras() {
        System.out.println("Top 5 de Professores com menor número de aulas lecionadas:");

        Map<String, Integer> aulasPorProfessorUsername = new HashMap<>();

        // Contabiliza o número de aulas por professor usando username
        for (Aula aula : aulas) {
            String professorUsername = aula.professor.getUsername(); // Usando getUsername
            aulasPorProfessorUsername.put(professorUsername, aulasPorProfessorUsername.getOrDefault(professorUsername, 0) + 1);
        }

        // Ordena a lista de professores com base no número de aulas em ordem crescente
        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(aulasPorProfessorUsername.entrySet());
        listaOrdenada.sort(Map.Entry.comparingByValue()); // Ordena em ordem crescente

        int contador = 0;
        for (Map.Entry<String, Integer> entry : listaOrdenada) {
            if (contador >= 5) break;

            String professorUsername = entry.getKey();
            int totalAulas = entry.getValue();

            // Obtém o utilizador correspondente ao username do professor
            Utilizador utilizador = encontrarProfessorPorUsername(professorUsername);

            // Verifica se o utilizador foi encontrado e obtém o nome
            String nomeProfessor = (utilizador instanceof Professor) ? utilizador.getNome() : "Desconhecido";

            // Se o nome for "Desconhecido", loga um erro para depuração
            if (nomeProfessor.equals("Desconhecido")) {
                System.out.println("Erro: Professor com username " + professorUsername + " não encontrado.");
            }

            System.out.printf("%d. %s (Username: %s) - %d aulas\n", contador + 1, nomeProfessor, utilizador.getId(), totalAulas);
            contador++;
        }
    }

    // Mét0do para encontrar professor por username
    public Utilizador encontrarProfessorPorUsername(String username) {
        if (username == null || username.isEmpty()) {
            return null;
        }

        GestaoGinasio ginasio = Ginasio.getInstance();
        Map<String, Utilizador> utilizadores = ginasio.getUtilizadores();

        // Percorre o mapa para encontrar o utilizador pelo username
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador.getUsername().equals(username)) {
                return utilizador; // Retorna o utilizador encontrado
            }
        }

        return null; // Retorna null se não encontrar um professor
    }
}
