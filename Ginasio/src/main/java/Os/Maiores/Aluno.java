package Os.Maiores;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.time.format.TextStyle;
import java.util.*;

import static Os.Maiores.Horario.formatarDiaSemana;

public class Aluno extends Utilizador {
    // Setter para a Subscricao, permite alterar a subscrição do aluno
    // Getter para a Subscricao
    @Setter
    @Getter
    private Subscricao subscricao;

    @Getter
    private List<Aula> aulas = new ArrayList<>();

    //TODO alterar o construtor
    public Aluno(JSONObject jsonObject, Subscricao subscricao) {
        super(jsonObject);
        this.subscricao = subscricao;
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
                System.out.println("== Agendar Sessões de Aulas ==");
                System.out.println(); // Verificar subscrição do aluno para saber se pode inscrever-se em aulas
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
                System.out.println("Deseja inscrever-se em alguma aula?");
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
                    //TODO
                    // Aqui pode-se implementar a lógica de inscrição ou chamar um mét0do para inscrever o aluno
                    // inscreverAlunoNaAula(aulaSelecionada);
                    System.out.println("Inscrição realizada com sucesso!");
                }
            }
            case 2 -> {
                GestaoGinasio.clearScreen();
                System.out.println("Aulas em que está inscrito");
                System.out.println(); // Mét0d0 que lista aulas em que o aluno está inscrito
                System.out.println(); // Met0do Perguntar se quer cancelar alguma inscrição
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

    //TODO
    // O que é que isto faz?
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
}
