package com.ginasio;

//TODO
// Lombok

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.time.LocalDate;
import java.util.*;

public class Aluno extends Utilizador {
    // Setter para a Subscricao, permite alterar a subscrição do aluno
    // Getter para a Subscricao
    @Setter
    @Getter
    private Subscricao subscricao;

    // Armazena aulas disponíveis
    @Getter
    private List<Aula> aulas = new ArrayList<>();

    // Armazena data de inscrição do aluno
    @Getter
    protected LocalDate dataInscricao;

    // Armazena histórico de pagamentos do aluno
    private List<Pagamento> historicoPagamentos; // Histórico de pagamentos

    public Aluno(JSONObject jsonObject, Subscricao subscricao, LocalDate dataInscricao) {
        super(jsonObject);
        this.subscricao = subscricao;
        this.dataInscricao = dataInscricao;
        this.historicoPagamentos = new ArrayList<>(); // Inicializa a lista de pagamentos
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
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoFinanceira();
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
        int opcao2;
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
        System.out.println("O que deseja fazer?");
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
                agendar();
            }
            case 2 -> {
                GestaoGinasio.clearScreen();
                gerirInscricoesAula();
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
    /*protected void agendarSessaoAula() {*/

    // Mét0do para gerir as inscrições numa aula
    // Mostra as aulas inscritas do aluno e caso nao esteja inscrito a nenhuma permite a inscrição
    public void gerirInscricoesAula() {
        System.out.println("Aulas em que está inscrito");
        System.out.println("Total de aulas inscritas: " + getAulas().size());
        System.out.println();

        if (getAulas().isEmpty()) {
            System.out.println("Ainda não está inscrito em nenhuma aula!");
            System.out.println("Está uma boa hora para se inscrever :)");
            System.out.println();
            System.out.println("Deseja inscrever-se numa aula?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(2);

            if (opcao == 1) {
                agendar();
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
        if (!getAulas().isEmpty()) {
            // Exibir detalhes das aulas inscritas
            getAulas().forEach(aula -> System.out.println(aula.aulaDetalhes()));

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
                for (Aula aula : getAulas()) {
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

    // Mét0do para adicionar uma aula à lista de aulas a que um aluno está inscrito
    protected void adicionarAula(Aula aula) {
        getAulas().add(aula); // Adiciona a aula ao conjunto de aulas inscritas
    }

    // Mét0do que remove as aulas dos arraylists de aulas inscritas (Aluno) e alunos inscritos(Aula)
    protected void removerInscricaoAula(Aula aula) {
        System.out.println("Aula escolhida");
        System.out.println(aula.aulaDetalhes());
        System.out.println();
        System.out.println("Confirma que pretende cancelar a inscrição na aula de " + aula.getTipoAula().getNome() +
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
        this.aulas.remove(aula);
        aula.removerAluno(this);
        System.out.println();
        System.out.println("Inscrição na aula de " + aula.getTipoAula().getNome() + " cancelada com sucesso!");
    }

    // Mét0do menu de gestão financeira
    protected void menuAlunoGestaoFinanceira() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Efectuar pagamentos");
        System.out.println("2. Consultar histórico de pagamentos");
        System.out.println("3. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(3);

        switch (opcao) {
            case 1 -> {
                GestaoGinasio.clearScreen();
                registarPagamento();
            }
            case 2 -> {}
            case 3 -> {
                GestaoGinasio.clearScreen();
                menuAluno();
            }
        }
    }

    // Mét0do para registar um pagamento (sem validação)
    public void registarPagamento() {
        double valorPago = this.subscricao.getCustoMensal(); // Obtém o custo mensal da subscrição
        Pagamento pagamento = new Pagamento(LocalDate.now(), valorPago); // Cria um novo pagamento
        historicoPagamentos.add(pagamento); // Adiciona ao histórico
        pagamento.validarPagamento(); // Marca o pagamento como validado
        System.out.println("Pagamento de " + valorPago + " registado com sucesso!");
    }

    public List<Pagamento> getHistoricoPagamentos() {
        return historicoPagamentos;
    }

    // Mét0do para consultar o histórico de pagamentos
    public void consultarHistoricoPagamentos() {
        System.out.println("Histórico de Pagamentos:");
        for (Pagamento pagamento : historicoPagamentos) {
            System.out.println("Data: " + pagamento.getDataPagamento() + ", Valor: " + pagamento.getValor() + ", Validado: " + pagamento.valido());
        }
    }

    // Mét0do que cria um objeto JSON para um novo aluno, caso o utilizador atual seja rececionista

    public static JSONObject criarAluno(String username, String password, String nome, int NIF) {
        if (!Objects.equals(Ginasio.getInstance().getUtilizadorActual().getTipo(), "recepcionista")) {
            throw new RuntimeException("Querias batatinhas com enguias! :)"); //TODO É PARA FICAR?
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

        // Converte LocalDate para String no formato ISO-8601
        LocalDate dataInscricao = this.getDataInscricao();
        if (dataInscricao != null) {
            jsonObject.put("dataInscricao", dataInscricao.toString()); // Formato: "YYYY-MM-DD"
        } else {
            jsonObject.put("dataInscricao", JSONObject.NULL); // Ou pode omitir a chave
        }

        return jsonObject;
    }
}