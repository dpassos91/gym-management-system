package com.ginasio;

import java.util.*;

/**
 * A classe Estatisticas fornece mét0dos para exibir várias estatísticas relacionadas
 * com aulas, alunos e professores.
 *
 * <p>
 * Isso inclui métricas como as aulas com maior participação, os alunos com mais
 * presenças e dados financeiros relacionados aos estudantes.
 * </p>
 *
 * <p>
 * As estatísticas são derivadas a partir de uma lista de aulas fornecida durante
 * a inicialização do objeto.
 * </p>
 */
public class Estatisticas {

    protected List<Aula> aulas;

    public Estatisticas(List<Aula> aulas) {
        this.aulas = aulas;
    }

    /**
     * Exibe um menu com várias opções estatísticas relacionadas à gestão de aulas de ginásio,
     * alunos e instrutores. O utilizador pode selecionar entre estas opções para visualizar
     * estatísticas específicas, como as 5 aulas com maior ou menor participação, listas de
     * alunos e os seus detalhes de participação, ou estatísticas relacionadas a desempenho
     * financeiro e de ensino de alunos e instrutores.
     *
     * <p>
     * Após a seleção, o mét0do executa a ação correspondente, navegando para submét0dos
     * específicos que exibem os dados solicitados e limpando o ecrã para proporcionar uma
     * interface de utilizador mais limpa.
     * </p>
     *
     * <p>
     * As opções disponíveis no menu são:
     * </p>
     *
     * <ol>
     * <li>Mostrar as 5 aulas com maior participação.</li>
     * <li>Mostrar as 5 aulas com menor participação.</li>
     * <li>Listar os alunos que nunca participaram numa aula.</li>
     * <li>Listar os alunos com mais presenças em aulas.</li>
     * <li>Mostrar os 5 alunos com as maiores dívidas em atraso.</li>
     * <li>Mostrar os 5 instrutores com o maior número de horas lecionadas.</li>
     * <li>Mostrar os 5 instrutores com o menor número de horas lecionadas.</li>
     * <li>Voltar ao menu anterior (atualmente redireciona para o mesmo menu; ver comentário TODO
     * para ajustes necessários).</li>
     * </ol>
     *
     * <p>
     * A seleção do utilizador é lida utilizando um mét0do utilitário, e a ação correspondente
     * é executada através da invocação de métodos auxiliares que realizam os cálculos e a
     * apresentação de dados necessários.
     * </p>
     */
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

    /**
     * Exibe as 5 aulas com maior participação.
     *
     * <p>
     * Este mét0do imprime uma lista ordenada das 5 aulas principais com base
     * no número de participações. Ele obtém a lista de aulas, ordena-a em
     * ordem decrescente com base no número de participações e delega a lógica
     * de exibição ao mét0do mostrarTop5.
     * </p>
     */
    // Mét0do para mostrar top5 de aulas com mais presenças
    private void mostrarTop5AulasMaisPresencas() {
        System.out.println("Top 5 Aulas com Mais Presenças:");
        List<Aula> aulasSorted = new ArrayList<>(aulas);
        aulasSorted.sort((a1, a2) -> Integer.compare(a2.getNumeroPresencas(), a1.getNumeroPresencas()));
        mostrarTop5(aulasSorted);
    }

    /**
     * Exibe as 5 aulas com menor número de presenças.
     *
     * <p>
     * Este mét0do exibe uma lista das 5 aulas com a menor quantidade de presenças registadas pelos alunos.
     * Para isso, cria uma cópia ordenada da lista de aulas baseada no número de presenças em ordem crescente
     * e delega a exibição para o mét0do auxiliar mostrarTop5.
     * </p>
     *
     * <p>
     * A exibição é realizada no terminal, fornecendo um resumo claro das aulas menos frequentadas.
     * </p>
     */
    // Mét0do para mostrar top5 de aulas com menos presenças
    private void mostrarTop5AulasMenosPresencas() {
        System.out.println("Top 5 Aulas com Menos Presenças:");
        List<Aula> aulasSorted = new ArrayList<>(aulas);
        aulasSorted.sort(Comparator.comparingInt(Aula::getNumeroPresencas));

        mostrarTop5(aulasSorted);
    }

    /**
     * Exibe uma lista com as 5 aulas principais com base no número de presenças,
     * de acordo com a ordem recebida na lista fornecida.
     *
     * <p>
     * Caso a lista de aulas contenha menos de 5 elementos, todas as aulas disponíveis são exibidas.
     * </p>
     *
     * @param aulasSorted uma lista de objetos do tipo Aula previamente ordenada com base
     *                    em critérios específicos, como o número de presenças.
     */
    // Mét0do para mostrar top 5
    private void mostrarTop5(List<Aula> aulasSorted) {
        for (int i = 0; i < Math.min(5, aulasSorted.size()); i++) {
            Aula aula = aulasSorted.get(i);
            System.out.printf("%d. %s - %d presenças%n",
                    i + 1, aula.getTipoAula().getNome(), aula.getNumeroPresencas());
        }
    }

