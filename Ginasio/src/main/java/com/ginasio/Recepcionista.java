package com.ginasio;

import org.json.JSONArray;
import org.json.JSONObject;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.regex.Pattern;

import static com.ginasio.GestaoGinasio.logger;

public class Recepcionista extends Utilizador {

    public Recepcionista(JSONObject jsonObject) {
        super(jsonObject);
    }

    // Mét0do para consulta de aulas mediante a classe
    public void consultaGeralAulas() {
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.aulaDetalhes());
            System.out.print("Alunos Inscritos: ");
            for (Aluno aluno : aula.getInscricoes()) {
                System.out.print(aluno.getNome() + ", ");
            }
            System.out.println();  // Nova linha após listar alunos
            System.out.println();  // Linha extra para separar as aulas
        }
    }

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


//    public void menuRecepcionista() {
//        //TODO
//        // Chamamos Ginasio.getInstance() e sempre que necessário ao longo do programa.
//        // É mesmo assim ou deveria estar noutro sítio para não se estar sempre a chamar?
//
//        GestaoGinasio ginasio = Ginasio.getInstance();
//        boolean continua = true;
//
//        System.out.printf("Bem-vindo(a) %s!%n", this.getNome());
//        System.out.println(ginasio.getUtilizadorActual().getId());
//
//        while (continua) {
//            System.out.println("O que deseja fazer?");
//            System.out.println("1. Gestão Utilizadores");
//            System.out.println("2. Gestão Aulas");
//            System.out.println("3. Gestão Financeira");
//            System.out.println("4. Consultar Estatísticas");
//            System.out.println("5. Alterar Password");
//            System.out.println("6. Logout");
//            System.out.println();
//            System.out.print("Escolha uma opção: ");
//
//            int opcao = leOpcao(6);
//
//            switch (opcao) {
//                case 1 -> {
//                    GestaoGinasio.clearScreen();
//                    menuRecepcionistaMenuGestaoUtilizadores();
//                }
//                case 2 -> {
//                    GestaoGinasio.clearScreen();
//                    menuGestaoAulas();
//                }
//                case 3 -> {
//                    GestaoGinasio.clearScreen();
//                    menuRecepcionistaMenuGestaoFinanceira();
//                }
//                case 4 -> {
//                    GestaoGinasio.clearScreen();
//                    exibirEstatisticas();
//                }
//                case 5 -> {
//                    GestaoGinasio.clearScreen();
//                    alterarPassword();
//                }
//                case 6 -> {
//                    GestaoGinasio.clearScreen();
//                    ginasio.logout();
//                    continua = false; // Encerra o loop
//                    continue; // Salta para a verificação final sem perguntar se quer continuar
//                }
//            }
//
//            // Condição para voltar ao início do menu ou para sair do programa
//            System.out.println("\n" + ginasio.getUtilizadorActual().getNome() + ", deseja efectuar mais alguma operação?");
//            System.out.println("1. Sim");
//            System.out.println("2. Não");
//            System.out.print("Escolha uma opção: ");
//            int resposta = leOpcao(2);
//
//            if (resposta == 2) {
//                ginasio.logout();
//                continua = false;
//                System.out.println("Obrigado por utilizar os nossos serviços :)");
//            }
//
//            if (continua) {
//                GestaoGinasio.clearScreen();
//            }
//        }
//    }


    // Menu Gestão de Utilizadores
    private Menu criarMenuGestaoUtilizadores() {
        Menu menuGestaoUtilizadores = new Menu("Gestão Utilizadores");
        menuGestaoUtilizadores.adicionarOpcao("Listar Alunos",this::listarAlunos);
        menuGestaoUtilizadores.adicionarSubmenu("Pesquisar Alunos", menuPesquisaNomeNIF());
        menuGestaoUtilizadores.adicionarSubmenu("Gerir Alunos", criarMenuGerirAlunos());
        menuGestaoUtilizadores.adicionarOpcao("Registo de Novos Utilizadores", this::criarUtilizador);
        menuGestaoUtilizadores.adicionarOpcao("Listar Professores", this::listarProfs);
        menuGestaoUtilizadores.adicionarOpcao("Listar Recepcionistas", this::listarReceps);
        menuGestaoUtilizadores.adicionarOpcao("Actualizar Password Utilizadores", this::alterarPasswordUtilizadores);
        return menuGestaoUtilizadores;
    }


    /*
    public void menuRecepcionistaMenuGestaoUtilizadores() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Listar Alunos");
        System.out.println("2. Pesquisar Alunos");
        System.out.println("3. Gerir Alunos");
        System.out.println("4. Registo de Novos Utilizadores");
        System.out.println("5. Listar Professores");
        System.out.println("6. Listar Recepcionistas");
        System.out.println("7. Actualizar Password Utilizadores");
        System.out.println("8. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");


        int opcao = leOpcao(8);

        switch (opcao) {
            case 1 -> {
                GestaoGinasio.clearScreen();
                listarAlunos();
            }
            case 2 -> {
                GestaoGinasio.clearScreen();
                menuPesquisaNomeNIF();
            }
            case 3 -> {
                GestaoGinasio.clearScreen();
                menuGerirAlunos();
            }
            case 4 -> {
                GestaoGinasio.clearScreen();
                criarUtilizador();
            }
            case 5 -> {
                GestaoGinasio.clearScreen();
                listarProfs();
            }
            case 6 -> {
                GestaoGinasio.clearScreen();
                listarReceps();
            }
            case 7 -> {
                GestaoGinasio.clearScreen();
                alterarPasswordUtilizadores();
            }
            case 8 -> {
                GestaoGinasio.clearScreen();
                menuRecepcionista();
            }
        }
    }

     */

    // Mét0do para listar todos os alunos
    public void listarAlunos() {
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
            System.out.println(); // Espaço extra entre grupos de alunos
        }
    }

    // Mét0do Menu de Pesquisa de Alunos por nome ou NIF
    public Menu menuPesquisaNomeNIF() {
        Menu menuPesquisa = new Menu("Pesquisa de Alunos");

        menuPesquisa.adicionarSubmenu("TESTE", this.criarMenuGerirAlunos());
        menuPesquisa.adicionarOpcao("Pesquisar aluno por nome", this::listarAlunosNome);
        menuPesquisa.adicionarOpcao("Pesquisar aluno por NIF", this::listarAlunosNIF);

        // Executa o submenu de pesquisa
        menuPesquisa.executar();
        return menuPesquisa;
    }


