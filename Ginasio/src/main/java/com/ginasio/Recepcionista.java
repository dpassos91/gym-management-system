package com.ginasio;

import lombok.Getter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.regex.Pattern;

import static com.ginasio.GestaoGinasio.logger;
/**
 * Classe Rececionista.<br><br>
 *
 * Representa um rececionista num sistema de gestão de ginásio.<br>
 * Esta classe encapsula funcionalidades específicas de um rececionista,
 * como consulta de aulas, gestão de utilizadores, gestão financeira e exibição de estatísticas.<br>
 *
 * A classe fornece menus organizados e funcionalidades para permitir
 * que o rececionista desempenhe as suas tarefas no sistema de forma eficiente.<br>
 */
// TODO IMPLEMENTAR LOGGING NO PROGRAMA TODO
public class Recepcionista extends Utilizador {
    @Getter
    double salarioBase;

    /**
     * Constrói um novo objeto Recepcionista com o objeto JSON fornecido.
     * Este construtor inicializa o salário base do recepcionista com o valor padrão de 1900.
     *
     * @param jsonObject o objeto JSON que contém as propriedades do recepcionista.
     * Deve incluir campos como username, password, tipo, nome, NIF e, opcionalmente, um ID.
     */
    public Recepcionista(JSONObject jsonObject) {
        super(jsonObject);
        this.salarioBase = 1900d;
    }

