package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.IntStream;

/**
 * <p><b>Representa um aluno no sistema de gestão de um ginásio.</b></p>
 *
 * <p>A classe <code>Aluno</code> encapsula informações relacionadas com o aluno, incluindo:</p>
 * <ul>
 *   <li>A subscrição</li>
 *   <li>Aulas inscritas</li>
 *   <li>Data de inscrição</li>
 *   <li>Histórico de pagamentos</li>
 *   <li>Pagamentos pendentes</li>
 *   <li>Saldo em dívida</li>
 * </ul>
 *
 * <p>Além disso, oferece métodos para interagir e gerir as diferentes funcionalidades
 * disponíveis para os alunos.</p>
 */
public class Aluno extends Utilizador {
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

    // Armazena saldo em dívida
    @Getter
    @Setter
    private double saldoDivida;

    /**
     * <p><b>Construtor para criar uma instância de <code>Aluno</code>.</b></p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>jsonObject</code>: O objeto JSON que contém os dados iniciais para a instância de <code>Aluno</code>.</li>
     *   <li><code>subscricao</code>: A subscrição associada ao <code>Aluno</code>.</li>
     *   <li><code>dataInscricao</code>: A data de inscrição do <code>Aluno</code>.</li>
     *   <li><code>saldoDivida</code>: O saldo da dívida do <code>Aluno</code>.</li>
     * </ul>
     */
    public Aluno(JSONObject jsonObject, Subscricao subscricao, LocalDate dataInscricao, double saldoDivida) {
        super(jsonObject);
        this.subscricao = subscricao;
        this.dataInscricao = dataInscricao;
        this.historicoPagamentos = new ArrayList<>();
        this.saldoDivida = saldoDivida;
    }

    /**
     * <p><b>Apresenta o menu principal para um aluno e permite a navegação</b></p>
     * <p>para vários submenus relacionados com a gestão de conta, gestão de aulas
     * e gestão financeira. Este mét0do funciona como um ponto de entrada para aceder
     * a funcionalidades específicas de um aluno, agrupadas por diferentes categorias.</p>
     *
     * <p>O menu está estruturado com submenus que delegam funcionalidades específicas:</p>
     * <ul>
     *   <li>Gestão de Conta</li>
     *   <li>Gestão de Aulas</li>
     *   <li>Gestão Financeira</li>
     * </ul>
     *
     * <p>Este mét0do cria uma instância do menu principal, associa-lhe os submenus relevantes
     * e executa o menu para interação com o utilizador.</p>
     */
    // MENUS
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

    /**
     * <p><b>Cria e devolve um menu para a gestão da conta do aluno.</b></p>
     *
     * <p>Este menu inclui opções para alterar a palavra-passe da conta e a subscrição.</p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Um objeto <code>Menu</code> configurado com opções para gerir a conta do aluno.</li>
     * </ul>
     */
    // Mét0do de Menu Gestão de Conta do Aluno
    private Menu menuAlunoGestaoConta() {
        Menu menuGestaoConta = new Menu("Gestão de Conta");

        // Adiciona submenus ao menu principal
        menuGestaoConta.adicionarOpcao("Alterar Password", this::alterarPassword);
        menuGestaoConta.adicionarOpcao("Alterar Subscrição", this::alterarSubscricao);
        return menuGestaoConta;
    }

    /**
     * <p><b>Cria e devolve um menu para gerir as aulas do aluno.</b></p>
     *
     * <p>Inclui opções para agendar aulas, visualizar inscrições em aulas
     * e realizar uma consulta geral sobre as aulas.</p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Um objeto <code>Menu</code> para gerir as aulas do aluno com as opções apropriadas.</li>
     * </ul>
     */
    // Mét0do de Menu para Gestão de Aulas do Aluno
    private Menu menuAlunoGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão de Aulas");

        // Adiciona submenus ao menu principal
        menuGestaoAulas.adicionarOpcao("Agendar Aulas", this::agendar);
        menuGestaoAulas.adicionarOpcao("Visualizar inscrições em Aulas", this::gerirInscricoesAula);
        menuGestaoAulas.adicionarOpcao("Consulta Geral de Aulas", this::consultaGeralAulas);