/*
    public void menuPesquisaNomeNIF() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Pesquisar aluno por nome");
        System.out.println("2. Pesquisar aluno por NIF");
        System.out.println("3. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(3);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                listarAlunosNome();
                break;
            case 2:
                GestaoGinasio.clearScreen();
                listarAlunosNIF();
                break;
            case 3:
                GestaoGinasio.clearScreen();
                menuRecepcionistaMenuGestaoUtilizadores();
                break;
        }
    }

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

    // Mét0do Menu de Gestão de Alunos
    private Menu criarMenuGerirAlunos() {
        Menu menuGerirAlunos = new Menu("Gerir Alunos");
        menuGerirAlunos.adicionarOpcao("Alterar subscrição de aluno", this::alterarSubscricao);
        menuGerirAlunos.adicionarOpcao("Alterar username de aluno", this:: alterarUsernameAluno);
        menuGerirAlunos.adicionarOpcao("Cancelar conta de aluno", this::cancelarContaAluno);
        return menuGerirAlunos;
    }


    /*
    public void menuGerirAlunos() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Alterar subscrição de aluno");
        System.out.println("2. Alterar username de aluno");
        System.out.println("3. Cancelar conta de aluno");
        System.out.println("4. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(4);

        switch (opcao) {
            case 1 -> {
                GestaoGinasio.clearScreen();
                alterarSubscricao();
            }
            case 2 -> {
                GestaoGinasio.clearScreen();
                alterarUsernameAluno();
            }
            case 3 -> {
                GestaoGinasio.clearScreen();
                cancelarContaAluno();
            }
            case 4 -> {
                GestaoGinasio.clearScreen();
                menuRecepcionistaMenuGestaoUtilizadores();
            }
        }
    }

     */

    // Mét0do para alterar subscrição
    public void alterarSubscricao() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();
        GestaoGinasio ginasio = Ginasio.getInstance();
        listarAlunos();
        System.out.println();
        System.out.print("Digite o ID do aluno cuja subscrição deseja alterar: ");
        String alunoID = verificadorInputs.verificaInputString();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();
        Utilizador aluno = ginasio.encontrarUtilizadorPorID(alunoID);
        System.out.println();
        if (aluno instanceof Aluno) {
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("NIF: " + aluno.getNIF());
            System.out.println("Username: " + aluno.getUsername());
            System.out.println("Tipo de Subscrição: " + ((Aluno) aluno).getSubscricao().getNome());
            System.out.println("ID: " + aluno.getId());

            // Listar as subscrições disponíveis
            ArrayList<Subscricao> subs = ginasio.getSubs();
            System.out.println();
            System.out.println("Subscrições disponíveis:");
            for (int i = 0; i < subs.size(); i++) {
                System.out.println((i + 1) + ". " + subs.get(i).getNome());
            }

            // Solicitar escolha da nova subscrição
            System.out.println();
            System.out.print("Escolha a nova subscrição: ");
            int escolha = Integer.parseInt(verificadorInputs.verificaInputString()); // Capturar possível NumberFormatException em produção
            if (escolha > 0 && escolha <= subs.size()) {
                ((Aluno) aluno).setSubscricao(subs.get(escolha - 1));
                System.out.printf("Subscrição alterada com sucesso para: %s%n", ((Aluno) aluno).getSubscricao().getNome());

                // TODO
                //  verificar porque não apresenta a mensagem de sucesso na consola

                logger.info("Subscrição alterada com sucesso para: %s".formatted(((Aluno) aluno).getSubscricao().getNome()));
                ginasio.atualizarAlunos();
            } else {
                System.out.println("Opção inválida.");
            }
        } else {
            System.out.println("Nenhum aluno encontrado com o ID fornecido.");
        }

    }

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

    /**
     * Creates a JSON object representing a receptionist user with the provided properties.
     * This method can only be invoked if the current user type is "recepcionista".
     * If the current user lacks the necessary permissions, a {@code RuntimeException} is thrown.
     *
     * @param username the username of the receptionist
     * @param password the password of the receptionist
     * @param nome     the name of the receptionist
     * @param NIF      the NIF (Tax Identification Number) of the receptionist
     * @return a {@code JSONObject} containing the receptionist's details
     * @throws RuntimeException if the current user's type is not "recepcionista"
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

    // Mét0do para listar todos os Profs
    private void listarProfs() {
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

    // Mét0do para listar todos os Recepcionistas
    private void listarReceps() {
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

    // Mét0d0 para alterar password de outros utilizadores
    public void alterarPasswordUtilizadores() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        System.out.println("Atualizar a password para que tipo de utilizador?");
        String tipoUtilizador = "";

        List<String> opcoesValidas = Arrays.asList("Aluno", "Professor", "Recepcionista", "Cancelar");
        boolean contains = false;

        do {
            System.out.println("1- Aluno");
            System.out.println("2- Professor");
            System.out.println("3- Recepcionista");
            System.out.println("4- Cancelar");
            String opcao = verificadorInputs.verificaInputString();
            if (!opcoesValidas.contains(opcoesValidas.get(Integer.parseInt(opcao) - 1))) {
                System.out.println("Opção não válida");
            } else {
                tipoUtilizador = opcoesValidas.get(Integer.parseInt(opcao) - 1);
                contains = true;
            }
        } while (!contains);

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

    // Mét0do Menu de Gestão de Aulas
    private Menu criarMenuGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão Aulas");
//        menuGestaoAulas.adicionarSubmenu("Gerir Aulas", menuGerirAulas());
        menuGestaoAulas.adicionarOpcao("Gerir Presenças");
        menuGestaoAulas.adicionarOpcao("Consulta Geral de Aulas");
        menuGestaoAulas.adicionarOpcao("Agendar Sessões de Aulas");
        // Adicione opções específicas para gestão de aulas aqui
        return menuGestaoAulas;
    }

/*
    public void menuGestaoAulas() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Gerir Aulas");
        System.out.println("2. Gerir Presenças");
        System.out.println("3. Consulta Geral de Aulas");
        System.out.println("4. Agendar Sessões de Aulas");
        System.out.println("5. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(5);

        switch (opcao) {
            case 1 -> {
                GestaoGinasio.clearScreen();
                menuGerirAulas();
            }
            case 2 -> {
                GestaoGinasio.clearScreen();
                presencas();
            }
            case 3 -> {
                GestaoGinasio.clearScreen();
                consultaGeralAulas();
            }
            case 4 -> {
                GestaoGinasio.clearScreen();
                agendar();
            }
            case 5 -> {
                GestaoGinasio.clearScreen();
                menuRecepcionista();
            }
        }
    }

 */

    // Mét0do Menu Gerir Aulas (Criar + Cancelar Aulas)
    public void menuGerirAulas() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Criar aula");
        System.out.println("2. Cancelar aula");
        System.out.println("3. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(3);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                criarAula();
                break;
            case 2:
                GestaoGinasio.clearScreen();
                cancelarAula();
                break;
            case 3:
                GestaoGinasio.clearScreen();
//                menuGestaoAulas();
                break;
        }
    }

    // Mét0do para criar uma aula
    public void criarAula() {
        // Pressupostos a ter em conta na criação de uma aula
        System.out.println("Para a criação de uma aula são necessários os seguintes passos:");
        System.out.println("- Definir horário da aula");
        System.out.println("- Definir o tipo de aula");
        System.out.println("- Atribuir um professor a cada aula");
        System.out.println("- Definir o limite de participantes de cada aula");
        System.out.println();
        System.out.println("Deseja prosseguir?");
        System.out.println("1. Sim");
        System.out.println("2. Nao");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        if (opcao == 2) {
            GestaoGinasio.clearScreen();
            menuGerirAulas();
        }

        // Criar horário
        Horario horario = criarHorario();
        if (horario == null) {
            GestaoGinasio.clearScreen();
            menuGerirAulas();
            return;
        }

        GestaoGinasio ginasio = Ginasio.getInstance();

        // Criar o tipo de aula
        TipoAula tipoAula = criarTipoAula();
        if (tipoAula == null) {
            GestaoGinasio.clearScreen();
            menuGerirAulas();
            return;
        }

        // Associar um professor a cada aula
        String professorID = associarProfessor(horario);

        //Professor[] professor = {null};

        // Procura professor disponível
//        ginasio.getUtilizadores().values().stream()
//                .filter(u -> u instanceof Professor)
//                .map(u -> (Professor) u)
//                .findAny()
//                .ifPresent(prof ->
//                        ginasio.getAulas().stream()
//                                .filter(aula -> aula.getProfessorId() == null)
//                                .findAny()
//                                .ifPresent(aula -> {
//                                    aula.setProfessorId(prof.getId());
//                                    professor[0] = prof;
//                                })
//                );

        if (professorID == null) {
            GestaoGinasio.clearScreen();
            menuGerirAulas();
            return;
        }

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
        aulaJSONObject.put("horario", jsonObjectHorario);
        aulaJSONObject.put("tipoAula", tipoAulaJSONObject);
        JSONArray jsonArray = new JSONArray();
        aulaJSONObject.put("alunos", jsonArray);
        aulaJSONObject.put("professorId", profId);
        aulaJSONObject.put("capacidade", limiteParticipantes);
        aulaJSONObject.put("idAula", Aula.gerarIdAula());
        ginasio.getAulas().add(new Aula(aulaJSONObject));

        System.out.println();
        System.out.print("Aula criada com sucesso!");
    }

    //TODO
    // Designar uma regra que diz que as aulas devem começar às horas certas, 09h00, 13h00, etc
    // LocalTime horaFim = LocalTime.of(inicioAula,0).plusHours(1L); - O "L" representa long porque o plusHours é long.

    // Mét0do complementar para criar horario (parâmetro de aula)
    public Horario criarHorario() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        // Escolha de dia
        System.out.println();
        System.out.println("HORÁRIO");
        System.out.println();
        System.out.println("Em que dia da semana se vai realizar a aula?");
        System.out.println("1. 2a feira | 2. 3a feira | 3. 4a feira | 4. 5a feira");
        System.out.println("5. 6a feira | 6. Sábado | 7. Domingo");
        System.out.println("8. Voltar atrás");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(8);

        if (opcao == 8) {
            GestaoGinasio.clearScreen();
            // TODO
            // verificar menu comentário abaixo
            //menuGerirAulas();
            return null;
        }

        // Parâmetro DayOfWeek diaSemana
        DayOfWeek dia = DayOfWeek.of(opcao);

        // Escolha de hora de início
        System.out.println();
        System.out.println("As aulas devem começar entre as 7h e as 21h.");
        System.out.print("Defina a hora do ínicio da aula: ");
        int inicioAula = leHoraAula();

        // DÚVIDA
        // Valerá a pena permitir a definição de de minutos de início e fim de aula ou assumimos sempre como 0?

        // Parâmetro LocalTime horaInicio
        LocalTime horaInicio = LocalTime.of(inicioAula, 0);

        // Parâmetro LocalTime fimAula
        LocalTime horaFim = LocalTime.of(inicioAula, 0).plusHours(1);


        // Escolha de data de início da aula
        // Escolha de mês de início
        System.out.println();
        System.out.println("As aulas podem ocorrer entre Janeiro e Dezembro.");
        System.out.println();
        System.out.println("1. Janeiro | 2. Fevereiro | 3. Março | 4. Abril | 5. Maio | 6. Junho");
        System.out.println("7. Julho | 8. Agosto | 9. Setembro | 10. Outubro | 11. Novembro | 12. Dezembro");
        System.out.print("Defina o mês de início da aula, escolhendo um dos números acima disponibilizados: ");
        int mesInicioAula = verificadorInputs.verificaInputInt();

        while (mesInicioAula < 1 || mesInicioAula > 12) {
            System.out.println("O mês escolhido não existe.");
            System.out.print("Por favor, escolha apenas entre 1 e 12: ");
            mesInicioAula = verificadorInputs.verificaInputInt();
        }

        // Escolha de dia de início
        System.out.println();
        System.out.print("Escolha um dia para o início da aula: ");
        int diaInicioAula = verificadorInputs.verificaInputInt();

        while (diaInicioAula < 1 || diaInicioAula > 31) {
            System.out.println("O dia escolhido não existe");
            System.out.print("Por favor, escolha apenas entre 1 e 31: ");
            diaInicioAula = verificadorInputs.verificaInputInt();
        }

        // Parâmetro LocalDate dataInicio
        LocalDate dataInicio = LocalDate.of(2024, mesInicioAula, diaInicioAula);

        // Escolha data de final da aula
        // Escolha de mês de fim
        System.out.println();
        System.out.println("As aulas podem ocorrer entre Janeiro e Dezembro.");
        System.out.println();
        System.out.println("1. Janeiro | 2. Fevereiro | 3. Março | 4. Abril");
        System.out.println("5. Maio | 6. Junho | 7. Julho | 8. Agosto");
        System.out.println("9. Setembro | 10. Outubro | 11. Novembro | 12. Dezembro");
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
        LocalDate dataFim = LocalDate.of(2024, mesFinalAula, diaFinalAula);

        // Verificação final antes de criar o horário
        if (dataFim.isBefore(dataInicio)) {
            System.out.println("Data de fim não pode ser anterior à data de início.");
            //return;
        }

        // Criação de horário
        System.out.println();
        Horario horario = new Horario(dia, horaInicio, horaFim, dataInicio, dataFim);
        System.out.println("Horário criado com sucesso.");
        return horario; // Retorna o objeto Horario criado
    }

    // Mét0do complementar para criar tipo de aula (parâmetro de aula)
    public TipoAula criarTipoAula() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        System.out.println();
        System.out.println("Deseja prosseguir?");
        System.out.println("1. Sim");
        System.out.println("2. Nao");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        if (opcao == 2) {
            GestaoGinasio.clearScreen();
            return null;
        }
        System.out.println();
        System.out.println("TIPO DE AULA");
        System.out.println();
        System.out.print("Defina o nome da Aula: ");
        String nomeAula = verificadorInputs.verificaInputString();

        // LIMITAR TIPOS DE AULA?

        System.out.println();
        System.out.print("Adicione uma descrição breve da aula: ");
        String descricaoBreve = verificadorInputs.verificaInputString();

        System.out.println();
        System.out.println("Graus de intensidade de aula");
        System.out.println("1. Acessível | 2. Moderado | 3. Desafiante | 4. Intensivo");
        System.out.println();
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

    // Mét0do complementar para associar um professor (parâmetro de aula)
    public String associarProfessor(Horario novoHorario) {
        System.out.println();
        System.out.println("Deseja prosseguir?");
        System.out.println("1. Sim");
        System.out.println("2. Nao");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        if (opcao == 2) {
            GestaoGinasio.clearScreen();
            return null;
        }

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
            System.out.println("Professores disponíveis:");
            for (Professor professor : professoresDisponiveis) {
                System.out.println("ID: " + professor.getId() + " - Nome: " + professor.getNome());
            }

            // Solicitar professor escolhido
            String profID;
            boolean professorSelecionado = false;
            while (!professorSelecionado) {
                System.out.print("Digite o ID do professor escolhido: ");
                profID = new VerificadorInputs().verificaInputString();

                for (Professor professor : professoresDisponiveis) {
                    if (professor.getId().equals(profID)) {
                        System.out.println("Professor " + professor.getNome() + " foi associado à aula no horário definido.");
                        professorSelecionado = true;
                        return profID; // Retorna o ID do professor selecionado
                    }
                }

                if (!professorSelecionado) {
                    System.out.println("ID inválido ou professor não está disponível. Por favor, tente novamente.");
                }
            }
        } else {
            System.out.println("Não há professores disponíveis para o horário escolhido.");
        }
        return null; // Retorna null se não houver professores disponíveis ou se nenhum ID válido for inserido
    }

    // Mét0do para cancelar aula
    public void cancelarAula() {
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



        /*

        // Solicitar aula escolhida
        String aulaID;
        boolean aulaSelecionada = false;
        while (!aulaSelecionada) {
            System.out.print("Digite o ID da aula que deseja cancelar: ");
            aulaID = new VerificadorInputs().verificaInputString();

            GestaoGinasio ginasio = Ginasio.getInstance();

            for (Aula aula : ginasio.getAulas()) {
                if (aula.getIDAula().equals(aulaID)) {
                    ginasio.getAulas().remove(aula);
                    System.out.println("Aula removida com sucesso!");
                    aulaSelecionada = true;
                    break;
                }

                if (!aulaSelecionada) {
                    System.out.println("ID de aula inválido. Por favor, tente novamente.");
                }
            }
        }
    }

         */
    }

    // Mét0d0 para selecionar aluno
    protected Aluno selecionarAluno() {
        // Debug: listar todos os IDs disponíveis
        System.out.println("IDs disponíveis: " + Ginasio.getInstance().utilizadores.keySet());

        System.out.println("Selecionar Aluno");
        System.out.println();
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

    // Mét0do de Menu para Gestão Financeira
    private Menu criarMenuGestaoFinanceira() {
        Menu menuGestaoFinanceira = new Menu("Gestão Financeira");
        menuGestaoFinanceira.adicionarOpcao("Receber Pagamentos");
        menuGestaoFinanceira.adicionarOpcao("Consultar Salário");
        // Adicione opções específicas para gestão financeira aqui
        return menuGestaoFinanceira;
    }



/*
    protected void menuRecepcionistaMenuGestaoFinanceira() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Receber Pagamentos"); // Mét0do para receber pagamentos
        System.out.println("2. Consultar Salário"); // Mét0do com o valor base + 0.5€ p/ Aluno, se existirem mais de 50 alunos. Contar alunos e quando eles atingirem o valor actualizar o salário
    }

 */

    // Mét0do para validar o pagamento do aluno
    public void validarPagamento(Aluno aluno) {
        double valorEsperado = aluno.getSubscricao().getCustoMensal();
        System.out.println("Valor esperado: " + valorEsperado);
        System.out.print("Digite o valor pago pelo aluno: ");

        Scanner scanner = new Scanner(System.in);
        double valorPago = scanner.nextDouble();

        if (valorPago == valorEsperado) {
            aluno.registarPagamento(); // Registra o pagamento no histórico do aluno
            Pagamento ultimoPagamento = aluno.getHistoricoPagamentos().get(aluno.getHistoricoPagamentos().size() - 1);
            ultimoPagamento.validarPagamento(); // Marca o último pagamento como validado
            System.out.println("Pagamento validado com sucesso para " + aluno.getNome());
        } else {
            System.out.println("Valor do pagamento inválido.");
        }
    }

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
}