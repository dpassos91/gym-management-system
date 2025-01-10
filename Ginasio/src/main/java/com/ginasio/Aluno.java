package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.IntStream;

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

    // Armazena histórico de pagamentos do aluno (quando pagamentos são validados pelo Recepcionista)
    private List<Pagamento> historicoPagamentos = new ArrayList<>();

    // Armazena as solicitações de pagamento do aluno
    private List<Pagamento> pagamentosSolicitados = new ArrayList<>();

    public Aluno(JSONObject jsonObject, Subscricao subscricao, LocalDate dataInscricao) {
        super(jsonObject);
        this.subscricao = subscricao;
        this.dataInscricao = dataInscricao;
        this.historicoPagamentos = new ArrayList<>();
    }

    // Mét0do para consulta Geral de Aulas do ponto de vista do Aluno
    @Override
    public void consultaGeralAulas() {
        GestaoGinasio.clearScreen();
        System.out.println("CONSULTA GERAL DE AULAS\n");
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.aulaDetalhes());
            System.out.println();
        }
    }

    // Mét0do abstracto para retorno de salário (no caso de aluno é 0)
    @Override
    protected double getSalarioBase() {
        return 0;
    }

    // Mét0do de Menu de Aluno
    public void menuAluno() {
        Menu menuPrincipal = new Menu("Menu Principal");

        // Adiciona submenus ao menu principal
        menuPrincipal.adicionarSubmenu("Gestão de Conta", menuAlunoGestaoConta());
        menuPrincipal.adicionarSubmenu("Gestão de Aulas", menuAlunoGestaoAulas());
        menuPrincipal.adicionarSubmenu("Gestão Financeira", menuAlunoGestaoFinanceira());

        // Executa o menu principal
        menuPrincipal.executar();
    }
        /*GestaoGinasio ginasio = Ginasio.getInstance();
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
                case 1 -> {
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoConta();
                }
                case 2 -> {
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoAulas();
                }
                case 3 -> {
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoFinanceira();
                }
                case 4 -> {
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    continua = false; // Encerra o loop
                    continue; // Salta para a verificação final sem perguntar se quer continuar
                }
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
    }*/

    private Menu menuAlunoGestaoConta() {
        Menu menuGestaoConta = new Menu("Gestão de Conta");

        // Adiciona submenus ao menu principal
        menuGestaoConta.adicionarOpcao("Alterar Password", this::alterarPassword);
        menuGestaoConta.adicionarOpcao("Alterar Subscrição", this::alterarSubscricao);
        return menuGestaoConta;
    }

    //TODO
    // Não está a gravar
    // Mét0do para alterar a própria subscrição do aluno
    private void alterarSubscricao() {
        GestaoGinasio.clearScreen();
        System.out.println("ALTERAR SUBSCRIÇÃO\n");
        System.out.println(getNome() + ", a sua subscrição atual é: " + getSubscricao().getNome() + ".");
        ArrayList<Subscricao> subs = Ginasio.getInstance().getSubs();

        Subscricao escolha;
        do {
            System.out.println();
            System.out.println("Os tipos de subscrições disponíveis são:");
            IntStream.range(0, subs.size()).forEach(i -> {
                Subscricao sub = subs.get(i);
                System.out.printf("%d. %s | Limitações: %s | Custo Mensal: %.2f€%n",
                        i + 1, sub.getNome(), sub.getDescricaoLimiteAulas(), sub.getCustoMensal());
            });

            System.out.println();
            System.out.print("Escolha uma opção: ");
            int opcao2 = leOpcao(subs.size());

            escolha = subs.get(opcao2 - 1);

            if (escolha.getNome().equals(getSubscricao().getNome())) {
                System.out.println("A subscrição escolhida é igual à sua subscrição atual.");
                System.out.println("Se deseja mudar o tipo de subscrição, escolha uma das outras opções providenciadas.");
            }
        } while (escolha.getNome().equals(getSubscricao().getNome()));

        // Atualiza a subscrição do aluno aqui
        this.subscricao = escolha;
        System.out.println();
        System.out.println("Subscrição alterada com sucesso para: " + escolha.getNome() + ".");
    }

    /*protected void alterarSubscricao() {
        System.out.println(getNome() + ", a sua subscrição atual é: " + getSubscricao().getNome() + ".");
        System.out.println();
        System.out.println("Tem a certeza que deseja alterar a sua subscrição atual?");
        System.out.println("1. Sim");
        System.out.println("2. Não");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        if (opcao == 2) {
            menuAluno();
            return;
        }

        ArrayList<Subscricao> subs = Ginasio.getInstance().getSubs();
        int opcao2;
        Subscricao escolha;

        do {
            System.out.println();
            System.out.println("Os tipos de subscrições disponíveis são:");
            for (int i = 0; i < subs.size(); i++) {
                System.out.println((i + 1) + ". " + subs.get(i).getNome() + " | Limitações: "
                        + subs.get(i).getDescricaoLimiteAulas() + " | Custo Mensal: "
                        + subs.get(i).getCustoMensal() + "€");
            }
            System.out.println();
            System.out.print("Escolha uma opção: ");
            opcao2 = leOpcao(subs.size());

            escolha = subs.get(opcao2 - 1);

            if (escolha.getNome().equals(getSubscricao().getNome())) {
                System.out.println("A subscrição escolhida é igual à sua subscrição atual.");
                System.out.println("Se deseja mudar o tipo de subscrição, escolha uma das outras opções providenciadas.");
            }
        } while (escolha.getNome().equals(getSubscricao().getNome())); // Continua enquanto a escolha for igual à actual

        // Atualiza a subscrição do aluno aqui
        this.subscricao = escolha;
        System.out.println();
        System.out.println("Subscrição alterada com sucesso para: " + escolha.getNome() + ".");
    }*/

        /*// Mét0do de Menu de Gestão de Aulas do Aluno
        protected void menuAlunoGestaoAulas () {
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
                }
                case 4 -> {
                    System.out.println("A voltar atrás...");
                    GestaoGinasio.clearScreen();
                    menuAluno();
                }
            }
        }*/

    private Menu menuAlunoGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão de Aulas");

        // Adiciona submenus ao menu principal
        menuGestaoAulas.adicionarOpcao("Agendar Aulas", this::agendar);
        menuGestaoAulas.adicionarOpcao("Visualizar inscrições em Aulas", this::gerirInscricoesAula);
        menuGestaoAulas.adicionarOpcao("Consulta Geral de Aulas", this::consultaGeralAulas);

        return menuGestaoAulas;
    }

    // Mét0do para gerir as inscrições numa aula
    // Mostra as aulas inscritas do aluno e caso nao esteja inscrito a nenhuma permite a inscrição
    public void gerirInscricoesAula() {
        GestaoGinasio.clearScreen();
        System.out.println("INSCRIÇÕES\n");
        System.out.print("Total de aulas inscritas: " + getAulas().size());
        System.out.println();

        if (getAulas().isEmpty()) {
            System.out.println("Ainda não está inscrito em nenhuma aula!");
            System.out.println("Está uma boa hora para se inscrever :)");
            System.out.println();
            /*System.out.println("Deseja inscrever-se numa aula?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.println();
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(2);

            if (opcao == 1) {
                agendar();
            } else {
                System.out.println("A voltar ao menu principal...");
                menuAluno();
            }*/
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

            System.out.println();
            System.out.println("Deseja cancelar alguma inscrição?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.println();
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(2);

            if (opcao == 1) {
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
        System.out.println("Inscrição na aula de " + aula.getTipoAula().getNome() + aula.getIDAula() + " cancelada com sucesso!");
    }

    // Mét0do menu de gestão financeira
        /*protected void menuAlunoGestaoFinanceira () {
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
                    solicitarPagamento();
                }
                case 2 -> {
                }
                case 3 -> {
                    GestaoGinasio.clearScreen();
                    menuAluno();
                }
            }
        }*/

    private Menu menuAlunoGestaoFinanceira() {
        Menu menuGestaoFinanceira = new Menu("Gestão Financeira");

        // Adiciona submenus ao menu principal
        menuGestaoFinanceira.adicionarOpcao("Efectuar Pagamentos", this::solicitarPagamento);
        menuGestaoFinanceira.adicionarOpcao("Histórico de Pagamentos", this::consultarHistoricoPagamentos);
        return menuGestaoFinanceira;
    }

    // Mét0do para solicitar pagamento
    public void solicitarPagamento() {
        GestaoGinasio.clearScreen();
        System.out.println("PAGAMENTOS\n");
        Pagamento novoPagamento = new Pagamento(LocalDate.now(), this.getSubscricao().getCustoMensal());
        pagamentosSolicitados.add(novoPagamento);
        System.out.println("Solicitação de pagamento registada: " + novoPagamento);
        System.out.println("Aguarda validação dos serviços de Gestão Financeira");
    }

    // Mét0do que retorna uma nova lista contendo todos os pagamentos solicitados
    public List<Pagamento> getPagamentosSolicitados() {
        return new ArrayList<>(pagamentosSolicitados);
    }

    // Mét0do que adiciona um pagamento ao histórico de pagamentos
    public void adicionarHistorico(Pagamento pagamento) {
        historicoPagamentos.add(pagamento);
    }

    // Mét0do que retorna uma nova lista contendo todos os pagamentos validados
    public List<Pagamento> getHistoricoPagamentos() {
        return new ArrayList<>(historicoPagamentos);
    }

    // Mét0do para consultar o histórico de pagamentos
    public void consultarHistoricoPagamentos() {
        GestaoGinasio.clearScreen();
        System.out.println("HISTÓRICO DE PAGAMENTOS:\n");
        for (Pagamento pagamento : historicoPagamentos) {
            System.out.println("Data: " + pagamento.getDataPagamento() + ", Valor: " + pagamento.getValor() + ", Validado: " + pagamento.isValido());
        }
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

        // Converte LocalDate para String no formato ISO-8601
        LocalDate dataInscricao = this.getDataInscricao();
        if (dataInscricao != null) {
            jsonObject.put("dataInscricao", dataInscricao.toString()); // Formato: "YYYY-MM-DD"
        } else {
            jsonObject.put("dataInscricao", JSONObject.NULL); // Ou pode omitir a chave
        }

        // Adiciona os pagamentos solicitados ao JSON
        JSONArray pagamentosSolicitadosArray = new JSONArray();
        for (Pagamento pagamento : pagamentosSolicitados) {
            JSONObject pagamentoJson = new JSONObject();
            pagamentoJson.put("dataPagamento", pagamento.getDataPagamento().toString());
            pagamentoJson.put("valor", pagamento.getValor());
            pagamentoJson.put("valido", pagamento.isValido()); // Adiciona o estado de validação
            pagamentosSolicitadosArray.put(pagamentoJson);
        }
        jsonObject.put("pagamentosSolicitados", pagamentosSolicitadosArray);

        // Adiciona o histórico de pagamentos ao JSON
        JSONArray historicoPagamentosArray = new JSONArray();
        for (Pagamento pagamento : historicoPagamentos) {
            JSONObject pagamentoJson = new JSONObject();
            pagamentoJson.put("dataPagamento", pagamento.getDataPagamento().toString());
            pagamentoJson.put("valor", pagamento.getValor());
            pagamentoJson.put("valido", pagamento.isValido()); // Adiciona o estado de validação
            historicoPagamentosArray.put(pagamentoJson);
        }
        jsonObject.put("historicoPagamentos", historicoPagamentosArray);

        return jsonObject;
    }

}