        return menuGestaoAulas;
    }

    /**
     * <p><b>Cria e devolve um menu de gestão financeira para o aluno.</b></p>
     *
     * <p>O menu inclui opções para processar pagamentos e visualizar o histórico de pagamentos.</p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Uma instância do objeto <code>Menu</code> configurada com opções de gestão financeira.</li>
     * </ul>
     */
    // Mét0do menu de gestão financeira
    private Menu menuAlunoGestaoFinanceira() {
        Menu menuGestaoFinanceira = new Menu("Gestão Financeira");

        // Adiciona submenus ao menu principal
        menuGestaoFinanceira.adicionarOpcao("Efectuar Pagamentos", this::solicitarPagamento);
        menuGestaoFinanceira.adicionarOpcao("Histórico de Pagamentos", this::consultarHistoricoPagamentos);
        return menuGestaoFinanceira;
    }


    // MÉT0DOS
    /**
     * <p><b>Adiciona uma aula à lista de aulas em que o aluno está inscrito.</b></p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>aula</code>: A aula a ser adicionada à lista de aulas.</li>
     * </ul>
     */
    // Mét0do para adicionar uma aula à lista de aulas a que um aluno está inscrito
    protected void adicionarAula(Aula aula) {
        getAulas().add(aula);
    }

    /**
     * <p><b>Adiciona um pagamento ao histórico de pagamentos e, caso o pagamento seja válido,
     * atualiza o saldo da dívida.</b></p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>pagamento</code>: O pagamento que deve ser adicionado ao histórico.</li>
     * </ul>
     */
    // Mét0do que adiciona um pagamento ao histórico de pagamentos
    public void adicionarHistorico(Pagamento pagamento) {
        historicoPagamentos.add(pagamento);

        // Atualiza o saldo de dívida se o pagamento for válido
        if (pagamento.isValido()) {
            saldoDivida -= pagamento.getValor();
        }
    }

    /**
     * <p><b>Permite ao aluno alterar a sua subscrição actual para um tipo de subscrição
     * diferente disponível no ginásio.</b></p>
     *
     * <p>O mét0do exibe a subscrição actual do aluno, lista todos os tipos de subscrição
     * disponíveis e solicita ao aluno que escolha uma nova subscrição. Se a opção escolhida
     * for igual à subscrição actual, o mét0do informa o aluno e pede para selecionar
     * uma opção diferente.</p>
     *
     * <p>Após selecionar um tipo de subscrição válido, a subscrição do aluno é atualizada
     * e uma mensagem de confirmação é exibida.</p>
     *
     * <p><b>Nota:</b> Este mét0do depende de funcionalidades externas, incluindo limpar o ecrã
     * (<code>GestaoGinasio.clearScreen()</code>), recuperar subscrições disponíveis
     * (<code>Ginasio.getInstance().getSubs()</code>), e validar a opção escolhida pelo aluno
     * através do mét0do <code>leOpcao()</code>. Além disso, a lógica assume acesso aos detalhes
     * da subscrição atual do aluno (<code>getSubscricao()</code> e <code>getNome()</code>).</p>
     */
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

    /**
     * <p><b>Realiza uma consulta geral de todas as aulas do ponto de vista do aluno.</b></p>
     *
     * <p>Este mét0do exibe detalhes de todas as aulas disponíveis no ginásio. Ele recupera
     * a lista de aulas a partir da instância do ginásio e itera por cada aula, imprimindo
     * informações detalhadas.</p>
     *
     * <p>O mét0do limpa o ecrã antes de exibir os detalhes das aulas, garantindo uma
     * visualização organizada. Os detalhes de cada aula são obtidos utilizando o mét0do
     * <code>aulaDetalhes</code> do objeto <code>Aula</code>.</p>
     */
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

    /**
     * <p><b>Exibe o histórico de pagamentos na consola.</b></p>
     *
     * <p>O mét0do limpa o ecrã, exibe um cabeçalho que indica que o histórico
     * de pagamentos está a ser exibido e percorre todos os pagamentos
     * contidos na lista do histórico de pagamentos.</p>
     *
     * <p>Para cada pagamento, apresenta:</p>
     * <ul>
     *   <li>A data do pagamento;</li>
     *   <li>O valor do pagamento;</li>
     *   <li>O estado de validação do pagamento.</li>
     * </ul>
     */
    // Mét0do para consultar o histórico de pagamentos
    public void consultarHistoricoPagamentos() {
        GestaoGinasio.clearScreen();
        System.out.println("HISTÓRICO DE PAGAMENTOS:\n");
        for (Pagamento pagamento : historicoPagamentos) {
            System.out.println("Data: " + pagamento.getDataPagamento() + ", Valor: " + pagamento.getValor() + ", Validado: " + pagamento.isValido());
        }
    }

    /**
     * <p><b>Gere as inscrições nas aulas do ginásio.</b></p>
     *
     * <p>Este mét0do exibe o número de aulas em que o utilizador está actualmente inscrito.</p>
     *
     * <p>Se o utilizador não estiver inscrito em nenhuma aula, o mét0do notifica-o
     * e sugere que este é um bom momento para se inscrever numa aula. Caso existam
     * inscrições ativas, o mét0do verifica e mostra detalhes das aulas em que o
     * utilizador está inscrito.</p>
     *
     * <p>O mét0do utiliza funcionalidades como limpar o ecrã e imprimir mensagens
     * amigáveis para orientar o utilizador com base no estado das suas inscrições.</p>
     */
    // Mét0do para gerir as inscrições numa aula
    // Mostra as aulas inscritas do aluno e caso nao esteja inscrito a nenhuma permite a inscriç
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

    /**
     * <p><b>Obtém uma nova lista com todos os pagamentos solicitados.</b></p>
     *
     * <p>Este mét0do retorna uma lista de objetos <code>Pagamento</code> que representam
     * os pagamentos solicitados.</p>
     *
     * <p><b>Retorno:</b></p>
     * <ul>
     *   <li>Uma lista de objetos <code>Pagamento</code> que contém os pagamentos solicitados.</li>
     * </ul>
     */
    // Mét0do que retorna uma nova lista contendo todos os pagamentos solicitados
    public List<Pagamento> getPagamentosSolicitados() {
        return new ArrayList<>(pagamentosSolicitados);
    }

    /**
     * <p><b>Obtém o salário base.</b></p>
     *
     * <p>Este mét0do abstrato retorna o valor do salário base.</p>
     *
     * <p><b>Retorno:</b></p>
     * <ul>
     *   <li>O valor do salário base, que é <code>0</code> no caso de alunos.</li>
     * </ul>
     */
    // Mét0do abstracto para retorno de salário (no caso de aluno é 0)
    @Override
    protected double getSalarioBase() {
        return 0;
    }

    /**
     * <p><b>Remove a inscrição do aluno de aula específica (Aula).</b></p>
     *
     * <p>Este mét0do remove a aula (Aula) da lista de aulas inscritas do aluno e,
     * em simultâneo, remove o aluno da lista de estudantes inscritos dessa aula.</p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>aula</code>: O objeto da classe <code>Aula</code> associado à aula da qual
     *       a inscrição do aluno será removida.</li>
     * </ul>
     */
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

    /**
     * <p><b>Mét0do utilizado para registar uma solicitação de pagamento no sistema.</b></p>
     *
     * <p>Este mét0do cria um novo objeto de pagamento com base na data atual e no custo
     * mensal associado à subscrição do aluno. O pagamento é adicionado à lista de
     * pagamentos solicitados e o saldo de dívida do aluno é atualizado
     * correspondentemente. Também informa o aluno sobre o estado da solicitação,
     * que será validada posteriormente pelos serviços de Gestão Financeira.</p>
     *
     * <p><b>Funcionamento:</b></p>
     * <ul>
     *   <li>Cria um novo objecto da classe <code>Pagamento</code> com a data actual e o valor do custo mensal.</li>
     *   <li>Adiciona este objecto à lista de pagamentos solicitados.</li>
     *   <li>Atualiza o saldo de dívida com o valor do pagamento criado.</li>
     *   <li>Exibe mensagens informativas para o aluno, indicando que o pagamento foi
     *       registado e que a validação está pendente.</li>
     * </ul>
     *
     * <p><b>Mensagens apresentadas ao utilizador:</b></p>
     * <ul>
     *   <li><code>"PAGAMENTOS"</code>: indica o cabeçalho do menu relacionado a pagamentos.</li>
     *   <li><code>"Solicitação de pagamento registada"</code>: confirma o registo do pagamento.</li>
     *   <li><code>"Aguarda validação dos serviços de Gestão Financeira"</code>: informa que o
     *       pagamento ainda será avaliado.</li>
     * </ul>
     */
    // Mét0do para solicitar pagamento
    public void solicitarPagamento() {
        GestaoGinasio.clearScreen();
        System.out.println("PAGAMENTOS\n");
        Pagamento novoPagamento = new Pagamento(LocalDate.now(), this.getSubscricao().getCustoMensal());
        pagamentosSolicitados.add(novoPagamento);

        // Atualiza o saldo de dívida
        saldoDivida += novoPagamento.getValor();

        System.out.println("Solicitação de pagamento registada: " + novoPagamento);
        System.out.println("Aguarda validação dos serviços de Gestão Financeira");
    }

    /**
     * <p><b>Método utilizado para verificar as aulas nas quais o aluno está inscrito
     * e possibilitar o cancelamento de uma inscrição, se desejado.</b></p>
     *
     * <p><b>Funcionamento:</b></p>
     * <ul>
     *   <li>Se o aluno estiver inscrito em aulas, serão exibidos os detalhes das aulas.</li>
     *   <li>O método solicita ao aluno se deseja cancelar alguma inscrição:</li>
     *   <ol>
     *     <li>Caso o aluno escolha cancelar, será solicitado o ID da aula a ser cancelada.</li>
     *     <li>O sistema verifica a existência da aula com o ID fornecido:
     *       <ul>
     *         <li>Se a aula for encontrada, a inscrição será removida.</li>
     *         <li>Caso contrário, será informado que o ID não foi encontrado.</li>
     *       </ul>
     *     </li>
     *     <li>Se o aluno optar por não realizar o cancelamento, nenhuma ação será executada.</li>
     *   </ol>
     *   <li>Caso o aluno não esteja inscrito em nenhuma aula, será exibida uma mensagem informativa.</li>
     * </ul>
     *
     * <p><b>Mensagens exibidas:</b></p>
     * <ul>
     *   <li>Detalhes das aulas inscritas.</li>
     *   <li>Pergunta se deseja cancelar alguma inscrição, com opções "Sim" e "Não".</li>
     *   <li>Solicitação para indicar o ID da aula, caso opte por cancelar.</li>
     *   <li>Mensagem de sucesso ou erro no cancelamento da inscrição.</li>
     *   <li>Mensagem informativa quando nenhuma aula está inscrita.</li>
     * </ul>
     */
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

    /**
     * <p><b>Retorna uma nova lista com todos os pagamentos validados no histórico de pagamentos.</b></p>
     *
     * <p><b>Retorno:</b></p>
     * <ul>
     *   <li>Uma lista de objetos do tipo <code>Pagamento</code>, contendo os pagamentos que foram validados.</li>
     * </ul>
     */
    // Mét0do que retorna uma nova lista contendo todos os pagamentos validados
    public List<Pagamento> getHistoricoPagamentos() {
        return new ArrayList<>(historicoPagamentos);
    }

    /**
     * <p><b>Mét0do para solicitar pagamento.</b></p>
     *
     * <p>Este mét0do regista uma nova solicitação de pagamento no sistema, atualiza o saldo
     * de dívida e informa o utilizador sobre o estado da solicitação.</p>
     *
     * <p><b>Funcionamento:</b></p>
     * <ul>
     *   <li>Cria um novo objeto <code>Pagamento</code> com a data actual e o custo mensal associado à subscrição.</li>
     *   <li>Adiciona o novo pagamento à lista de pagamentos solicitados.</li>
     *   <li>Actualiza o saldo de dívida do utilizador com o valor do pagamento solicitado.</li>
     *   <li>Informa o utilizador que a solicitação foi registada e que aguarda validação pelos serviços de Gestão Financeira.</li>
     * </ul>
     *
     * <p><b>Mensagens</b> apresentadas ao utilizador durante a execução:</p>
     * <ul>
     *   <li>"PAGAMENTOS" - usado como cabeçalho do menu de pagamentos.</li>
     *   <li>"Solicitação de pagamento registada" - indica que o pedido foi registado com sucesso.</li>
     *   <li>"Aguarda validação dos serviços de Gestão Financeira" - informa o estado do pedido.</li>
     * </ul>
     */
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


    /**
     * <p><b>Converte o objecto actual e os seus atributos num ficheiro JSON.</b></p>
     *
     * <p>Este mét0do gera uma representação do objecto atual no formato <code>JSONObject</code>,
     * incluindo detalhes como informações do utilizador, dados da subscrição,
     * informações financeiras e histórico de pagamentos.</p>
     *
     * <p><b>Retorno:</b></p>
     * <ul>
     *   <li>Um objecto <code>JSONObject</code> que contém a representação da instância,
     *       incluindo os detalhes mencionados.</li>
     * </ul>
     */
    // Mét0do que gera uma representação JSON do objecto actual com os seus detalhes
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
            jsonObject.put("dataInscricao", JSONObject.NULL);
        }

        // Adiciona o saldo em dívida ao JSON
        jsonObject.put("saldoDivida", this.saldoDivida); // Inclui o saldo em dívida

        // Adiciona os pagamentos solicitados ao JSON
        JSONArray pagamentosSolicitadosArray = new JSONArray();
        for (Pagamento pagamento : pagamentosSolicitados) {
            JSONObject pagamentoJson = new JSONObject();
            pagamentoJson.put("dataSolicitação", pagamento.getDataPagamento().toString());
            pagamentoJson.put("valor", pagamento.getValor());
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

    // Mét0do para calcular o saldo em dívida
    private double calcularSaldoDivida() {
        LocalDate dataAtual = LocalDate.now(); // Data atual
        long mesesDesdeInscricao = ChronoUnit.MONTHS.between(dataInscricao, dataAtual); // Meses desde a inscrição
        double custoMensal = this.getSubscricao().getCustoMensal(); // Custo mensal da subscrição

        return mesesDesdeInscricao * custoMensal; // Saldo em dívida
    }
}