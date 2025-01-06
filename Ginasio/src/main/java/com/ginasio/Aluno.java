package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

public class Aluno extends Utilizador {
    // Setter para a Subscricao, permite alterar a subscrição do aluno
    // Getter para a Subscricao
    @Setter
    @Getter
    private Subscricao subscricao;

    // Armazena a coleção de aulas a que o aluno está inscrito
    private Set<Aula> aulasInscritas;

    // Armazena aulas disponíveis
    @Getter
    private List<Aula> aulas = new ArrayList<>();

    public Aluno(JSONObject jsonObject, Subscricao subscricao) {
        super(jsonObject);
        this.subscricao = subscricao;
        this.aulasInscritas = new HashSet<>();
    }

    // Mét0do para consulta Geral de Aulas do ponto de vista do Aluno
    @Override
    public void consultaGeralAulas() {
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.aulaDetalhes());
            System.out.println();
        }
    }

    // Mét0do de Menu de Aluno
    protected void menuAluno() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        boolean continua = true;

        System.out.println("Bem-vindo(a) " + ginasio.getUtilizadorActual().getNome() + "!");
        System.out.println(ginasio.getUtilizadorActual().getId());

        while (continua) {
            System.out.println("O que deseja fazer?");
            System.out.println("1. Gestão de Conta");
            System.out.println("2. Gestão Aulas");
            System.out.println("3. Gestão Financeira");
            System.out.println("4. Logout\n");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(4);

            switch (opcao) {
                case 1:
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoConta();
                    break;
                case 2:
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoAulas();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Gestão Financeira em manutenção. Boas festas!");
                    break;
                case 4:
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    continua = false; // Encerra o loop
                    continue; // Salta para a verificação final sem perguntar se quer continuar
            }

            // Condição para voltar ao início do menu ou para sair do programa
            System.out.printf("\n%s, deseja efectuar mais alguma operação?%n", ginasio.getUtilizadorActual().getNome());
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");
            int resposta = leOpcao(2);

            if (resposta == 2) {
                ginasio.logout();
                continua = false;
                System.out.println("Obrigado por utilizar os nossos serviços :)");
            }

            if (continua) {
                GestaoGinasio.clearScreen();
            }
        }
    }

    // Mét0do de Menu de Gestão de Conta do Aluno
    protected void menuAlunoGestaoConta() {
        System.out.println(" == GESTÃO DE CONTA == ");
        System.out.println();
        System.out.println("1. Alterar Password");
        System.out.println("2. Alterar Subscrição");
        System.out.println("3. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(3);

        switch (opcao) {
            case 1 -> {
                GestaoGinasio.clearScreen();
                alterarPassword();
            }
            case 2 -> {
                GestaoGinasio.clearScreen();
                alterarSubscricao();
            }
            case 3 -> {
                System.out.println("A voltar atrás...");
                GestaoGinasio.clearScreen();
                menuAluno();
            }
        }
    }

    // Mét0do para alterar a própria subscrição do aluno
    protected void alterarSubscricao() {
        System.out.println(getNome() + ", a sua subscrição atual é: " + getSubscricao().getNome() + ".");
        System.out.println();
        System.out.println("Tem a certeza que deseja alterar a sua subscrição atual?");
        System.out.println("1. Sim");
        System.out.println("2. Não");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        if (opcao == 2) {
            menuAluno();
            return; // Evita a execução do código seguinte
        }

        ArrayList<Subscricao> subs = Ginasio.getInstance().getSubs();
        int opcao2 = 0;
        Subscricao escolha;

        do {
            System.out.println();
            System.out.println("Os tipos de subscrições disponíveis são:");
            for (int i = 0; i < subs.size(); i++) {
                System.out.println((i + 1) + ". " + subs.get(i).getNome() + " | Limite de aulas: "
                        + subs.get(i).getLimiteAulas() + " | Custo Mensal: " + subs.get(i).getCustoMensal()
                        + "€");
            }
            System.out.println();
            System.out.print("Escolha uma opção: ");
            opcao2 = leOpcao(subs.size());

            escolha = subs.get(opcao2 - 1); // Porque os índices começam em 0

            if (escolha.getNome().equals(getSubscricao().getNome())) {
                System.out.println("A subscrição escolhida é igual à sua subscrição atual.");
                System.out.println("Se deseja mudar o tipo de subscrição, escolha uma das outras opções providenciadas.");
            }
        } while (escolha.getNome().equals(getSubscricao().getNome())); // Continua enquanto a escolha for igual à atual

        // Atualize a subscrição do aluno aqui
        this.subscricao = escolha;
        System.out.println();
        System.out.println("Subscrição alterada com sucesso para: " + escolha.getNome() + ".");
    }

    // Mét0do de Menu de Gestão de Aulas do Aluno
    protected void menuAlunoGestaoAulas() {
        System.out.println(" == GESTÃO DE AULAS == ");
        System.out.println();
        System.out.println("1. Agendar sessões de Aulas");
        System.out.println("2. Visualizar Aulas em que está inscrito");
        System.out.println("3. Consulta Geral de Aulas");
        System.out.println("4. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(4);

        switch (opcao) {
            case 1 -> {
                GestaoGinasio.clearScreen();
                agendarSessaoAula();
            }
            case 2 -> {
                GestaoGinasio.clearScreen();
                gerirInscricoesAula();
                verificarAulasInscritas();
            }
            case 3 -> {
                GestaoGinasio.clearScreen();
                System.out.println("Consulta Geral de Aulas");
                System.out.println();
                consultaGeralAulas();
                System.out.println(); // Met0do que lista todas as aulas no sistema (Ponderar se mostra a disponibilidade de vagas à frente)
                System.out.println(); // (Implementar?) Questionar se deseja inscrever em alguma aula livre
            }
            case 4 -> {
                System.out.println("A voltar atrás...");
                GestaoGinasio.clearScreen();
                menuAluno();
            }
        }
    }

    // Mét0do para agendar sessões de aula
    protected void agendarSessaoAula() {
        System.out.println("== Agendar Sessões de Aulas ==");
        System.out.println();
        System.out.println("== Aulas disponíveis ==");
        System.out.println();
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            if ((aula.getLimiteParticipantes() - aula.getAlunosInscritos().size()) > 0) {
                System.out.println(aula.aulaDetalhes());
                System.out.println();
            }
        }
        System.out.println();
        System.out.println("Deseja inscrever-se em alguma destas aulas?");
        System.out.println("1. Sim");
        System.out.println("2. Não");
        System.out.print("Escolha uma opção: ");

        int opcao2 = leOpcao(2);

        if (opcao2 == 2) {
            menuAluno();
            return;
        }

        System.out.println();
        System.out.print("Indique o ID da aula a que se gostaria de inscrever: ");
        VerificadorInputs verificador = new VerificadorInputs();
        String ID = verificador.verificaInputString();

        // Verificação de ID de aula fornecido existe e se está disponível para inscrição
        boolean aulaEncontrada = false;
        Aula aulaSelecionada = null;
        for (Aula aula : aulas) {
            if (aula.getIDAula().equals(ID)) {
                if ((aula.getLimiteParticipantes() - aula.getAlunosInscritos().size()) > 0) {
                    aulaEncontrada = true;
                    aulaSelecionada = aula;
                    break;
                } else {
                    System.out.println("Aula cheia. Por favor, escolha outra aula!");
                    break; // Interrompe o loop pois encontrou a aula mas ela está cheia
                }
            }
        }

        // Caso não encontre o ID da aula fornecido
        if (!aulaEncontrada && aulaSelecionada == null) {
            System.out.println("ID de aula não encontrado. Por favor, escolha outra aula!");
        }

        // Caso encontre o ID da aula fornecido
        if (aulaEncontrada) {
            System.out.println("Aula escolhida");
            System.out.println(aulaSelecionada.aulaDetalhes());
            System.out.println();
            System.out.println("Confirma que pretende inscrever-se nesta aula de " + aulaSelecionada.getTipoAula().getNomeAula() + "?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");

            int opcao3 = leOpcao(2);

            if (opcao3 == 2) {
                menuAluno();
                return;
            }

            // Mét0do para proceder à inscrição numa aula
            inscricaoAula(aulaSelecionada);
        }
    }

    // Mét0do para inscrição em aulas
    protected void inscricaoAula(Aula aula) {
        boolean subscricaoValida = verificarSubscricao(aula);
        boolean inscricaoValida = verificadorInscricao(aula);

        if (subscricaoValida && inscricaoValida) {
            adicionarAula(aula);  // Adiciona a aula à lista de aulas inscritas do aluno
            aula.inscreverAluno(this);  // Inscreve o aluno na lista de alunos inscritos da aula
            System.out.println("Inscrição realizada com sucesso na aula: " + aula.getIDAula() +
                    " | " + aula.getTipoAula().getNomeAula() + ".");
        } else {
            if (!subscricaoValida) {
                System.out.println("Inscrição falhou devido a uma subscrição inválida.");
            }
            if (!inscricaoValida) {
                System.out.println("Inscrição falhou devido a uma incompatibilidade de horário.");
            }
        }
    }

    // Mét0do que verifica o tipo de subscrição do aluno
    public boolean verificarSubscricao(Aula aula) {
        Subscricao subscricaoDoAluno = this.getSubscricao();
        System.out.println("Subscrição do aluno: " + subscricaoDoAluno.getNome());
        LocalTime horaInicioAula = aula.getHorario().getHoraInicio();
        LocalTime horaFimAula = aula.getHorario().getHoraFim();
        DayOfWeek diaAula = aula.getHorario().getDiaSemana();
        LocalDate hoje = LocalDate.now();
        LocalDate dataAula = converterDayOfWeekParaLocalDate(diaAula, hoje);

        if (subscricaoDoAluno != null) {
            // Livre-Trânsito
            if ("Livre Trânsito".equals(subscricaoDoAluno.getNome())) {
                System.out.println("Livre-Trânsito");
                return true;
            }

            // Off-Peak
            if ("Off-Peak".equals(subscricaoDoAluno.getNome())) {
                if (!horaPonta(horaInicioAula, horaFimAula)) {
                    return true;
                } else {
                    System.out.println("Não pode inscrever-se em aulas no horário de pico (17h às 20h).");
                    return false;
                }
            }

            // Regular
            if ("Regular".equals(subscricaoDoAluno.getNome())) {
                if (contarAulasInscritasNaSemana(dataAula) < 2) {
                    return true;
                } else {
                    System.out.println("Já atingiu o limite de duas aulas nesta semana.");
                    return false;
                }
            }
        } else {
            System.out.println("Subscrição do aluno é nula.");
        }

        System.out.println("Não estou a comparar a subscrição");
        return false;
    }

    // Mét0do para verificar se a aula está ou não em período de hora de ponta
    private boolean horaPonta(LocalTime inicio, LocalTime fim) {
        LocalTime pontaInicio = LocalTime.of(17, 0);
        LocalTime pontaFim = LocalTime.of(20, 0);
        return !inicio.isBefore(pontaInicio) && !fim.isAfter(pontaFim);
    }

    // Mét0do para contar numero de aulas inscritas por semana
    private int contarAulasInscritasNaSemana(LocalDate dataReferencia) {
        LocalDate inicioDaSemana = dataReferencia.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate fimDaSemana = dataReferencia.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        long longretornado = this.aulasInscritas.stream()
                .filter(aula -> {
                    DayOfWeek diaAula = aula.getHorario().getDiaSemana();
                    LocalDate dataDaAula = converterDayOfWeekParaLocalDate(diaAula, dataReferencia);
                    return !dataDaAula.isBefore(inicioDaSemana) && !dataDaAula.isAfter(fimDaSemana);
                })
                .count();
        //Mét0do de retorno mais robusto, sem recurso a object type casting
        return new BigDecimal(longretornado).intValueExact();
    }

    // Mét0do que converte objecto DayOfWeek para LocalDate
    private LocalDate converterDayOfWeekParaLocalDate(DayOfWeek dia, LocalDate referencia) {
        LocalDate inicioDaSemana = referencia.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        return inicioDaSemana.plusDays(dia.getValue() - DayOfWeek.MONDAY.getValue());
    }

    // Mét0do para verificar se é possível a inscrição na aula com base no conflito de horários
    public boolean verificadorInscricao(Aula novaAula) {
        // Verifica se o aluno já está inscrito nalguma aula que gere conflitos de horário
        for (Aula aulaInscrita : this.aulasInscritas) {
            if (aulaInscrita.getHorario().conflitoHorarios(novaAula.getHorario())) {
                System.out.println("Não é possível se inscrever na aula: " + novaAula.getTipoAula().getNomeAula() +
                        " devido a um conflito de horário com a aula: " + aulaInscrita.getTipoAula().getNomeAula());
                return false; // Há um conflito de horário
            }
        }
        return true;
    }

    // Mét0do para retornar as aulas que o aluno está inscrito
    public Set<Aula> getAulasInscritas() {
        return this.aulasInscritas;
    }

    // Mét0do para adicionar uma aula à lista de aulas a que um aluno está inscrito
    public void adicionarAula(Aula aula) {
        this.aulasInscritas.add(aula); // Adiciona a aula ao conjunto de aulas inscritas
    }

    // Mét0do para gerir as inscrições numa aula
    // Mostra as aulas inscritas do aluno e caso nao esteja inscrito a nenhuma permite a inscrição
    public void gerirInscricoesAula() {
        System.out.println("Aulas em que está inscrito");
        System.out.println();

        if (getAulasInscritas().isEmpty()) {
            System.out.println("Ainda não está inscrito em nenhuma aula!");
            System.out.println("Está uma boa hora para se inscrever :)");
            System.out.println();
            System.out.println("Deseja inscrever-se numa aula?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(2);

            if (opcao == 1) {
                agendarSessaoAula();
            } else {
                System.out.println("A voltar ao menu principal...");
                menuAluno();
            }
        } else {
            verificarAulasInscritas();
            System.out.println();
        }
    }

    // Mét0do caso o aluno esteja inscrito a uma ou mais aula e queira proceder ao seu cancelamento
    public void verificarAulasInscritas() {
        if (!getAulasInscritas().isEmpty()) {
            // Exibir detalhes das aulas inscritas
            getAulasInscritas().forEach(aula -> System.out.println(aula.aulaDetalhes()));

            // Perguntar se deseja cancelar alguma aula
            System.out.println();
            System.out.println("Deseja cancelar alguma das aulas a que está inscrito(a)?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(2);

            if (opcao == 1) {
                // Selecionar a aula para cancelar a inscrição
                System.out.println();
                System.out.print("Indique o ID da aula de que deseja cancelar a inscrição: ");
                VerificadorInputs verificador = new VerificadorInputs();
                String ID = verificador.verificaInputString();

                Aula aulaSelecionada = null;
                for (Aula aula : getAulasInscritas()) {
                    if (aula.getIDAula().equals(ID)) {
                        aulaSelecionada = aula;
                        break;
                    }
                }

                if (aulaSelecionada != null) {
                    removerInscricaoAula(aulaSelecionada);
                } else {
                    System.out.println("ID de aula não encontrado. Por favor, escolha outra aula!");
                }
            } else {
                System.out.println("Não foi feita nenhuma ação de cancelamento.");
            }
        } else {
            System.out.println("De momento não está inscrito em nenhuma aula.");
        }
    }

    // Mét0do que remove as aulas dos arraylists de aulas inscritas (Aluno) e alunos inscritos(Aula)
    protected void removerInscricaoAula(Aula aula) {
        System.out.println("Aula escolhida");
        System.out.println(aula.aulaDetalhes());
        System.out.println();
        System.out.println("Confirma que pretende cancelar a inscrição na aula de " + aula.getTipoAula().getNomeAula() +
                " com o ID " + aula.getIDAula() + "?");
        System.out.println("1. Sim");
        System.out.println("2. Não");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        if (opcao == 2) {
            menuAluno();
            return;
        }

        // Mét0do para proceder ao cancelamento de inscrição numa aula
        this.aulasInscritas.remove(aula);
        aula.removerAluno(this);
        System.out.println();
        System.out.println("Inscrição na aula de " + aula.getTipoAula().getNomeAula() + " cancelada com sucesso!");
    }

    // Mét0do que cria um objeto JSON para um novo aluno, caso o utilizador atual seja rececionista
    public static JSONObject criarAluno(String username, String password, String nome, int NIF) {
        if (!Objects.equals(Ginasio.getInstance().getUtilizadorActual().getTipo(), "recepcionista")) {
            throw new RuntimeException("Querias batatinhas com enguias! :)");
        } else {
            return new JSONObject(Map.of(
                    "username", username,
                    "password", password,
                    "tipo", "aluno",
                    "nome", nome,
                    "NIF", NIF
            ));
        }
    }

    // Mét0do que converte os dados do utilizador para um objeto JSON, incluindo a subscrição associada
    public JSONObject toJSONObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", this.getId());
        jsonObject.put("username", this.getUsername());
        jsonObject.put("password", this.getPassword());
        jsonObject.put("nome", this.getNome());
        jsonObject.put("tipo", this.getTipo());
        jsonObject.put("NIF", this.getNIF());
        jsonObject.put("subscricao", this.getSubscricao().toJSONObject());
        return jsonObject;
    }
}