    /**
     * Lista todos os alunos que nunca participaram em nenhuma aula.
     *
     * <p>
     * Este mét0do obtém a lista de todos os alunos do sistema de gestão do ginásio
     * e verifica os seus registos de participação em todas as aulas armazenadas.
     * Filtra os alunos que participaram em pelo menos uma aula e identifica aqueles
     * que nunca participaram em nenhuma aula.
     * </p>
     *
     * <p>
     * O mét0do imprime os nomes dos alunos sem registos de participação. Caso todos os
     * alunos tenham participado em pelo menos uma aula, é exibida uma mensagem a indicar
     * essa situação.
     * </p>
     *
     * <p>
     * Os dados de participação são verificados ao iterar pelos registos de presença
     * de cada aula no sistema.
     * </p>
     */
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

    /**
     * Lista os alunos com maior número de presenças em aulas e exibe os nomes
     * acompanhados do total de presenças registadas.
     *
     * <p>
     * Este mét0do realiza as seguintes operações:
     * </p>
     *
     * <ul>
     * <li>Percorre uma lista de aulas e, em cada aula, analisa os registos de presença de todos os alunos.</li>
     * <li>Conta as presenças acumuladas de cada aluno, armazenando esses dados numa estrutura de mapeamento.</li>
     * <li>Ordena os alunos com base no número de presenças em ordem decrescente.</li>
     * <li>Exibe os nomes dos alunos e a respetiva quantidade de presenças no terminal.</li>
     * </ul>
     *
     * <p>
     * O mét0do utiliza as seguintes estruturas:
     * </p>
     *
     * <ul>
     * <li>Um mapa para associar cada aluno ao seu total de presenças contabilizadas.</li>
     * <li>Uma lista ordenada para organizar os alunos por número de presenças.</li>
     * </ul>
     *
     * <p>
     * Este mét0do pode ser utilizado para identificar os alunos mais assíduos em aulas, auxiliando na análise de participação e engajamento.
     * </p>
     */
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

    /**
     * Lista os 5 alunos com maior saldo de dívida em atraso.
     *
     * <p>
     * Este mét0do identifica os alunos com os maiores valores de dívida no sistema
     * de gestão do ginásio e apresenta um resumo ordenado desses dados no terminal.
     * Caso não existam alunos com dívidas registadas, exibe uma mensagem correspondente.
     * </p>
     *
     * <p>
     * <strong>Funcionalidades:</strong>
     * </p>
     * <ul>
     * <li>Obtém a lista de todos os alunos do sistema.</li>
     * <li>Ordena os alunos em ordem decrescente com base no saldo de dívida.</li>
     * <li>Seleciona os 5 primeiros alunos da lista ordenada.</li>
     * <li>Exibe o nome e o valor da dívida de cada um dos 5 alunos no terminal.</li>
     * </ul>
     *
     * <p>
     * <strong>Observações:</strong>
     * </p>
     * <ul>
     * <li>O mét0do utiliza o padrão de projeto Singleton para aceder à instância de
     * Gestão do Ginásio (GestaoGinasio).</li>
     * <li>Se o número de alunos com dívida for menor que 5, exibe todos os alunos endividados disponíveis.</li>
     * </ul>
     */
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

    /**
     * Displays the top 5 professors who have taught the most classes.
     *
     * This method analyzes the list of classes (`Aula`) and calculates the total
     * number of classes each professor has taught, identified by their username.
     * A sorted list is then generated based on the number of classes taught,
     * and the details of the top 5 professors are displayed.
     *
     * The details include the professor's name, ID, and the total number of
     * classes they have taught. If a professor's name cannot be resolved, an
     * error message is logged, and the name is displayed as "Desconhecido".
     *
     * The data used for analysis is derived from a member list of lectures (`aulas`),
     * and professors are identified using their mapped username.
     */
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

    /**
     * Exibe os 5 professores que ministraram o maior número de aulas.
     *
     * <p>
     * Este mét0do analisa a lista de aulas (`Aula`) e calcula o número total
     * de aulas ministradas por cada professor, identificado pelo seu nome de utilizador.
     * É então gerada uma lista ordenada com base no número de aulas ministradas,
     * e são exibidos os detalhes dos 5 professores com maior número de aulas.
     * </p>
     *
     * <p>
     * Os detalhes incluem o nome do professor, o ID e o número total de aulas
     * que ministraram. Se o nome de um professor não puder ser resolvido, uma
     * mensagem de erro é registada, e o nome é exibido como "Desconhecido".
     * </p>
     *
     * <p>
     * Os dados usados para análise são derivados de uma lista de aulas (`aulas`),
     * e os professores são identificados com base no mapeamento do seu nome de utilizador.
     * </p>
     */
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

    /**
     * Encontra um professor pelo seu nome de utilizador no sistema de gestão de utilizadores do ginásio.
     *
     * @param username o nome de utilizador do professor a ser procurado
     * @return o professor (Utilizador) caso seja encontrado, ou null se não existir nenhum utilizador com o nome de utilizador especificado ou se a entrada for inválida
     */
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