    /**
     * Met0do para realizar uma consulta geral de todas as aulas disponíveis no sistema do ginásio.
     *
     * Este met0do obtém a lista de todas as aulas a partir da instância do ginásio
     * e exibe informações detalhadas sobre cada aula, incluindo:
     * - Os detalhes da aula através do seu aulaDetalhes.
     * - Os nomes de todos os alunos inscritos na aula, obtidos através das suas inscrições.
     *
     * As informações de cada aula, juntamente com os seus alunos inscritos, são apresentadas na consola.
     */
    // Mét0do para consulta de geral de aulas
    public void consultaGeralAulas() {
        System.out.println("CONSULTA GERAL DE AULAS\n");
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.aulaDetalhes());
            System.out.print("Alunos Inscritos: ");
            for (Aluno aluno : aula.getInscricoes()) {
                System.out.print(aluno.getNome() + ", ");
            }
            System.out.println("\n");
        }
    }


    /**
     * Exibe o menu principal acessível ao recepcionista, proporcionando opções para a gestão
     * de utilizadores, aulas, tarefas financeiras e visualização de estatísticas. Este met0do organiza o fluxo
     * de interação do recepcionista dentro do sistema, criando e executando o menu principal.
     *
     * O menu inclui os seguintes componentes:
     * - Submenus para "Gestão de Utilizadores", "Gestão de Aulas" e "Gestão Financeira".
     * - Uma opção para visualizar estatísticas através do met0do exibirEstatisticas.
     * - Uma opção para alterar a password.
     *
     * O met0do utiliza a classe Menu para construir menus hierárquicos com submenus
     * e opções. Após a criação e configuração do menu, este é executado, permitindo que o recepcionista
     * navegue e execute as funcionalidades desejadas.
     */
    // Mét0do de Menu de Recepcionista
    public void menuRecepcionista() {
        Menu menuPrincipal = new Menu("Menu Principal");

        // Adiciona submenus ao menu principal
        menuPrincipal.adicionarSubmenu("Gestão Utilizadores", criarMenuGestaoUtilizadores());
        menuPrincipal.adicionarSubmenu("Gestão Aulas", criarMenuGestaoAulas());
        menuPrincipal.adicionarSubmenu("Gestão Financeira", criarMenuGestaoFinanceira());
        menuPrincipal.adicionarOpcao("Consultar Estatísticas", this::exibirEstatisticas);
        menuPrincipal.adicionarOpcao("Alterar Password");

        // Executa o menu principal
        menuPrincipal.executar();
    }

    /**
     * Cria e inicializa o menu "Gestão Utilizadores" com várias opções e submenus.
     *
     * O menu inclui opções para listar alunos, professores e recepcionistas,
     * registar novos utilizadores, atualizar passwords de utilizadores e gerir
     * funcionalidades específicas de alunos através de submenus para operações de pesquisa e gestão.
     *
     * @return Um objeto Menu configurado com o título "Gestão Utilizadores" e com as opções e submenus relevantes.
     */
    // MENUS PRINCIPAIS
    // Menu Gestão de Utilizadores
    private Menu criarMenuGestaoUtilizadores() {
        Menu menuGestaoUtilizadores = new Menu("Gestão Utilizadores");
        menuGestaoUtilizadores.adicionarOpcao("Listar Alunos", this::listarAlunos);
        menuGestaoUtilizadores.adicionarSubmenu("Pesquisar Alunos", menuPesquisaNomeNIF());
        menuGestaoUtilizadores.adicionarSubmenu("Gerir Alunos", criarMenuGerirAlunos());
        menuGestaoUtilizadores.adicionarOpcao("Registo de Novos Utilizadores", this::criarUtilizador);
        menuGestaoUtilizadores.adicionarOpcao("Listar Professores", this::listarProfs);
        menuGestaoUtilizadores.adicionarOpcao("Listar Recepcionistas", this::listarReceps);
        menuGestaoUtilizadores.adicionarOpcao("Actualizar Password Utilizadores", this::alterarPasswordUtilizadores);
        return menuGestaoUtilizadores;
    }

    /**
     * Cria e retorna um menu para gestão de aulas. Este menu inclui opções
     * e submenus para gerir várias funcionalidades relacionadas com aulas, como
     * gestão de aulas, gestão de presenças, consultas gerais de aulas
     * e agendamento de sessões.
     *
     * @return uma instância de Menu que representa o menu de gestão de aulas com as
     * respetivas opções e submenus.
     */
    // Mét0do Menu de Gestão de Aulas
    private Menu criarMenuGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão Aulas");

        menuGestaoAulas.adicionarSubmenu("Gerir Aulas", this.menuGerirAulas());
        menuGestaoAulas.adicionarOpcao("Gerir Presenças", this::presencas);
        menuGestaoAulas.adicionarOpcao("Consulta Geral de Aulas", this::consultaGeralAulas);
        menuGestaoAulas.adicionarOpcao("Agendar Sessões de Aulas", this::agendar);

        return menuGestaoAulas;
    }

    /**
     * Cria e retorna um menu de gestão financeira para o sistema.
     * Esse menu inclui opções para receber pagamentos e consultar salários,
     * permitindo que funcionalidades específicas relacionadas à gestão financeira sejam executadas.
     * <p>
     * A opção "Receber Pagamentos" permite que o usuário selecione um aluno
     * e valide o status de pagamento dele. Se nenhum aluno for selecionado,
     * uma mensagem será exibida.
     * A opção "Consultar Salário" destina-se a obter informações relacionadas a salários.
     * Opções adicionais específicas para gestão financeira podem ser incluídas conforme necessário.
     *
     * @return um objeto {@code Menu} que representa o menu de gestão financeira
     * com opções predefinidas e personalizáveis.
     */

    // Mét0do de Menu para Gestão Financeira
    private Menu criarMenuGestaoFinanceira() {
        Menu menuGestaoFinanceira = new Menu("Gestão Financeira");

        // o mét0do validarPagamento() é void, não pode ser diretamente passado como argumento.
        // A solução passa por usar uma lambda para criar o Runnable exigido pelo mét0do adicionarOpcao().
        menuGestaoFinanceira.adicionarOpcao("Receber Pagamentos", () -> {
            Aluno aluno = selecionarAluno(); // Seleciona o aluno
            if (aluno != null) {
                validarPagamento(aluno.getUsername()); // Valida o pagamento para o aluno
            } else {
                System.out.println("Nenhum aluno foi selecionado.");
            }
        });
        menuGestaoFinanceira.adicionarOpcao("Consultar Salário", this::consultaRecepcionistaSalario);

        return menuGestaoFinanceira;
    }

    /**
     * Cria um menu de gestão para operações relacionadas com alunos.
     * O menu inclui opções para modificar as inscrições de alunos,
     * alterar os nomes de utilizador dos alunos e cancelar contas de alunos.
     *
     * @return uma instância de Menu configurada com opções para gerir alunos.
     */
    // SUBMENUS
    // Mét0do Menu de Gestão de Alunos
    private Menu criarMenuGerirAlunos() {
        Menu menuGerirAlunos = new Menu("Gerir Alunos");
        menuGerirAlunos.adicionarOpcao("Alterar subscrição de aluno", this::alterarSubscricao);
        menuGerirAlunos.adicionarOpcao("Alterar username de aluno", this::alterarUsernameAluno);
        menuGerirAlunos.adicionarOpcao("Cancelar conta de aluno", this::cancelarContaAluno);

        return menuGerirAlunos;
    }

    /**
     * Cria e retorna um menu para pesquisar alunos por nome ou NIF.
     * O menu contém opções para procurar um aluno pelo nome ou pelo NIF.
     *
     * @return um objeto Menu configurado com opções para pesquisar alunos por nome ou NIF.
     */
    // Mét0do Menu de Pesquisa de Alunos por nome ou NIF
    public Menu menuPesquisaNomeNIF() {
        Menu menuPesquisa = new Menu("Pesquisa de Alunos");

        menuPesquisa.adicionarOpcao("Pesquisar aluno por nome", this::listarAlunosNome);
        menuPesquisa.adicionarOpcao("Pesquisar aluno por NIF", this::listarAlunosNIF);


        return menuPesquisa;
    }

    /**
     * Cria um menu para gestão de aulas, permitindo aos utilizadores criar ou cancelar aulas.
     *
     * @return um objeto Menu contendo as opções para criar e cancelar aulas.
     */
    // Mét0do Menu Gerir Aulas (Criar + Cancelar Aulas)
    public Menu menuGerirAulas() {

        //Menu menuGestaoAulas = new Menu("Gestão Aulas");
        Menu gerirAulas = new Menu("Criação e Cancelamento de Aulas");

        gerirAulas.adicionarOpcao("Criar Aula", this::criarAula);
        gerirAulas.adicionarOpcao("Cancelar Aula", this::cancelarAula);

        return gerirAulas;
    }

    /**
     * Atualiza a senha de um utilizador no sistema.
     *
     * Este mét0do permite que um administrador modifique a senha de utilizadores com base no seu papel.
     * Os papéis dos utilizadores incluem "Aluno", "Professor" e "Recepcionista".
     * O mét0do também fornece uma opção para cancelar a operação. As alterações de senha são validadas
     * para garantir que a nova senha e a sua confirmação correspondem, e a senha é encriptada antes de ser salva.
     *
     * Processo:
     * - O administrador seleciona o tipo de utilizador cuja senha será atualizada.
     * - É exibida uma lista de utilizadores com o papel escolhido para facilitar a seleção de um utilizador específico.
     * - O administrador insere o nome de utilizador do utilizador cuja senha será alterada.
     * - O sistema recupera e exibe os detalhes do utilizador selecionado.
     * - O administrador insere e confirma uma nova senha. Se as duas entradas corresponderem, a senha é encriptada e atualizada no sistema.
     * - O sistema regista o sucesso da atualização da senha e persiste as alterações.
     *
     * Funcionalidades principais:
     * - Validação de entrada para a seleção do papel do utilizador e confirmação da senha.
     * - Encriptação da nova senha antes de ser salva.
     * - Atualiza as listas apropriadas de utilizadores (Alunos, Professores, Recepcionistas) após a alteração da senha.
     *
     * Se a operação for cancelada, o mét0do redireciona de volta ao menu de gestão de utilizadores.
     *
     * Exceções:
     * - Se ocorrer um erro durante a encriptação da senha, é lançada uma exceção e um erro é registado.
     */
    // MÉT0DOS
    // Mét0do para alterar password de outros utilizadores
    public void alterarPasswordUtilizadores() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();
        GestaoGinasio.clearScreen();
        System.out.println("Atualizar a password para que tipo de utilizador?");
        String tipoUtilizador = "";

        List<String> opcoesValidas = Arrays.asList("Aluno", "Professor", "Recepcionista", "Cancelar");
        boolean entradaValida = false;

        do {
            System.out.println("1. Aluno");
            System.out.println("2. Professor");
            System.out.println("3. Recepcionista");
            System.out.println("4. Cancelar");
            System.out.print("Escolha uma opção: ");
            String opcao = verificadorInputs.verificaInputString();

            // Validação da entrada para garantir que é numérica
            int escolha = -1;
            try {
                escolha = Integer.parseInt(opcao); // Tenta converter para número
                if (escolha >= 1 && escolha <= 4) { // Opção válida
                    tipoUtilizador = opcoesValidas.get(escolha - 1);
                    entradaValida = true;
                } else {
                    System.out.println("Opção não válida. Insira uma opção entre 1 e 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Por favor, insira um número entre 1 e 4.");
            }
        } while (!entradaValida);

        switch (tipoUtilizador) {
            case "Aluno" -> {
                listarAlunos();
            }
            case "Professor" -> {
                listarProfs();
            }
            case "Recepcionista" -> {
                listarReceps();
            }
            case "Cancelar" -> {
                criarMenuGestaoUtilizadores();
                return;
            }
        }

        String username = verificadorInputs.verificaUsername();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();
        Utilizador utilizador = utilizadores.get(username);
        System.out.println();

        System.out.println("Nome: " + utilizador.getNome());
        System.out.println("NIF: " + utilizador.getNIF());
        System.out.println("Username: " + utilizador.getUsername());
        System.out.println("ID: " + utilizador.getId());

        if (utilizador.getClass().getSimpleName().equals("Aluno")) {
            System.out.println("Tipo de Subscrição: " + ((Aluno) utilizador).getSubscricao().getNome());
        }

        // Escolher uma nova password
        boolean passwordIgual = false;
        System.out.println();

        GestaoGinasio ginasio = Ginasio.getInstance();

        System.out.println("-X- SUBSTITUIÇÃO DA PASSWORD -X-");
        do {

            String novaPassword = verificadorInputs.verificaPassword();

            // Confirmar escolha da password
            System.out.println("Confirme a nova password. Esta password deve ser igual à nova password que acabou de introduzir.");
            String confirmaPassword = verificadorInputs.verificaPassword();
            if (novaPassword.equals(confirmaPassword)) {
                try {
                    utilizador.setPassword(Encriptacao.encriptaPassword(novaPassword));
                } catch (Exception e) {
                    logger.error("Erro ao encriptar a password");
                    throw new RuntimeException(e);
                }
                System.out.println("Password alterada com sucesso!");
                logger.info("Password do utilizador %s alterada com sucesso!".formatted(utilizador.getNome()));
                switch (tipoUtilizador) {
                    case "Aluno" -> ginasio.atualizarAlunos();
                    case "Professor" -> ginasio.atualizarProfessores();
                    case "Recepcionista" -> ginasio.atualizarRecepcionistas();
                }
                passwordIgual = true;
            } else {
                System.out.println("As passwords introduzidas não são coincidentes. Por favor volte a reintroduzir.");
            }
        } while (!passwordIgual);
    }

    /**
     * Este mét0do permite ao utilizador alterar uma subscrição de um aluno de ginásio.
     * Ele realiza vários passos para garantir uma operação precisa:
     *
     * 1. Exibe a lista de alunos ao utilizador.
     * 2. Solicita ao utilizador que insira o ID do aluno cuja subscrição deve ser modificada.
     * 3. Verifica a validade do ID inserido e verifica se o utilizador é de fato um aluno.
     * 4. Exibe as informações da subscrição atual do aluno.
     * 5. Permite ao utilizador selecionar uma nova subscrição das opções disponíveis.
     * 6. Atualiza a subscrição do aluno para a nova opção selecionada, se aplicável.
     *
     * Se o ID inserido for inválido ou não corresponder a um aluno, o mét0do notificará
     * o utilizador e terminará sem realizar quaisquer alterações.
     */
    // Mét0do para alterar subscrição
    public void alterarSubscricao() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();
        GestaoGinasio ginasio = Ginasio.getInstance();

        listarAlunos();
        System.out.println();
        System.out.print("Digite o ID do aluno cuja subscrição deseja alterar: ");
        String alunoID = verificadorInputs.verificaInputString();

        Utilizador utilizador = ginasio.encontrarUtilizadorPorID(alunoID);
        if (!(utilizador instanceof Aluno)) {
            System.out.println("Utilizador não encontrado ou não é um aluno.");
            return;
        }

        Aluno aluno = (Aluno) utilizador;
        exibirInformacoesAluno(aluno);

        Subscricao novaSubscricao = escolherNovaSubscricao(aluno, ginasio.getSubs());
        if (novaSubscricao != null) {
            aluno.setSubscricao(novaSubscricao);
            System.out.println("\nSubscrição alterada com sucesso para: " + novaSubscricao.getNome() + ".");
        }
    }

    /**
     * Altera o nome de utilizador de um aluno específico (Aluno) com base no seu ID único.
     *
     * Ao ser executado, este mét0do lista todos os alunos e solicita ao utilizador que insira
     * o ID do aluno cujo nome de utilizador será atualizado. Se o ID fornecido
     * corresponder a um aluno válido, as suas informações atuais (como nome, NIF e
     * nome de utilizador atual) são exibidas. O utilizador, então, é solicitado a inserir
     * um novo nome de utilizador para o aluno.
     *
     * O mét0do verifica se o novo nome de utilizador já está em uso no sistema.
     * Se o nome de utilizador já existir, o utilizador tem a opção de tentar inserir
     * um nome diferente ou retornar ao menu. Se o nome de utilizador for único, o
     * nome de utilizador do aluno é atualizado, e a alteração é registada e persistida.
     *
     * Se nenhum aluno for encontrado com o ID fornecido, uma mensagem de erro é exibida.
     *
     * O uso envolve chamar este mét0do quando for necessário modificar o nome de utilizador
     * de um aluno no sistema. Este mét0do lida com validação de entrada, verificação de
     * unicidade e a persistência do nome de utilizador atualizado.
     */
    // Mét0do para alterar username
    public void alterarUsernameAluno() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();
        GestaoGinasio ginasio = Ginasio.getInstance();
        listarAlunos();
        System.out.println();
        System.out.print("Digite o ID do aluno cujo username deseja alterar: ");
        String alunoID = verificadorInputs.verificaInputString();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();
        Utilizador aluno = ginasio.encontrarUtilizadorPorID(alunoID);
        System.out.println();

        if (aluno instanceof Aluno) {
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("NIF: " + aluno.getNIF());
            System.out.println("Username atual: " + aluno.getUsername());
            System.out.println("Tipo de Subscrição: " + ((Aluno) aluno).getSubscricao().getNome());
            System.out.println("ID: " + aluno.getId());

            boolean usernameValido = false;

            while (!usernameValido) {
                System.out.println();
                System.out.print("Digite o novo username: ");
                String novoUsername = verificadorInputs.verificaInputString().trim();

                // Verifica se o novo username já existe
                boolean existe = utilizadores.values().stream()
                        .anyMatch(user -> user.getUsername().equalsIgnoreCase(novoUsername));

                if (existe) {
                    System.out.println("Erro: O username '" + novoUsername + "' já existe.");
                    System.out.println("Deseja tentar novamente?");
                    System.out.println("1. Sim");
                    System.out.println("2. Não");

                    int opcao = leOpcao(2);

                    if (opcao == 2) {
                        System.out.println("Retornando ao menu recepcionista.");
                        return; // Retorna ao menu
                    }
                    // Se a opção for 1, o loop continuará e pedirá um novo username
                } else {
                    // Atualiza o username
                    aluno.setUsername(novoUsername);
                    System.out.printf("Username alterado com sucesso. Novo username: %s%n", novoUsername);
                    logger.info("Username alterado com sucesso. Novo username: %s".formatted(novoUsername));
                    ginasio.atualizarAlunos();
                    usernameValido = true; // Sai do loop
                }
            }
        } else {
            System.out.println("Nenhum aluno encontrado com o ID fornecido.");
        }

        ginasio.atualizarAlunos();
    }

    /**
     * Tenta associar um professor a uma turma com base no horário especificado.
     * Filtra os professores disponíveis e verifica conflitos de horário com
     * turmas existentes antes de permitir a associação. Se forem encontrados
     * professores disponíveis, a lista deles é exibida para seleção.
     *
     * @param novoHorario O horário para o qual um professor precisa ser associado.
     * @return O ID do professor associado caso seja selecionado com sucesso, ou null
     *         se nenhum professor estiver disponível ou nenhuma associação válida
     *         puder ser realizada.
     */
    // Mét0do complementar para associar um professor (parâmetro de aula)
    public String associarProfessor(Horario novoHorario) {

        List<Professor> professoresDisponiveis = new ArrayList<>();
        GestaoGinasio ginasio = Ginasio.getInstance();

        // Este código utiliza a Stream API para buscar um objeto do tipo Professor entre os utilizadores do sistema.
        // Ele filtra os utilizadores que são instâncias de Professor e, em seguida, verifica se não existem aulas existentes
        // que conflitam com um novo horário usando noneMatch().
        // O resultado é um Optional<Professor>, que pode conter um professor disponível ou estar vazio.
        // Se um professor disponível for encontrado, ele é adicionado à lista 'professoresDisponiveis'.
        Optional<Professor> professorOptional = ginasio.getUtilizadores().values().stream()
                .filter(utilizador -> utilizador instanceof Professor)
                .map(utilizador -> (Professor) utilizador)
                .filter(prof ->
                        ginasio.getAulas().stream()
                                .noneMatch(aulaExistente ->
                                        aulaExistente.professor.getId().equals(prof.getId()) &&
                                                aulaExistente.getHorario().conflitoHorarios(novoHorario)))
                .findFirst();

        professorOptional.ifPresent(professoresDisponiveis::add);

        // Listar e escolher o professor
        if (!professoresDisponiveis.isEmpty()) {
            Collections.sort(professoresDisponiveis, new Comparator<Professor>() {
                @Override
                public int compare(Professor p1, Professor p2) {
                    return p1.getNome().compareTo(p2.getNome());
                }
            });
            System.out.println("\nProfessores disponíveis:");
            for (Professor professor : professoresDisponiveis) {
                System.out.println("ID: " + professor.getId() + " - Nome: " + professor.getNome());
            }

            // Solicitar professor escolhido
            String profID;
            boolean professorSelecionado = false;
            while (!professorSelecionado) {
                System.out.print("\nDigite o ID do professor escolhido: ");
                profID = new VerificadorInputs().verificaInputString();

                for (Professor professor : professoresDisponiveis) {
                    if (professor.getId().equals(profID)) {
                        System.out.println("Professor " + professor.getNome() + " foi associado à aula no horário definido.");
                        return profID;
                    }
                }

                if (!professorSelecionado) {
                    System.out.println("\nID inválido ou professor não está disponível. Por favor, tente novamente.");
                }
            }
        } else {
            System.out.println("Não há professores disponíveis para o horário escolhido.");
        }
        return null;
    }

    /**
     * Cancela uma aula do sistema, permitindo ao utilizador selecionar uma aula pelo seu ID
     * e removê-la da lista de aulas do ginásio.
     *
     * O mét0do exibe todas as aulas disponíveis, solicita o ID da aula a ser cancelada
     * e realiza a remoção da mesma. Caso o ID fornecido seja inválido, o utilizador é solicitado
     * a tentar novamente. Há também a possibilidade de o utilizador cancelar a operação de remoção
     * ao digitar 'sair'.
     *
     * Funcionalidades:
     * - Limpa a tela antes de iniciar o processo.
     * - Lista todas as aulas disponíveis para consulta.
     * - Solicita ao utilizador o ID da aula a ser cancelada.
     * - Permite cancelar a operação de remoção ao digitar 'sair'.
     * - Remove a aula identificada pelo ID informado.
     *
     * Mensagens informativas são exibidas ao utilizador para orientá-lo durante o processo e
     * para confirmar o sucesso ou a falha na operação.
     */
    // Mét0do para cancelar aula
    public void cancelarAula() {

        GestaoGinasio.clearScreen();
        consultaGeralAulas();
        System.out.println();

        GestaoGinasio ginasio = Ginasio.getInstance();

        while (true) {
            System.out.print("Digite o ID da aula que deseja cancelar (ou 'sair' para cancelar): ");
            String aulaID = new VerificadorInputs().verificaInputString();

            if (aulaID.equalsIgnoreCase("sair")) {
                System.out.println("Operação de cancelamento cancelada.");
                return;
            }

            Aula aulaParaRemover = null;
            for (Aula aula : ginasio.getAulas()) {
                if (aula.getIDAula().equals(aulaID)) {
                    aulaParaRemover = aula;
                    break;
                }
            }

            if (aulaParaRemover != null) {
                ginasio.getAulas().remove(aulaParaRemover);
                System.out.println("Aula removida com sucesso!");
                return;
            } else {
                System.out.println("ID de aula inválido. Por favor, tente novamente.");
            }
        }
    }

    /**
     * Cancela a conta de um aluno no sistema.
     *
     * Este mét0do permite ao utilizador cancelar a conta de um aluno existente
     * no sistema do ginásio. O processo inclui solicitar o nome de utilizador do aluno,
     * verificar os dados correspondentes no sistema, confirmar a operação,
     * e efetuar a remoção do aluno, caso a confirmação seja dada.
     *
     * O mét0do realiza os seguintes passos:
     * - Lista todos os alunos registados no sistema.
     * - Solicita o nome de utilizador do aluno cuja conta será cancelada.
     * - Verifica se o nome de utilizador corresponde a um aluno existente.
     * - Mostra os detalhes do aluno encontrado para verificação.
     * - Solicita confirmação do utilizador para prosseguir com o cancelamento.
     * - Em caso de confirmação, remove o aluno do sistema e atualiza o registo global.
     * - Notifica caso nenhum aluno seja encontrado com o nome de utilizador fornecido, ou se
     *   a operação for anulada.
     */
    // Mét0do para cancelar conta de aluno
    public void cancelarContaAluno() {
        listarAlunos();
        System.out.println();
        System.out.print("Digite o username do aluno cuja conta deseja cancelar: ");
        String username = new VerificadorInputs().verificaInputString();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();
        Utilizador aluno = utilizadores.get(username);
        System.out.println();
        if (aluno instanceof Aluno) {
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("NIF: " + aluno.getNIF());
            System.out.println("Username: " + aluno.getUsername());
            System.out.println("Tipo de Subscrição: " + ((Aluno) aluno).getSubscricao().getNome());
            System.out.println("ID: " + aluno.getId());

            System.out.println();
            System.out.println("Tem a certeza que deseja cancelar a conta deste aluno?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma das opções: ");

            int opcao = leOpcao(2);

            if (opcao == 1) {
                utilizadores.remove(username);
                if (!utilizadores.containsKey(username)) {
                    logger.info("Aluno com username %s foi removido.".formatted(username));
                    System.out.println("O aluno foi removido com sucesso.");
                    Ginasio.getInstance().atualizarAlunos();
                } else {
                    System.out.println("Falha ao remover o aluno.");
                }
            } else {
                System.out.println("Operação cancelada.");
            }
        } else {
            System.out.println("Nenhum aluno encontrado com o username fornecido.");
        }
    }

    /**
     * Mét0do para consultar o salário atual do rececionista com base na
     * quantidade de alunos registados no ginásio e num possível bónus.
     *
     * Este mét0do realiza os seguintes passos:
     * - Obtém a instância do ginásio.
     * - Acede ao mapa de utilizadores e filtra apenas os utilizadores que
     *   são instâncias de Aluno, adicionando-os a uma lista.
     * - Determina se há um bónus baseado no número de alunos no ginásio
     *   (se houver 50 ou mais alunos, calcula um bónus de 0,50€ por aluno).
     * - Calcula e apresenta o salário final do rececionista, incluindo o
     *   salário base e o eventual bónus.
     *
     * Requisitos:
     * - O salário base do rececionista deve estar previamente definido como
     *   uma variável de classe ou instância.
     * - O mét0do supõe que a classe `GestaoGinasio` contém os métodos
     *   necessários para acesso aos utilizadores e manipulação da interface
     *   (como `getUtilizadores` e `clearScreen`).
     * - É assumido que a classe `Aluno` é uma subclasse de `Utilizador`.
     */
    // Mét0do para consulta de salário do Recepcionista
    protected void consultaRecepcionistaSalario() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        List<Aluno> alunosList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();

        // Itera sobre todos os utilizadores e filtrar apenas os alunos
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno) {
                alunosList.add((Aluno) utilizador);
            }
        }

        GestaoGinasio.clearScreen();

        // Verifica se existem pelo menos 50 alunos no ginásio
        double bonusSalarial = 0.0;
        if (alunosList.size() >= 50) {
            bonusSalarial = 0.50 * alunosList.size();
        }

        // Calcula o salário final (base + bónus, se houver)
        double salarioFinal = salarioBase + bonusSalarial;

        // Apresentação de Salário
        System.out.println("CONSULTA DE SALÁRIO ACTUAL\n");
        System.out.println("Salário bruto: " + salarioBase + "€ (base)");
        if (bonusSalarial > 0) {
            System.out.println("Bónus Salarial: " + bonusSalarial + "€ (0.50€ multiplicado por " + alunosList.size() + " alunos).");
        } else {
            System.out.println("Bonus Salarial:  0.00€ (menos de 50 alunos no ginásio).");
        }
        System.out.println("======================================================");
        System.out.println("SALÁRIO FINAL: " + salarioFinal + "€\n");

    }

    /**
     * Mét0do para criar e adicionar um novo utilizador no sistema do ginásio.
     * Este mét0do realiza a validação dos dados de entrada do utilizador, incluindo nome, NIF, username e password,
     * e permite selecionar o tipo de utilizador a ser criado: Aluno, Professor ou Recepcionista.
     * Após uma escolha válida, o utilizador é criado e adicionado ao sistema.
     * <p>
     * O comportamento do mét0do inclui:
     * - Validação do nome, garantindo que tem entre 3 a 15 caracteres e contém apenas letras válidas.
     * - Verificação do NIF, que deve ser um número inteiro com exatamente 9 dígitos.
     * - Validação do username e password.
     * - Associação de um tipo de utilizador, dependendo da escolha:
     * - "Aluno": É necessário selecionar uma subscrição válida.
     * - "Professor" ou "Recepcionista": Informações relevantes são armazenadas no formato JSON.
     * - Adição do novo utilizador ao sistema do ginásio.
     * - Atualização da lista correspondente à classe do utilizador criado (Alunos, Professores ou Recepcionistas).
     * <p>
     * Exceções potenciais:
     * - {@code RuntimeException}: Caso o tipo do utilizador criado não seja reconhecido ou válido durante o salvamento.
     * <p>
     * Processos adicionais:
     * - Utiliza padrões e verificações regulares para garantir a integridade dos dados inseridos.
     * - Inclui interações no terminal solicitando as entradas do utilizador.
     */
    // Mét0do para criar Utilizador
    public void criarUtilizador() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();

        Pattern pattern = Pattern.compile("^[a-zA-Záéíóúãâêîôûçãáàâêô\\s]+$");
        String nome;
        do {
            System.out.print("Introduza o nome do Utilizador: ");
            nome = verificadorInputs.verificaInputString();

            // Verifica se o nome é válido
            if (nome.length() < 3 || nome.length() > 15 || !pattern.matcher(nome).matches()) {
                System.out.println("Nome inválido! O nome deve ter entre 3 e 15 caracteres e conter apenas letras do alfabeto PT-PT.");
            }
        } while (nome.length() < 3 || nome.length() > 15 || !pattern.matcher(nome).matches());

        // Verifica se a entrada é um número inteiro e tem exatamente 9 dígitos
        int nif;
        boolean nifValido = false;

        do {
            System.out.print("Introduza o NIF (9 dígitos): ");
            nif = verificadorInputs.verificaInputInt();

            if (String.valueOf(nif).length() == 9) {
                System.out.println("O NIF tem exatamente 9 dígitos.");
                nifValido = true;
            } else {
                System.out.println("O NIF não tem exatamente 9 dígitos.");
            }
        } while (!nifValido);


        // Validação de username
        String username = verificadorInputs.verificaUsername();

        String password = verificadorInputs.verificaPassword();

        System.out.println();
        System.out.println("Que tipo de utilizador deseja criar?");
        System.out.println("1. Aluno");
        System.out.println("2. Professor");
        System.out.println("3. Recepcionista");
        System.out.print("Escolha uma opção: ");
        int opcao = leOpcao(3);

        Utilizador novoUtilizador;

        switch (opcao) {
            case 1 -> {
                ArrayList<Subscricao> subs = ginasio.getSubs();
                System.out.println();
                System.out.println("Subscrições disponíveis:");
                for (int i = 0; i < subs.size(); i++) {
                    System.out.println((i + 1) + ". " + subs.get(i).getNome());
                }
                System.out.println();
                System.out.print("Escolha o tipo de subscrição: ");
                int escolha = Integer.parseInt(verificadorInputs.verificaInputString()); // Capturar possível NumberFormatException em produção
                if (escolha > 0 && escolha <= subs.size()) {
                    Subscricao subEscolhida = subs.get(escolha - 1);
                    LocalDate dataRegisto = LocalDate.now();
                    JSONObject aluno = Aluno.criarAluno(username, password, nome, nif);
                    novoUtilizador = new Aluno(aluno, subEscolhida, dataRegisto);
                } else {
                    System.out.println("Opção inválida de subscrição.");
                    return;
                }
            }
            case 2 -> {
                JSONObject jsonObject = new JSONObject(Map.of(
                        "username", username,
                        "password", password,
                        "tipo", "professor",
                        "nome", nome,
                        "NIF", nif
                ));
                novoUtilizador = new Professor(jsonObject);
            }
            case 3 -> {
                JSONObject recepcionista = retornaJSONRecepcionista(username, password, nome, nif);
                novoUtilizador = new Recepcionista(recepcionista);
            }
            default -> {
                System.out.println("Opção inválida.");
                return;
            }
        }

        ginasio.adicionarUtilizador(novoUtilizador);
        System.out.println("Utilizador adicionado com sucesso!");

        switch (novoUtilizador.getClass().getSimpleName()) {
            case "Aluno" -> {
                ginasio.atualizarAlunos();
            }
            case "Professor" -> {
                ginasio.atualizarProfessores();
            }
            case "Recepcionista" -> {
                ginasio.atualizarRecepcionistas();
            }
            default -> {
                logger.error("Tipo de Utilizador não válido ao salvar");
                throw new RuntimeException();
            }
        }
    }

    // Mét0do para criar uma aula
    public void criarAula() {
        // Pressupostos a ter em conta na criação de uma aula
        GestaoGinasio ginasio = Ginasio.getInstance();
        GestaoGinasio.clearScreen();

        System.out.println("CRIAÇÃO DE AULA\n");
        System.out.println("Para a criação de uma aula são necessários os seguintes passos:");
        System.out.println("-> Definir horário da aula");
        System.out.println("-> Definir o tipo de aula");
        System.out.println("-> Atribuir um professor a cada aula");
        System.out.println("-> Definir o limite de participantes de cada aula\n");
        System.out.println("-> Todas as aulas têm a duração de 1 hora");
        System.out.println("-> Depois de inseridas em sistema, todas as aulas ocorrem semanalmente");


        // Criar horário
        Horario horario = criarHorario();

        // Criar o tipo de aula
        TipoAula tipoAula = criarTipoAula();

        // Associar um professor a cada aula
        String professorID = associarProfessor(horario);

        // Define o limite de participantes
        System.out.println();
        System.out.println("As aulas têm um mínimo de 10 participantes e um máximo de 30 participantes.");
        int limiteParticipantes;
        do {
            System.out.print("Defina o limite de participantes desta aula (10-30): ");
            limiteParticipantes = new VerificadorInputs().verificaInputInt();
            if (limiteParticipantes < 10 || limiteParticipantes > 30) {
                System.out.println("Por favor, insira um número entre 10 e 30.");
            }
        } while (limiteParticipantes < 10 || limiteParticipantes > 30);

        // Criar aula
        JSONObject aulaJSONObject = new JSONObject();
        JSONObject jsonObjectHorario = horario.toJSONObject();
        JSONObject tipoAulaJSONObject = tipoAula.toJSONObject();
        String profId = professorID;
        Professor professor = null;
        for (Utilizador utilizador : ginasio.getUtilizadores().values()) {
            if (utilizador instanceof Professor prof) {
                if (profId.equals(prof.getId())) {
                    professor = prof;
                    break;
                }
            }
        }

        Objects.requireNonNull(professor);

        JSONObject professorJson = professor.toJSONObject();
        professorJson.remove("password");
        professorJson.remove("NIF");
        aulaJSONObject.put("professor", professorJson);
        aulaJSONObject.put("horario", jsonObjectHorario);
        aulaJSONObject.put("tipoAula", tipoAulaJSONObject);
        JSONArray jsonArray = new JSONArray();
        aulaJSONObject.put("alunos", jsonArray);
        aulaJSONObject.put("capacidade", limiteParticipantes);
        aulaJSONObject.put("idAula", Aula.gerarIdAula());
        ginasio.getAulas().add(new Aula(aulaJSONObject));

        System.out.println();
        System.out.print("Aula criada com sucesso!");
    }

    /**
     * Cria um horário de aula com base nas entradas do utilizador.<br>
     * O utilizador é solicitado a selecionar o dia da semana, especificar
     * as horas de início e fim, e escolher as datas de início e fim
     * para o horário. O mét0do valida os valores introduzidos e
     * garante a consistência lógica, como por exemplo, assegurar
     * que a data de fim não é anterior à data de início.<br>
     *
     * Após a conclusão, o mét0do retorna um novo objeto Horario
     * contendo os detalhes do horário configurado.<br>
     *
     * @return um objeto Horario que representa o horário de aula
     * criado pelas entradas do utilizador
     */
    // Mét0do complementar para criar horario (parâmetro de aula)
    public Horario criarHorario() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        // Escolha de dia
        System.out.println();
        System.out.println("CRIAÇÃO DE HORÁRIO");
        System.out.println();
        System.out.println("Em que dia da semana se vai realizar a aula?");
        System.out.println("1. 2a feira | 2. 3a feira | 3. 4a feira | 4. 5a feira");
        System.out.println("5. 6a feira | 6. Sábado | 7. Domingo\n");

        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(7);


        // Parâmetro DayOfWeek diaSemana
        DayOfWeek dia = DayOfWeek.of(opcao);

        // Escolha de hora de início
        System.out.println("\nESCOLHA HORA DE INÍCIO\n");
        System.out.println("As aulas devem começar entre as 7h e as 21h.");
        System.out.print("Defina a hora do ínicio da aula: ");
        int inicioAula = leHoraAula();

        // Parâmetro LocalTime horaInicio
        LocalTime horaInicio = LocalTime.of(inicioAula, 0);

        // Parâmetro LocalTime fimAula
        LocalTime horaFim = LocalTime.of(inicioAula, 0).plusHours(1);

        // Escolha de data de início da aula
        // Escolha de mês de início
        System.out.println("\nESCOLHA DATA DE INÍCIO DA AULA\n");
        System.out.println("As aulas podem ocorrer entre Janeiro e Dezembro.\n");
        System.out.println("1. Janeiro | 2. Fevereiro | 3. Março | 4. Abril | 5. Maio | 6. Junho");
        System.out.println("7. Julho | 8. Agosto | 9. Setembro | 10. Outubro | 11. Novembro | 12. Dezembro\n");
        System.out.print("Defina o mês de início da aula, escolhendo um dos números acima disponibilizados: ");
        int mesInicioAula = verificadorInputs.verificaInputInt();

        while (mesInicioAula < 1 || mesInicioAula > 12) {
            System.out.println("O mês escolhido não existe.");
            System.out.print("Por favor, escolha apenas entre 1 e 12: ");
            mesInicioAula = verificadorInputs.verificaInputInt();
        }

        // Escolha de dia de início
        System.out.print("\nEscolha um dia para o início da aula: ");
        int diaInicioAula = verificadorInputs.verificaInputInt();

        while (diaInicioAula < 1 || diaInicioAula > 31) {
            System.out.println("O dia escolhido não existe");
            System.out.print("Por favor, escolha apenas entre 1 e 31: ");
            diaInicioAula = verificadorInputs.verificaInputInt();
        }

        // Parâmetro LocalDate dataInicio
        LocalDate dataInicio = LocalDate.of(LocalDate.now().getYear(), mesInicioAula, diaInicioAula); //todo resolver questão do ano

        // Escolha data de final da aula
        System.out.println("\nESCOLHA DATA DE FIM DA AULA\n");
        System.out.println("As aulas podem ocorrer entre Janeiro e Dezembro.");
        System.out.println();
        System.out.println("1. Janeiro | 2. Fevereiro | 3. Março | 4. Abril | 5. Maio | 6. Junho");
        System.out.println("7. Julho | 8. Agosto | 9. Setembro | 10. Outubro | 11. Novembro | 12. Dezembro\n");
        System.out.print("Defina o mês de final da aula, escolhendo um dos números acima disponibilizados: ");
        int mesFinalAula = verificadorInputs.verificaInputInt();

        while (mesFinalAula < 1 || mesFinalAula > 12) {
            System.out.println("O mês escolhido não existe.");
            System.out.print("Por favor, escolha apenas entre 1 e 12: ");
            mesFinalAula = verificadorInputs.verificaInputInt();
        }

        // Escolha de dia de fim
        System.out.println();
        System.out.print("Escolha um dia para o final da aula: ");
        int diaFinalAula = verificadorInputs.verificaInputInt();

        while (diaFinalAula < 1 || diaFinalAula > 31) {
            System.out.println("O dia escolhido não existe");
            System.out.print("Por favor, escolha apenas entre 1 e 31: ");
            diaFinalAula = verificadorInputs.verificaInputInt();
        }

        // Parâmetro LocalDate dataFim
        LocalDate dataFim = LocalDate.of(LocalDate.now().getYear(), mesFinalAula, diaFinalAula);

        // Verificação final antes de criar o horário
        if (dataFim.isBefore(dataInicio)) {
            System.out.println("Data de fim não pode ser anterior à data de início.");
        }

        // Criação de horário
        System.out.println();
        Horario horario = new Horario(dia, horaInicio, horaFim, dataInicio, dataFim);
        System.out.println("Horário criado com sucesso.");
        return horario; // Retorna o objeto Horario criado
    }

    /**
     * Cria um novo tipo de aula com os atributos de nome, descrição breve e intensidade.<br><br>
     *
     * O mét0do solicita ao utilizador a definição de cada atributo necessário
     * para a criação de um tipo de aula, garantindo que todos os valores sejam
     * validados e atribuídos de forma correta.<br>
     *
     * Após a recolha e validação dos dados, é retornada uma instância
     * da classe TipoAula contendo as informações fornecidas.<br>
     *
     * @return uma nova instância da classe TipoAula criada com os atributos
     * fornecidos pelo utilizador.<br>
     */
    // Mét0do complementar para criar tipo de aula (parâmetro de aula)
    public TipoAula criarTipoAula() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        System.out.println("\nTIPO DE AULA\n");
        System.out.print("Defina o nome da Aula: ");
        String nomeAula = verificadorInputs.verificaInputString();

        System.out.print("\nAdicione uma descrição breve da aula: ");
        String descricaoBreve = verificadorInputs.verificaInputString();

        System.out.println("\nGraus de intensidade de aula\n");
        System.out.println("1. Acessível | 2. Moderado | 3. Desafiante | 4. Intensivo\n");
        System.out.print("Defina a intensidade da aula: ");

        int escolhaIntensidade = leOpcao(4);
        String intensidade = null;

        switch (escolhaIntensidade) {
            case 1 -> intensidade = "Acessível";
            case 2 -> intensidade = "Moderado";
            case 3 -> intensidade = "Desafiante";
            case 4 -> intensidade = "Intensivo";
        }

        assert intensidade != null; // Verifica se intensidade tem valor diferente de null

        // Criação e retorno do tipo de aula
        System.out.println();
        return new TipoAula(nomeAula, descricaoBreve, intensidade);
    }

    /**
     * Permite escolher uma nova subscrição para um aluno a partir de uma lista
     * de subscrições disponíveis.<br><br>
     *
     * A nova subscrição deve ser diferente da subscrição atual do aluno.<br>
     *
     * @param aluno O aluno que deseja alterar a sua subscrição.
     * @param subs Lista de subscrições disponíveis para seleção.
     * @return A nova subscrição escolhida para o aluno.<br>
     */
    /**
     * Mét0do para criar e adicionar um novo utilizador no sistema do ginásio.
     * Este mét0do realiza a validação dos dados de entrada do utilizador, incluindo nome, NIF, username e password,
     * e permite selecionar o tipo de utilizador a ser criado: Aluno, Professor ou Recepcionista.
     * Após uma escolha válida, o utilizador é criado e adicionado ao sistema.
     * <p>
     * O comportamento do mét0do inclui:
     * - Validação do nome, garantindo que tem entre 3 a 15 caracteres e contém apenas letras válidas.
     * - Verificação do NIF, que deve ser um número inteiro com exatamente 9 dígitos.
     * - Validação do username e password.
     * - Associação de um tipo de utilizador, dependendo da escolha:
     * - "Aluno": É necessário selecionar uma subscrição válida.
     * - "Professor" ou "Recepcionista": Informações relevantes são armazenadas no formato JSON.
     * - Adição do novo utilizador ao sistema do ginásio.
     * - Atualização da lista correspondente à classe do utilizador criado (Alunos, Professores ou Recepcionistas).
     * <p>
     * Exceções potenciais:
     * - {@code RuntimeException}: Caso o tipo do utilizador criado não seja reconhecido ou válido durante o salvamento.
     * <p>
     * Processos adicionais:
     * - Utiliza padrões e verificações regulares para garantir a integridade dos dados inseridos.
     * - Inclui interações no terminal solicitando as entradas do utilizador.
     */
    // Mét0do para criar Utilizador
    public void criarUtilizador() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();

        Pattern pattern = Pattern.compile("^[a-zA-Záéíóúãâêîôûçãáàâêô\\s]+$");
        String nome;
        do {
            System.out.print("Introduza o nome do Utilizador: ");
            nome = verificadorInputs.verificaInputString();

            // Verifica se o nome é válido
            if (nome.length() < 3 || nome.length() > 15 || !pattern.matcher(nome).matches()) {
                System.out.println("Nome inválido! O nome deve ter entre 3 e 15 caracteres e conter apenas letras do alfabeto PT-PT.");
            }
        } while (nome.length() < 3 || nome.length() > 15 || !pattern.matcher(nome).matches());

        // Verifica se a entrada é um número inteiro e tem exatamente 9 dígitos
        int nif;
        boolean nifValido = false;

        do {
            System.out.print("Introduza o NIF (9 dígitos): ");
            nif = verificadorInputs.verificaInputInt();

            if (String.valueOf(nif).length() == 9) {
                System.out.println("O NIF tem exatamente 9 dígitos.");
                nifValido = true;
            } else {
                System.out.println("O NIF não tem exatamente 9 dígitos.");
            }
        } while (!nifValido);


        // Validação de username
        String username = verificadorInputs.verificaUsername();

        String password = verificadorInputs.verificaPassword();

        System.out.println();
        System.out.println("Que tipo de utilizador deseja criar?");
        System.out.println("1. Aluno");
        System.out.println("2. Professor");
        System.out.println("3. Recepcionista");
        System.out.print("Escolha uma opção: ");
        int opcao = leOpcao(3);

        Utilizador novoUtilizador;

        switch (opcao) {
            case 1 -> {
                ArrayList<Subscricao> subs = ginasio.getSubs();
                System.out.println();
                System.out.println("Subscrições disponíveis:");
                for (int i = 0; i < subs.size(); i++) {
                    System.out.println((i + 1) + ". " + subs.get(i).getNome());
                }
                System.out.println();
                System.out.print("Escolha o tipo de subscrição: ");
                int escolha = Integer.parseInt(verificadorInputs.verificaInputString()); // Capturar possível NumberFormatException em produção
                if (escolha > 0 && escolha <= subs.size()) {
                    Subscricao subEscolhida = subs.get(escolha - 1);
                    LocalDate dataRegisto = LocalDate.now();
                    double divida = selecionarAluno().getSaldoDivida();
                    JSONObject aluno = Aluno.criarAluno(username, password, nome, nif);
                    novoUtilizador = new Aluno(aluno, subEscolhida, dataRegisto, divida);
                } else {
                    System.out.println("Opção inválida de subscrição.");
                    return;
                }
            }
            case 2 -> {
                JSONObject jsonObject = new JSONObject(Map.of(
                        "username", username,
                        "password", password,
                        "tipo", "professor",
                        "nome", nome,
                        "NIF", nif
                ));
                novoUtilizador = new Professor(jsonObject);
            }
            case 3 -> {
                JSONObject recepcionista = retornaJSONRecepcionista(username, password, nome, nif);
                novoUtilizador = new Recepcionista(recepcionista);
            }
            default -> {
                System.out.println("Opção inválida.");
                return;
            }
        }

        ginasio.adicionarUtilizador(novoUtilizador);
        System.out.println("Utilizador adicionado com sucesso!");

        switch (novoUtilizador.getClass().getSimpleName()) {
            case "Aluno" -> {
                ginasio.atualizarAlunos();
            }
            case "Professor" -> {
                ginasio.atualizarProfessores();
            }
            case "Recepcionista" -> {
                ginasio.atualizarRecepcionistas();
            }
            default -> {
                logger.error("Tipo de Utilizador não válido ao salvar");
                throw new RuntimeException();
            }
        }
    }

    // Mét0do para escolher nova subscrição para um aluno
    private Subscricao escolherNovaSubscricao(Aluno aluno, ArrayList<Subscricao> subs) {
        Subscricao escolha;

        do {
            System.out.println("\nTipos de subscrições disponíveis:");
            for (int i = 0; i < subs.size(); i++) {
                Subscricao sub = subs.get(i);
                System.out.printf("%d. %s | Limitações: %s | Custo Mensal: %.2f€\n",
                        i + 1, sub.getNome(), sub.getDescricaoLimiteAulas(), sub.getCustoMensal());
            }

            System.out.print("\nEscolha uma opção: ");
            int opcao = leOpcao(3);
            escolha = subs.get(opcao - 1);

            if (escolha.getNome().equals(aluno.getSubscricao().getNome())) {
                System.out.println("A subscrição escolhida é igual à subscrição atual.");
                System.out.println("Por favor, escolha uma subscrição diferente.");
            }
        } while (escolha.getNome().equals(aluno.getSubscricao().getNome()));

        return escolha;
    }

    /**
     * Exibe as estatísticas relacionadas às aulas disponíveis no sistema.<br>
     *
     * O mét0do realiza as seguintes operações:<br>
     * - Limpa o ecrã para uma melhor apresentação das informações.<br>
     * - Obtém a instância atual do ginásio através do mét0do singleton.<br>
     * - Recupera a lista de aulas disponíveis no ginásio.<br>
     * - Verifica se a lista de aulas está vazia. Se não houver aulas, informa
     *   ao utilizador que não há estatísticas para exibir e encerra a execução do mét0do.<br>
     * - Caso existam aulas disponíveis, inicializa um objeto de Estatisticas com a lista
     *   de aulas e utiliza esse objeto para exibir as estatísticas das aulas.<br>
     *
     */
    // Mét0do para exibir estatísticas
    public void exibirEstatisticas() {
        GestaoGinasio.clearScreen();
        GestaoGinasio ginasio = Ginasio.getInstance();
        List<Aula> aulas = ginasio.getAulas();

        if (aulas.isEmpty()) {
            System.out.println("Não há aulas disponíveis para exibir estatísticas.");
            return;
        }
        Estatisticas estatisticas = new Estatisticas(aulas);
        estatisticas.mostrarEstatisticas(); //TODO Corrigir a forma como imprime as estatisicas e o menu das estatisticas
    }

    /**
     * Exibe no terminal as informações de um aluno, incluindo o nome,
     * NIF, username, tipo de subscrição e ID.<br>
     *
     * @param aluno O objeto do tipo Aluno contendo as informações a serem exibidas.<br>
     */
    // Mét0do para exibir infos sobre aluno
    private void exibirInformacoesAluno(Aluno aluno) {
        System.out.println("\nInformações do Aluno:");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("NIF: " + aluno.getNIF());
        System.out.println("Username: " + aluno.getUsername());
        System.out.println("Tipo de Subscrição: " + aluno.getSubscricao().getNome());
        System.out.println("ID: " + aluno.getId());
    }


    /**
     * Mostra as informações dos alunos em colunas, exibindo os dados de 5 alunos
     * de cada vez.
     *
     * @param alunosInfo Uma lista que contém listas de strings, onde cada lista interna<br>
     *                   representa as informações de um único aluno.<br>
     */
    // Mét0do para imprimir as informações em colunas de 5 alunos
    private void imprimirColunas(List<List<String>> alunosInfo) {
        int coluna = 0;
        while (coluna < alunosInfo.size()) {
            for (int i = coluna; i < coluna + 5 && i < alunosInfo.size(); i++) {
                for (String info : alunosInfo.get(i)) {
                    System.out.printf("%-22s", info);
                }
                System.out.println();
            }
            coluna += 5;
            System.out.println();
        }
    }

    /**
     * Lista todos os alunos no sistema, exibindo as suas informações num formato tabular
     * e o número total de alunos.<br>
     *
     * O mét0do recupera todos os utilizadores a partir do sistema de gestão de utilizadores
     * do ginásio, filtra-os para identificar os utilizadores classificados como alunos e
     * organiza os seus dados numa lista ordenada alfabeticamente pelo nome. Para cada aluno,
     * são exibidas informações detalhadas, como ID, nome, NIF (Número de Identificação Fiscal),
     * username e tipo de subscrição. Por fim, imprime-se o número total de alunos.<br>
     *
     * Funcionalidades:<br>
     * - Limpa o ecrã antes de apresentar os dados.<br>
     * - Filtra objetos de alunos a partir de uma coleção de utilizadores.<br>
     * - Ordena os alunos alfabeticamente pelo nome, de forma insensível a maiúsculas/minúsculas.<br>
     * - Formata os dados dos alunos para exibição em colunas.<br>
     * - Imprime os dados formatados dos alunos, seguido pelo número total de alunos.<br>
     */
    // Mét0do para listar todos os alunos
    public void listarAlunos() {
        GestaoGinasio.clearScreen();
        System.out.println("LISTA DE ALUNOS\n");
        // Cria uma lista para armazenar apenas os objetos Aluno
        List<Aluno> alunosList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();

        // Itera sobre todos os utilizadores e filtrar apenas os alunos
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno) {
                alunosList.add((Aluno) utilizador);
            }
        }

        // Ordena a lista de alunos alfabeticamente
        alunosList.sort(new Comparator<Aluno>() {
            @Override
            public int compare(Aluno a1, Aluno a2) {
                return a1.getNome().compareToIgnoreCase(a2.getNome());
            }
        });

        // Prepara as informações de cada aluno para serem exibidas em colunas
        List<List<String>> alunosInfo = new ArrayList<>();
        for (Aluno aluno : alunosList) {
            List<String> info = new ArrayList<>();
            info.add("ID: " + aluno.getId());
            info.add("Nome: " + aluno.getNome());
            info.add("NIF: " + aluno.getNIF());
            info.add("Username: " + aluno.getUsername());
            info.add("Tipo de Subscrição: " + aluno.getSubscricao().getNome());
            alunosInfo.add(info);
        }

        imprimirColunas(alunosInfo);

        // Imprimir total de alunos
        System.out.println("Total de alunos: " + utilizadores.values().stream()
                .filter(u -> u instanceof Aluno)
                .count());
    }

    /**
     * Lista os detalhes de um aluno com base no nome fornecido.<br>
     *
     * Este mét0do solicita ao utilizador que insira o nome de um aluno e pesquisa
     * nos registos existentes de utilizadores para encontrar um aluno que corresponda
     * ao nome indicado. Caso seja encontrada uma correspondência, são exibidos os
     * detalhes do aluno, incluindo nome, NIF, username, palavra-passe, tipo de
     * subscrição e ID.<br>
     */
    // Mét0d0 para listar alunos por nome
    public void listarAlunosNome() {
        System.out.print("Digite o nome do aluno: ");

        String nome = new VerificadorInputs().verificaInputString();
        boolean encontrado = false;

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();

        System.out.println();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno && nome.equals(utilizador.getNome())) {
                System.out.println("Nome: " + utilizador.getNome());
                System.out.println("NIF: " + utilizador.getNIF());
                System.out.println("Username: " + utilizador.getUsername());
                System.out.println("Password: " + utilizador.getPassword());
                System.out.println("Tipo de Subscrição: " + ((Aluno) utilizador).getSubscricao().getNome());
                System.out.println("ID: " + utilizador.getId());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Não existe nenhum aluno inscrito com o nome indicado.");
        }
    }

    /**
     * Lista as informações de um aluno com base no seu NIF (Número de Identificação Fiscal).<br>
     *
     * Este mét0do solicita ao utilizador que insira um NIF e, em seguida, pesquisa os
     * utilizadores registados para encontrar um aluno (Aluno) com o NIF especificado.<br>
     * Caso um aluno seja encontrado, são exibidos os seus detalhes, como nome,
     * username, palavra-passe, tipo de subscrição e ID. Se nenhum aluno for encontrado
     * com o NIF indicado, é exibida uma mensagem a informar isso.<br>
     *
     * Funcionalidades:<br>
     * - Solicita ao utilizador que introduza um NIF.<br>
     * - Valida a entrada para garantir que é um número inteiro.<br>
     * - Pesquisa um aluno entre os utilizadores registados utilizando o NIF fornecido.<br>
     * - Exibe os detalhes do aluno, caso seja encontrado, ou uma mensagem apropriada
     *   caso contrário.<br>
     *
     * Utilizações:<br>
     * - A classe VerificadorInputs para validar e ler a entrada do utilizador.<br>
     * - A instância singleton Ginasio para aceder à lista de utilizadores registados.<br>
     *
     * Nota:<br>
     * - Este mét0do procura especificamente por utilizadores do tipo Aluno (aluno).<br>
     */
    // Mét0do para listar alunos por NIF
    public void listarAlunosNIF() {
        System.out.print("Digite o NIF do aluno: ");

        int NIF = new VerificadorInputs().verificaInputInt();
        boolean encontrado = false;

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();

        System.out.println();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno aluno) {
                if (aluno.getNIF() == NIF) {
                    System.out.println("Nome: " + utilizador.getNome());
                    System.out.println("NIF: " + utilizador.getNIF());
                    System.out.println("Username: " + utilizador.getUsername());
                    System.out.println("Password: " + utilizador.getPassword());
                    System.out.println("Tipo de Subscrição: " + ((Aluno) utilizador).getSubscricao().getNome());
                    System.out.println("ID: " + utilizador.getId());
                    encontrado = true;
                    break;
                }
            }
        }

        if (!encontrado) {
            System.out.println("Não existe nenhum aluno inscrito com o NIF indicado.");
        }
    }

    /**
     * Este mét0do lista todos os professores disponíveis no sistema.<br>
     *
     * O mét0do realiza os seguintes passos:<br>
     * 1. Limpa o ecrã para exibir uma nova saída.<br>
     * 2. Obtém o mapa de utilizadores e filtra apenas as instâncias de Professor.<br>
     * 3. Organiza os professores recuperados alfabeticamente pelos seus nomes.<br>
     * 4. Formata as informações de cada professor num formato estruturado para apresentação.<br>
     * 5. Exibe as informações em formato de colunas.<br>
     * 6. Imprime o número total de professores no sistema.<br>
     *
     * Utiliza a instância Ginasio para aceder aos dados dos utilizadores do sistema e
     * separa os professores de outros tipos de utilizadores. Além disso, o mét0do garante
     * uma apresentação clara dos detalhes dos professores ao fornecer o seu nome, NIF,
     * username e ID.<br>
     */
    // Mét0do para listar todos os Profs
    private void listarProfs() {
        GestaoGinasio.clearScreen();
        System.out.println("LISTA DE PROFESSORES\n");
        // Cria uma lista para armazenar apenas os objetos Professor
        List<Professor> profsList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o professor
        HashMap<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();

        // Itera sobre todos os utilizadores e filtrar apenas os alunos
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Professor) {
                profsList.add((Professor) utilizador);
            }
        }

        // Ordena a lista de professores alfabeticamente
        profsList.sort(new Comparator<Professor>() {
            @Override
            public int compare(Professor a1, Professor a2) {
                return a1.getNome().compareToIgnoreCase(a2.getNome());
            }
        });

        // Prepara as informações de cada professor para serem exibidas em colunas
        List<List<String>> profsInfo = new ArrayList<>();
        for (Professor professor : profsList) {
            List<String> info = new ArrayList<>();
            info.add("Nome: " + professor.getNome());
            info.add("NIF: " + professor.getNIF());
            info.add("Username: " + professor.getUsername());
            info.add("ID: " + professor.getId());
            profsInfo.add(info);
        }

        imprimirColunas(profsInfo);

        // Imprimir total de professores
        System.out.println("Total de professores: " + utilizadores.values().stream()
                .filter(u -> u instanceof Professor)
                .count());
    }

    /**
     * Lista todos os rececionistas no sistema.<br><br>
     *
     * Este mét0do obtém todos os utilizadores do mapa principal de utilizadores e
     * filtra aqueles que são identificados como rececionistas. A lista resultante
     * de rececionistas é ordenada alfabeticamente pelo nome. Detalhes importantes,
     * como o nome do rececionista, NIF (Número de Identificação Fiscal), username
     * e ID, são exibidos em formato de colunas. No final, é apresentado o número
     * total de rececionistas.<br><br>
     *
     * O mét0do realiza os seguintes passos:<br>
     * 1. Limpa o ecrã para melhorar a visibilidade da saída.<br>
     * 2. Obtém o mapa de utilizadores do sistema de gestão do ginásio.<br>
     * 3. Filtra e coloca os utilizadores classificados como rececionistas numa nova lista.<br>
     * 4. Ordena a lista de rececionistas alfabeticamente pelos seus nomes.<br>
     * 5. Prepara e formata a informação dos rececionistas para apresentação em colunas.<br>
     * 6. Chama a funcionalidade de impressão para exibir a lista formatada em colunas.<br>
     * 7. Imprime, no final, o número total de rececionistas.<br><br>
     *
     * Dependências:<br>
     * - A classe Ginasio fornece acesso ao mapa de utilizadores.<br>
     * - A classe Rececionista representa o tipo de utilizador rececionista.<br>
     * - O mét0do imprimirColunas é utilizado para a saída formatada.<br><br>
     *
     * Nota:<br>
     * - Este mét0do assenta na premissa de que a lista de utilizadores está populada
     *   e inclui rececionistas. É necessária a correta instanciação e inicialização
     *   da classe Ginasio e do respetivo mapa de utilizadores.<br>
     */
    // Mét0do para listar todos os Recepcionistas
    private void listarReceps() {
        GestaoGinasio.clearScreen();
        System.out.println("LISTA DE RECEPCIONISTAS\n");
        // Cria uma lista para armazenar apenas os objetos Recepcionista
        List<Recepcionista> recepsList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o recepcionista
        HashMap<String, Utilizador> utilizadores = Ginasio.getInstance().getUtilizadores();

        // Itera sobre todos os utilizadores e filtrar apenas os alunos
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Recepcionista) {
                recepsList.add((Recepcionista) utilizador);
            }
        }

        // Ordena a lista de recepcionistas alfabeticamente
        recepsList.sort((a1, a2) -> a1.getNome().compareToIgnoreCase(a2.getNome()));

        // Prepara as informações de cada recepcionista para serem exibidas em colunas
        List<List<String>> recepsInfo = new ArrayList<>();
        for (Recepcionista recep : recepsList) {
            List<String> info = new ArrayList<>();
            info.add("Nome: " + recep.getNome());
            info.add("NIF: " + recep.getNIF());
            info.add("Username: " + recep.getUsername());
            info.add("ID: " + recep.getId());
            recepsInfo.add(info);
        }

        imprimirColunas(recepsInfo);

        // Imprimir total de recepcionistas
        System.out.println("Total de recepcionistas: " + utilizadores.values().stream()
                .filter(u -> u instanceof Recepcionista)
                .count());
    }

    /**
     * Seleciona um aluno (Aluno) com base no username fornecido.<br>
     *
     * O mét0do solicita ao utilizador que introduza um username e verifica se
     * corresponde a um utilizador existente do tipo Aluno. Se o username corresponder,
     * o Aluno selecionado é retornado. Caso contrário, é exibida uma mensagem
     * apropriada e é retornado null.<br>
     *
     * @return o objeto Aluno selecionado, caso seja encontrado um aluno válido,
     * ou null caso não seja encontrado um aluno válido ou o username
     * fornecido não corresponda a um aluno.<br>
     */
    // Mét0d0 para selecionar aluno
    protected Aluno selecionarAluno() {

        System.out.println("\nSELECIONAR ALUNO \n");
        System.out.print("Digite o username do aluno: ");
        String username = new VerificadorInputs().verificaInputString();

        Utilizador utilizador = Ginasio.getInstance().utilizadores.get(username);
        if (utilizador instanceof Aluno) {
            Aluno aluno = (Aluno) utilizador;
            System.out.println("Aluno selecionado: " + aluno.getNome());
            return aluno;
        } else {
            System.out.println("Aluno não encontrado ou ID não corresponde a um aluno. Por favor, tente novamente.");
            return null;
        }
    }

    /**
     * Valida o pagamento de um aluno selecionado e atualiza os registos correspondentes.<br>
     *
     * Este mét0do exibe os pagamentos pendentes associados a um aluno, permite que o utilizador
     * escolha qual pagamento deve ser validado e realiza a validação do pagamento escolhido.<br>
     *
     * @param aluno O objeto da classe Aluno que contém informações sobre os pagamentos pendentes,
     * histórico de pagamentos e outros dados necessários para a validação.<br>
     */
    // Mét0do para validar o pagamento do aluno
    public void validarPagamento(String username) {
        Aluno alunoEncontrado = Ginasio.getInstance().getUtilizadores().values().stream()
                .filter(u -> u instanceof Aluno)
                .map(u -> (Aluno) u)
                .filter(aluno -> aluno.getUsername().equals(username))
                .findFirst() //
                .orElse(null); //

        if (alunoEncontrado != null) {
            List<Pagamento> pagamentosSolicitados = alunoEncontrado.getPagamentosSolicitados();
            if (!pagamentosSolicitados.isEmpty()) {
                Pagamento pagamento = pagamentosSolicitados.get(0);
                pagamento.setValido(true);

                alunoEncontrado.adicionarHistorico(pagamento);

                // Atualiza o saldo em dívida do aluno
                alunoEncontrado.setSaldoDivida(alunoEncontrado.getSaldoDivida() - pagamento.getValor());

                System.out.println("Pagamento validado com sucesso para " + alunoEncontrado.getNome());
                System.out.println("Pagamento: " + pagamento);
                System.out.println("Valor em dívida: " + alunoEncontrado.getSaldoDivida() + "€");
            } else {
                System.out.println("Nenhuma solicitação de pagamento encontrada para " + alunoEncontrado.getNome() +
                        " , com o username " + alunoEncontrado.getUsername());
            }
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }



    /**
     * Converte o objeto atual numa representação JSONObject.<br>
     *
     * Este mét0do serializa os atributos do objeto para um objeto JSON,
     * incluindo campos como username, palavra-passe, tipo, nome, NIF e ID.<br>
     * Atributos adicionais podem ser incluídos conforme necessário.<br><
     *
     * @return Um JSONObject contendo a representação serializada dos dados do objeto.<br>
     */
    // toJSONObject para gravação em ficheiro
public JSONObject toJSONObject() {
    JSONObject jsonObject = new JSONObject();
    jsonObject.put("username", this.getUsername());
    jsonObject.put("password", this.getPassword());
    jsonObject.put("tipo", this.getTipo());
    jsonObject.put("nome", this.getNome());
    jsonObject.put("NIF", this.getNIF());
    jsonObject.put("id", this.getId());
    // Adicione outros atributos conforme necessário
    return jsonObject;
}

    /**
     * Constrói e retorna um JSONObject contendo informações sobre um rececionista,
     * incluindo username, palavra-passe, tipo de função, nome e NIF (Número de Identificação Fiscal).<br>
     *
     * Este mét0do só pode ser executado por um utilizador com o papel de "rececionista".<br>
     * Caso o utilizador atual não tenha as permissões adequadas, será lançada uma RuntimeException.<br>
     *
     * @param username O username do rececionista.
     * @param password A palavra-passe do rececionista.
     * @param nome O nome do rececionista.
     * @param NIF O Número de Identificação Fiscal (NIF) do rececionista.
     * @return Um JSONObject contendo o username, palavra-passe, tipo de função, nome e NIF do rececionista.
     * @throws RuntimeException caso o utilizador atual não tenha o papel de "rececionista".<br>
     */
    private static JSONObject retornaJSONRecepcionista(String username, String password, String nome, int NIF) {
        if (!Objects.equals(Ginasio.getInstance().getUtilizadorActual().getTipo(), "recepcionista")) {
            logger.error("Tentativa de utilização do método sem permissões");
            logger.info("Tentativa de utilização do método sem permissões");
            throw new RuntimeException();
        } else {
            return new JSONObject(Map.of(
                    "username", username,
                    "password", password,
                    "tipo", "recepcionista",
                    "nome", nome,
                    "NIF", NIF
            ));
        }
    }

}