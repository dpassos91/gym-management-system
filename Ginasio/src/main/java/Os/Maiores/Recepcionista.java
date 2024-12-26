package Os.Maiores;

import org.json.JSONObject;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Recepcionista extends Utilizador {
    protected GestaoGinasio ginasio;

    public Recepcionista(String username, String password, String tipo, String nome, String NIF, GestaoGinasio ginasio, Scanner sc) {
        super(username, password, tipo, nome, NIF, sc);
        this.ginasio = ginasio;
    }

    public Recepcionista(JSONObject jsonObject, Scanner sc) {
        super(jsonObject, sc);
        this.ginasio = ginasio;
    }

    //TODO
    // Verificar no código t0do a necessidade de utilização de objecto macro ginasio

    // Mét0do EXPERIMENTAL para consulta de aulas mediante a classe
    @Override
    public void consultaGeralAulas() {
        //
        List<Aula> aulas = GestaoGinasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.toString());
            System.out.print("Alunos Inscritos: ");
            System.out.println();
            for (Aluno aluno : aula.getAlunosInscritos(GestaoGinasio.getInstance().getUtilizadorActual())) {
                System.out.print(aluno.getNome() + ", ");
            }
            System.out.println();  // Nova linha após listar alunos
        }
    }

    // Mét0do de Menu de Recepcionista
    public void menuRecepcionista(GestaoGinasio ginasio) {
        boolean continua = true;

        System.out.printf("Bem-vindo(a) %s!%n", this.getNome());
        System.out.println(GestaoGinasio.getInstance().getUtilizadorActual().getID());

        while (continua) {
            System.out.println("O que deseja fazer?");
            System.out.println("1. Gestão Utilizadores");
            System.out.println("2. Gestão Aulas");
            System.out.println("3. Gestão Financeira");
            System.out.println("4. Consultar Estatísticas");
            System.out.println("5. Alterar Password");
            System.out.println("6. Logout");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(sc, 6);

            switch (opcao) {
                case 1:
                    GestaoGinasio.clearScreen();
                    menuRecepcionistaMenuGestaoUtilizadores();
                    break;
                case 2:
                    GestaoGinasio.clearScreen();
                    menuRecepcionistaMenuGestaoAulas();
                    break;
                case 3:
                    GestaoGinasio.clearScreen();
                    //menuRecepcionistaMenuGestaoFinanceira();
                    System.out.println("O que deseja fazer?");
                    System.out.println("1. Receber Pagamentos"); // Mét0do para receber pagamentos
                    System.out.println("2. Consultar Salário"); // Mét0do com o valor base + 0.5€ p/ Aluno, se existirem mais de 50 alunos. Contar alunos e quando eles atingirem o valor actualizar o salário
                    System.out.println();
                    break;
                case 4:
                    GestaoGinasio.clearScreen();
                    //menuRecepcionistaMenuEstatísticas();
                    System.out.println("Que estatísticas deseja consultar?");
                    System.out.println("1. Top5 Aulas com mais presenças"); // Mét0do para aferir as aulas com maior presença: percorrer a lista de aulas, comparar número de presenças e contabilizar as 5 aulas com mais presenças
                    System.out.println("2. Top5 Aulas com menor presenças"); // Mét0do para aferir as aulas com menor presença: percorrer a lista de aulas, comparar número de presenças e contabilizar as 5 aulas com menos presenças
                    System.out.println("3. Lista Alunos que nunca participaram em Aulas"); // Mét0do para aferir alunos que nunca participaram em aulas: percorrer lista de alunos e listar quem nunca participou
                    System.out.println("4. Lista Alunos com mais presenças em Aulas"); // Mét0do para aferir alunos que participaram mais em aulas: percorrer lista de alunos e listar quem participou mais
                    System.out.println("5. Top5 Alunos com maior saldo em dívida"); // Mét0do para aferir alunos que participaram mais em aulas: percorrer lista de alunos e listar quem participou mais
                    System.out.println("6. Top5 Professores com mais horas de Aulas lecionadas"); // Mét0do para aferir professores com mais aulas lecionadas: percorrer lista de professores e listar quem deu mais aulas
                    System.out.println("7. Top5 Professores com menos horas de Aulas lecionadas"); // Mét0do para aferir professores com menos aulas lecionadas: percorrer lista de professores e listar quem deu menos aulas
                    System.out.println();
                    System.out.println("Consulta de Estatísticas em manutenção. Boas festas!");
                    break;
                case 5:
                    GestaoGinasio.clearScreen();
                    alterarPassword();
                    break;
                case 6:
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    continua = false; // Encerra o loop
                    continue; // Salta para a verificação final sem perguntar se quer continuar
            }

            // Condição para voltar ao início do menu ou para sair do programa
            System.out.println("\n" + GestaoGinasio.getInstance().getUtilizadorActual().getNome() + ", deseja efectuar mais alguma operação?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");
            int resposta = leOpcao(sc, 2);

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

    // Menu Gestão de Utilizadores
    public void menuRecepcionistaMenuGestaoUtilizadores() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Listar Alunos");
        System.out.println("2. Pesquisar Alunos");
        System.out.println("3. Gerir Alunos");
        System.out.println("4. Registo de Novos Utilizadores");
        System.out.println("5. Listar Professores");
        System.out.println("6. Actualizar Password Utilizadores");
        System.out.println("7. Voltar atrás");
        System.out.print("Escolha uma opção: ");


        int opcao = leOpcao(sc, 7);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                listarAlunos();
                break;
            case 2:
                GestaoGinasio.clearScreen();
                menuPesquisaNomeNIF();
                break;
            case 3:
                GestaoGinasio.clearScreen();
                menuGerirAlunos();
                break;
            case 4:
                GestaoGinasio.clearScreen();
                criarUtilizador();
                break;
            case 5:
                GestaoGinasio.clearScreen();
                listarProfs();
                break;
            case 6:
                GestaoGinasio.clearScreen();
                alterarPasswordUtilizadores();
                break;
            case 7:
                GestaoGinasio.clearScreen();
                menuRecepcionista(ginasio);
                break;
        }
    }

    // Mét0do para listar todos os alunos
    public void listarAlunos() {
        // Cria uma lista para armazenar apenas os objetos Aluno
        List<Aluno> alunosList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();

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
            info.add("ID: " + aluno.getID());
            info.add("Nome: " + aluno.getNome());
            info.add("NIF: " + aluno.getNIF());
            info.add("Username: " + aluno.getUsername());
            info.add("Password: " + aluno.getPassword());
            info.add("Tipo de Subscrição: " + aluno.getSubscricao().getNome());
            alunosInfo.add(info);
        }

        imprimirColunas(alunosInfo);

        // Imprimir total de alunos
        System.out.println();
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
                    System.out.printf("%-18s", info);
                }
                System.out.println();
            }
            coluna += 5;
            System.out.println(); // Espaço extra entre grupos de alunos
        }
    }

    // Mét0do Menu de Pesquisa de Alunos por nome ou NIF
    public void menuPesquisaNomeNIF() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Pesquisar aluno por nome");
        System.out.println("2. Pesquisar aluno por NIF");
        System.out.println("3. Voltar atrás");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 3);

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

    // Mét0d0 para listar alunos por nome
    public void listarAlunosNome() {
        listarAlunos();
        System.out.print("Digite o nome do aluno: ");

        String nome = sc.nextLine();
        boolean encontrado = false;

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();

        System.out.println();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno && nome.equals(utilizador.getNome())) {
                System.out.println("Nome: " + utilizador.getNome());
                System.out.println("NIF: " + utilizador.getNIF());
                System.out.println("Username: " + utilizador.getUsername());
                System.out.println("Password: " + utilizador.getPassword());
                System.out.println("Tipo de Subscrição: " + ((Aluno) utilizador).getSubscricao().getNome());
                System.out.println("ID: " + utilizador.getID());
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
        listarAlunos();
        System.out.print("Digite o NIF do aluno: ");

        String NIF = sc.nextLine();
        boolean encontrado = false;

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();

        System.out.println();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno && NIF.equals(utilizador.getNIF())) {
                if (NIF.equals(((Aluno) utilizador).getNIF())) {
                    System.out.println("Nome: " + utilizador.getNome());
                    System.out.println("NIF: " + utilizador.getNIF());
                    System.out.println("Username: " + utilizador.getUsername());
                    System.out.println("Password: " + utilizador.getPassword());
                    System.out.println("Tipo de Subscrição: " + ((Aluno) utilizador).getSubscricao().getNome());
                    System.out.println("ID: " + utilizador.getID());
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
    public void menuGerirAlunos() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Alterar subscrição de aluno");
        System.out.println("2. Alterar username de aluno");
        System.out.println("3. Cancelar conta de aluno");
        System.out.println("4. Voltar atrás");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 4);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                alterarSubscricao();
                break;
            case 2:
                GestaoGinasio.clearScreen();
                alterarUsernameAluno();
                break;
            case 3:
                GestaoGinasio.clearScreen();
                cancelarContaAluno();
                break;
            case 4:
                GestaoGinasio.clearScreen();
                menuRecepcionistaMenuGestaoUtilizadores();
                break;
        }
    }

    // Mét0do para alterar subscrição
    public void alterarSubscricao() {
        listarAlunos();
        System.out.print("Digite o ID do aluno cuja subscrição deseja alterar: ");
        String alunoID = sc.nextLine();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();
        Utilizador aluno = GestaoGinasio.getInstance().encontrarUtilizadorPorID(alunoID);
        System.out.println();
        if (aluno instanceof Aluno) {
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("NIF: " + aluno.getNIF());
            System.out.println("Username: " + aluno.getUsername());
            System.out.println("Password: " + aluno.getPassword());
            System.out.println("Tipo de Subscrição: " + ((Aluno) aluno).getSubscricao().getNome());
            System.out.println("ID: " + aluno.getID());

            // Listar as subscrições disponíveis
            ArrayList<Subscricao> subs = GestaoGinasio.getInstance().getSubs();
            System.out.println();
            System.out.println("Subscrições disponíveis:");
            for (int i = 0; i < subs.size(); i++) {
                System.out.println((i + 1) + ". " + subs.get(i).getNome());
            }

            // Solicitar escolha da nova subscrição
            System.out.println();
            System.out.print("Escolha a nova subscrição: ");
            int escolha = Integer.parseInt(sc.nextLine()); // Capturar possível NumberFormatException em produção
            if (escolha > 0 && escolha <= subs.size()) {
                ((Aluno) aluno).setSubscricao(subs.get(escolha - 1));
                System.out.println("Subscrição alterada com sucesso para: " + ((Aluno) aluno).getSubscricao().getNome());
            } else {
                System.out.println("Opção inválida.");
            }
        } else {
            System.out.println("Nenhum aluno encontrado com o ID fornecido.");
        }
    }

    // Mét0do para alterar username
    public void alterarUsernameAluno() {
        listarAlunos();
        System.out.print("Digite o ID do aluno cujo username deseja alterar: ");
        String alunoID = sc.nextLine();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();
        Utilizador aluno = GestaoGinasio.getInstance().encontrarUtilizadorPorID(alunoID);
        System.out.println();
        if (aluno instanceof Aluno) {
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("NIF: " + aluno.getNIF());
            System.out.println("Username atual: " + aluno.getUsername());
            System.out.println("Password: " + aluno.getPassword());
            System.out.println("Tipo de Subscrição: " + ((Aluno) aluno).getSubscricao().getNome());
            System.out.println("ID: " + aluno.getID());

            System.out.print("Digite o novo username: ");
            String novoUsername = sc.nextLine().trim();  // Obtém e trima o novo username

            // Verifica se o novo username já existe
            boolean existe = utilizadores.values().stream()
                    .anyMatch(user -> user.getUsername().equalsIgnoreCase(novoUsername));

            if (existe) {
                System.out.println("Erro: O username '" + novoUsername + "' já existe.");
            } else {
                // Atualiza o username
                aluno.setUsername(novoUsername);
                System.out.println("Username alterado com sucesso. Novo username: " + novoUsername);
            }
        } else {
            System.out.println("Nenhum aluno encontrado com o ID fornecido.");
        }
    }

    // Mét0do para cancelar conta de aluno
    public void cancelarContaAluno() {
        listarAlunos();
        System.out.print("Digite o username do aluno cuja conta deseja cancelar: ");
        String username = sc.nextLine();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();
        Utilizador aluno = utilizadores.get(username);
        System.out.println();
        if (aluno instanceof Aluno) {
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("NIF: " + aluno.getNIF());
            System.out.println("Username: " + aluno.getUsername());
            System.out.println("Password: " + aluno.getPassword());
            System.out.println("Tipo de Subscrição: " + ((Aluno) aluno).getSubscricao().getNome());
            System.out.println("ID: " + aluno.getID());

            System.out.println();
            System.out.println("Tem a certeza que deseja cancelar a conta deste aluno?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma das opções: ");

            int opcao = leOpcao(sc, 2);

            if (opcao == 1) {
                utilizadores.remove(username);
                System.out.println("Conta cancelada com sucesso.");
                if (!utilizadores.containsKey(username)) {
                    System.out.println("O aluno foi removido com sucesso.");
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

    // Mét0do para criar Utilizador
    public void criarUtilizador() {
        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();

        System.out.print("Introduza o nome do Utilizador: ");
        String nome = sc.nextLine();
        System.out.print("Introduza o NIF do Utilizador: ");
        String NIF = sc.nextLine();

        String username;
        while (true) {
            System.out.print("Escolha um username para o Utilizador: ");
            username = sc.nextLine();
            if (!utilizadores.containsKey(username)) {
                break;
            }
            System.out.println("Erro: O username '" + username + "' já existe. Escolha outro.");
        }

        System.out.print("Escolha uma password para o Utilizador: ");
        String password = sc.nextLine();

        System.out.println("Que tipo de utilizador deseja criar?");
        System.out.println("1. Aluno");
        System.out.println("2. Professor");
        System.out.println("3. Recepcionista");
        System.out.print("Escolha uma opção: ");
        int opcao = leOpcao(sc, 3);

        Utilizador novoUtilizador = null;

        switch (opcao) {
            case 1:
                ArrayList<Subscricao> subs = GestaoGinasio.getInstance().getSubs();
                System.out.println("Subscrições disponíveis:");
                for (int i = 0; i < subs.size(); i++) {
                    System.out.println((i + 1) + ". " + subs.get(i).getNome());
                }
                System.out.print("Escolha o tipo de subscrição: ");
                int escolha = Integer.parseInt(sc.nextLine()); // Capturar possível NumberFormatException em produção
                if (escolha > 0 && escolha <= subs.size()) {
                    Subscricao subEscolhida = subs.get(escolha - 1);
                    novoUtilizador = new Aluno(username, password, "aluno", nome, NIF, subEscolhida, ginasio, sc);
                } else {
                    System.out.println("Opção inválida de subscrição.");
                    return;
                }
                break;
            case 2:
                novoUtilizador = new Professor(username, password, "professor", nome, NIF, ginasio, sc);
                break;
            case 3:
                novoUtilizador = new Recepcionista(username, password, "recepcionista", nome, NIF, ginasio, sc);
                break;
            default:
                System.out.println("Opção inválida.");
                return;
        }

        ginasio.adicionarUtilizador(novoUtilizador);
        System.out.println("Utilizador adicionado com sucesso!");
    }

    // Mét0do para listar todos os Profs
    public void listarProfs() {
        // Cria uma lista para armazenar apenas os objetos Professor
        List<Professor> profsList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o professor
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();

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
            info.add("Password: " + professor.getPassword());
            info.add("ID: " + professor.getID());
            profsInfo.add(info);
        }

        imprimirColunas(profsInfo);

        // Imprimir total de professores
        System.out.println();
        System.out.println("Total de professores: " + utilizadores.values().stream()
                .filter(u -> u instanceof Professor)
                .count());
    }

    // Mét0d0 para alterar password de outros utilizadores
    public void alterarPasswordUtilizadores() {
        listarAlunos();
        System.out.print("Digite o username do utilizador cuja conta deseja alterar a password: ");
        String username = sc.nextLine();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = GestaoGinasio.getInstance().getUtilizadores();
        Utilizador utilizador = utilizadores.get(username);
        System.out.println();
        if (utilizador instanceof Aluno) {
            System.out.println("Nome: " + utilizador.getNome());
            System.out.println("NIF: " + utilizador.getNIF());
            System.out.println("Username: " + utilizador.getUsername());
            System.out.println("Password: " + utilizador.getPassword());
            System.out.println("ID: " + utilizador.getID());
            System.out.println("Tipo de Subscrição: " + ((Aluno) utilizador).getSubscricao().getNome());
        }
        if (utilizador instanceof Professor) {
            System.out.println("Nome: " + utilizador.getNome());
            System.out.println("NIF: " + utilizador.getNIF());
            System.out.println("Username: " + utilizador.getUsername());
            System.out.println("Password: " + utilizador.getPassword());
            System.out.println("ID: " + utilizador.getID());
        }
        if (utilizador instanceof Recepcionista) {
            System.out.println("Nome: " + utilizador.getNome());
            System.out.println("NIF: " + utilizador.getNIF());
            System.out.println("Username: " + utilizador.getUsername());
            System.out.println("Password: " + utilizador.getPassword());
            System.out.println("ID: " + utilizador.getID());
        }

        // Escolher uma nova password
        System.out.println();
        System.out.print("Escolha uma nova password: ");
        String novaPassword = sc.nextLine();

        // Confirmar escolha da password
        System.out.print("Confirme a nova password. Esta password deve ser igual à nova password que acabou de introduzir: ");
        String confirmaPassword = sc.nextLine();

        if (novaPassword.equals(confirmaPassword)) {
            utilizador.setPassword(novaPassword);
            System.out.println("Password alterada com sucesso!");
        } else {
            System.out.println("As passwords introduzidas não são coincidentes");
        }
    }

    // Mét0do Menu de Gestão de Aulas
    public void menuRecepcionistaMenuGestaoAulas() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Gerir Aulas");
        System.out.println("2. Gerir Presenças"); // Mét0do para marcar presenças, tem que aceder aos arrays de alunos inscritos em cada aulas
        System.out.println("3. Consulta Geral de Aulas"); // Mét0do para consultar todas as aulas, professores associados e alunos inscritos
        System.out.println("4. Agendar Sessões de Aulas"); // Mét0do para agendar aulas para alunos, tem que saber qual o aluno (talvez pesquisar pelo nome exibir ID e usar o ID para marcar a aula
        System.out.println("5. Voltar atrás");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 5);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                menuGerirAulas();
                break;
            case 2:
                GestaoGinasio.clearScreen();
                System.out.println("Gestão de presenças em manutenção");
                break;
            case 3:
                GestaoGinasio.clearScreen();
                consultaGeralAulas();
                break;
            case 4:
                GestaoGinasio.clearScreen();
                System.out.println("Agendamento de sessões em manutenção");
                break;
            case 5:
                GestaoGinasio.clearScreen();
                menuRecepcionista(ginasio);
                break;
        }
    }

    // Mét0do Menu Gerir Aulas (Criar + Cancelar Aulas)
    public void menuGerirAulas() {
        System.out.println("O que deseja fazer?");
        System.out.println("1. Criar aula");
        System.out.println("2. Cancelar aula");
        System.out.println("3. Voltar atrás");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 3);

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
                menuRecepcionistaMenuGestaoAulas();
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

        int opcao = leOpcao(sc, 2);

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

        //Adiciona o horário à lista de horários após a verificação
        GestaoGinasio.getInstance().getHorarios().add(horario);

        // Criar o tipo de aula
        TipoAula tipoAula = criarTipoAula();
        if (tipoAula == null) {
            GestaoGinasio.clearScreen();
            menuGerirAulas();
            return;
        }

        // Adicionar o tipo de aula ao arraylist dos tipos de aula
        GestaoGinasio.getInstance().getTipoAulas().add(tipoAula);

        // Associar um professor a cada aula
        String professorID = associarProfessor(horario);
        Professor professor;

        //TODO TERMINAR
        GestaoGinasio.getInstance().getUtilizadores().values().stream().findFirst(utilizador -> (Professor) utilizador);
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
            while (!sc.hasNextInt()) {
                System.out.println("Isso não é um número válido. Por favor, insira um número.");
                sc.next(); // Limpa a entrada incorreta do scanner
            }
            limiteParticipantes = sc.nextInt();
            if (limiteParticipantes < 10 || limiteParticipantes > 30) {
                System.out.println("Por favor, insira um número entre 10 e 30.");
            }
        } while (limiteParticipantes < 10 || limiteParticipantes > 30);

        // Criar aula
        GestaoGinasio.getInstance().getAulas().add(new Aula(horario, tipoAula, , limiteParticipantes));

        System.out.println();
        System.out.print("Aula criada com sucesso!");
    }

    //TODO
    // Designar uma regra que diz que as aulas devem começar às horas certas, 09h00, 13h00, etc
    // LocalTime horaFim = LocalTime.of(inicioAula,0).plusHours(1L); - O "L" representa long porque o plusHours é long.

    //TODO
    // DÚVIDA
    // A mesma questão para os minutos do fim. Da forma como está implementado neste momento apenas assume aulas de 1h.

    // Mét0do complementar para criar horario (parâmetro de aula)
    public Horario criarHorario() {
        // Escolha de dia
        System.out.println();
        System.out.println("HORÁRIO");
        System.out.println();
        System.out.println("Em que dia da semana se vai realizar a aula?");
        System.out.println("1. Segunda-feira | 2. Terça-feira | 3. Quarta-feira");
        System.out.println("4. Quinta-feira | 5. Sexta-feira | 6. Sábado");
        System.out.println("7. Domingo");
        System.out.println("8. Voltar atrás");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 8);

        if (opcao == 8) {
            GestaoGinasio.clearScreen();
            //menuGerirAulas();
            return null;
        }

        // Parâmetro DayOfWeek diaSemana
        DayOfWeek dia = DayOfWeek.of(opcao);

        // Escolha de hora de início
        System.out.println();
        System.out.println("As aulas devem começar entre as 7h e as 21h.");
        System.out.print("Defina a hora do ínicio da aula: ");
        int inicioAula = leHoraAula(sc);

        // DÚVIDA
        // Valerá a pena permitir a definição de de minutos de início e fim de aula ou assumimos sempre como 0?

        // Parâmetro LocalTime horaInicio
        LocalTime horaInicio = LocalTime.of(inicioAula, 0);

        // Escolha de hora de fim
        System.out.println();
        System.out.println("As aulas não podem exceder os 60 minutos de duração.");
        System.out.print("Por favor, defina hora do final da aula: ");
        int fimAula = leHoraAula(sc);

        // Verificação para duração máxima da aula + verificação que aula não pode acabar antes de ter começado
        while (fimAula < inicioAula || (fimAula - inicioAula) > 1) {
            if (fimAula < inicioAula) {
                System.out.println("A hora de fim não pode ser posterior à hora de início.");
                System.out.print("Por favor, insira uma hora de final válida: ");
                fimAula = sc.nextInt();
            }
            if ((fimAula - inicioAula) > 1) {
                System.out.println("As aulas não podem exceder os 60 minutos de duração.");
                System.out.print("Por favor, insira uma hora de final válida: ");
                fimAula = sc.nextInt();
            }
        }

        // Parâmetro LocalTime fimAula
        LocalTime horaFim = LocalTime.of(fimAula, 0);

        // DÚVIDA
        // A mesma questão para os minutos do fim. Da forma como está implementado neste momento apenas assume aulas de 1h.

        // Escolha de data de início da aula
        // Escolha de mês de início
        System.out.println();
        System.out.println("As aulas podem ocorrer entre Janeiro e Dezembro.");
        System.out.println();
        System.out.println("1. Janeiro | 2. Fevereiro | 3. Março | 4. Abril");
        System.out.println("5. Maio | 6. Junho | 7. Julho | 8. Agosto");
        System.out.println("9. Setembro | 10. Outubro | 11. Novembro | 12. Dezembro");
        System.out.print("Defina o mês de início da aula, escolhendo um dos números acima disponibilizados: ");
        int mesInicioAula = sc.nextInt();

        while (mesInicioAula < 1 || mesInicioAula > 12) {
            System.out.println("O mês escolhido não existe.");
            System.out.print("Por favor, escolha apenas entre 1 e 12: ");
            mesInicioAula = sc.nextInt();
        }

        // Escolha de dia de início
        System.out.println();
        System.out.print("Escolha um dia para o início da aula: ");
        int diaInicioAula = sc.nextInt();

        while (diaInicioAula < 1 || diaInicioAula > 31) {
            System.out.println("O dia escolhido não existe");
            System.out.print("Por favor, escolha apenas entre 1 e 31: ");
            diaInicioAula = sc.nextInt();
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
        int mesFinalAula = sc.nextInt();

        while (mesFinalAula < 1 || mesFinalAula > 12) {
            System.out.println("O mês escolhido não existe.");
            System.out.print("Por favor, escolha apenas entre 1 e 12: ");
            mesFinalAula = sc.nextInt();
        }

        // Escolha de dia de fim
        System.out.println();
        System.out.print("Escolha um dia para o final da aula: ");
        int diaFinalAula = sc.nextInt();

        while (diaFinalAula < 1 || diaFinalAula > 31) {
            System.out.println("O dia escolhido não existe");
            System.out.print("Por favor, escolha apenas entre 1 e 31: ");
            diaFinalAula = sc.nextInt();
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
        System.out.println();
        System.out.println("Deseja prosseguir?");
        System.out.println("1. Sim");
        System.out.println("2. Nao");
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 2);

        if (opcao == 2) {
            GestaoGinasio.clearScreen();
            return null;
        }
        System.out.println();
        System.out.println("TIPO DE AULA");
        System.out.println();
        System.out.print("Defina o nome da Aula: ");
        String nomeAula = sc.next();

        // LIMITAR TIPOS DE AULA?

        System.out.println();
        System.out.print("Adicione uma descrição breve da aula: ");
        String descricaoBreve = sc.next();

        System.out.println();
        System.out.println("Graus de intensidade de aula");
        System.out.println("1. Acessível | 2. Moderado | 3. Desafiante | 4. Intensivo");
        System.out.println();
        System.out.print("Defina a intensidade da aula: ");

        int escolhaIntensidade = leOpcao(sc, 4);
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

        int opcao = leOpcao(sc, 2);

        if (opcao == 2) {
            GestaoGinasio.clearScreen();
            return null;
        }

        List<Professor> professoresDisponiveis = new ArrayList<>();

        // Este código utiliza a Stream API para buscar um objeto do tipo Professor entre os utilizadores do sistema.
        // Ele filtra os utilizadores que são instâncias de Professor e, em seguida, verifica se não existem aulas existentes
        // que conflitam com um novo horário usando noneMatch().
        // O resultado é um Optional<Professor>, que pode conter um professor disponível ou estar vazio.
        // Se um professor disponível for encontrado, ele é adicionado à lista 'professoresDisponiveis'.
        Optional<Professor> professorOptional = GestaoGinasio.getInstance().getUtilizadores().values().stream()
                .filter(utilizador -> utilizador instanceof Professor)
                .map(utilizador -> (Professor) utilizador)
                .filter(prof ->
                        GestaoGinasio.getInstance().getAulas().stream()
                                .noneMatch(aulaExistente ->
                                        aulaExistente.getProfessor().getID().equals(prof.getID()) &&
                                                horariosConflitam(aulaExistente.getHorario(), novoHorario)))
                .findFirst();

        professorOptional.ifPresent(professoresDisponiveis::add);

        // Listar e escolher o professor
        if (!professoresDisponiveis.isEmpty()) {

            //TODO
            // Verificar este compare!!
            // Ordenar professores por nome de forma alfabética
            Collections.sort(professoresDisponiveis, new Comparator<Professor>() {
                @Override
                public int compare(Professor p1, Professor p2) {
                    return p1.getNome().compareTo(p2.getNome());
                }
            });

            System.out.println("Professores disponíveis:");
            for (Professor professor : professoresDisponiveis) {
                System.out.println("ID: " + professor.getID() + " - Nome: " + professor.getNome());
            }

            // Solicitar professor escolhido
            String profID;
            boolean professorSelecionado = false;
            while (!professorSelecionado) {
                System.out.print("Digite o ID do professor escolhido: ");
                profID = sc.next();

                for (Professor professor : professoresDisponiveis) {
                    if (professor.getID().equals(profID)) {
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

    // Mét0do para aferir se os horários são compatíveis
    private boolean horariosConflitam(Horario h1, Horario h2) {
        if (h1.getDiaSemana() != h2.getDiaSemana()) return false;
        return !h1.getHoraFim().isBefore(h2.getHoraInicio()) && !h1.getHoraInicio().isAfter(h2.getHoraFim());
    }

    // Mét0do para cancelar aula
    public void cancelarAula() {
        consultaGeralAulas();
        System.out.println();

        // Solicitar aula escolhida
        String aulaID;
        boolean aulaSelecionada = false;
        while (!aulaSelecionada) {
            System.out.print("Digite o ID da aula que deseja cancelar: ");
            aulaID = sc.next();

            for (Aula aula : GestaoGinasio.getInstance().getAulas()) {
                if (aula.getIDAula().equals(aulaID)) {
                    ginasio.getAulas().remove(aula);
                    System.out.println("Aula removida com sucesso!");
                    aulaSelecionada = true;
                }

                if (!aulaSelecionada) {
                    System.out.println("ID de aula inválido. Por favor, tente novamente.");
                }
            }
        }
    }

    // Mét0do para marcar presenças na aula
    public void marcarPresencas() {

    }

}
