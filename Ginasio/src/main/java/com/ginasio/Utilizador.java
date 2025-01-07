package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.util.*;

import static com.ginasio.GestaoGinasio.logger;

public abstract class Utilizador {
    // Armazena contadores de ID por classe
    private static final Map<String, Integer> contadorIDPorClasse = new HashMap<>();
    // Getter para id
    @Getter
    private String id;
    // Getter e Setter para username
    @Getter
    @Setter
    private String username;
    // Getter e Setter para password
    @Getter
    @Setter
    private String password;
    // Getter para tipo de utilizador
    @Getter
    private String tipo;
    // Getter para nome
    @Getter
    private String nome;
    // Getter para NIF
    @Getter
    private int NIF;

    public Utilizador(JSONObject jsonObject) {
        this.username = jsonObject.getString("username");
        this.password = jsonObject.getString("password");
        this.tipo = jsonObject.getString("tipo");
        this.nome = jsonObject.getString("nome");
        this.NIF = jsonObject.getInt("NIF");
        // Gera um ID para o utilizador, quando é novo. Se não for novo, lê o "id" dos ficheiros json.
        this.id = (jsonObject.has("id") && !jsonObject.isNull("id")) ? jsonObject.getString("id") : gerarID();
    }

    // Mét0do que gera um ID único baseado no tipo de classe
    protected synchronized String gerarID() {
        String className = getClass().getSimpleName();
        // Incrementa o contador para a classe
        int novoId = contadorIDPorClasse.getOrDefault(className, 0) + 1;
        contadorIDPorClasse.put(className, novoId);

        String prefix = className.substring(0, 1).toUpperCase();
        return prefix + String.format("%03d", novoId);
    }

    // Mét0do para ler e validar a opção escolhida
    public int leOpcao(int maxOpcao) {
        int opcao;
        while (true) {
            try {
                opcao = new VerificadorInputs().verificaInputInt();
                if (opcao >= 1 && opcao <= maxOpcao) {
                    return opcao;
                } else {
                    System.out.println("Opção inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ":");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ":");
                //sc.nextLine();  // Descarta a entrada incorreta
            }
        }
    }

    // Mét0do para ler e validar horas
    public int leHoraAula() {
        int hora = 0;
        boolean entradaValida = false;

        while (!entradaValida) {
            try {
                hora = new VerificadorInputs().verificaInputInt();
                ;  // Tenta ler a entrada como um inteiro
                if (hora >= 7 && hora <= 21) {
                    entradaValida = true;  // A entrada é válida, sai do loop
                } else {
                    // A hora está fora do intervalo permitido
                    System.out.println("Hora escolhida inválida! As aulas ocorrem entre as 7h e as 21h.");
                    System.out.print("Por favor, insira uma hora válida: ");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida.");
                System.out.print("Por favor, insira uma hora válida: ");
            }
        }
        return hora;
    }

    // Mét0do abstrato de consulta de aulas (diferente entre Aluno e Professor/Recepcionista)
    public abstract void consultaGeralAulas();

    // Mét0do para alteração de própria password
    public void alterarPassword() {
        System.out.print("Digite a sua password atual: ");
        Scanner scanner = Ginasio.getInstance().getScanner();
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        try {
            String password = verificadorInputs.verificaInputString();

            // Confirmação da password atual
            if (password.equals(Encriptacao.desencriptaPassword(this.password))) {
                System.out.println("Password atual confirmada.");
                System.out.print("Digite a sua nova password: ");
                String novaPassword = verificadorInputs.verificaInputString();

                // Confirmação nova password
                System.out.print("Confirme a nova password: ");
                String confirmaPassword = verificadorInputs.verificaInputString();
                if (novaPassword.equals(confirmaPassword)) {
                    this.password = Encriptacao.encriptaPassword(novaPassword);
                    System.out.println("Password alterada com sucesso.");
                    logger.info("Password do user %s alterada com sucesso.".formatted(this.getUsername()));
                } else {
                    System.out.println("As passwords introduzidas não são coincidentes.");
                }
            } else {
                System.out.println("Password atual incorreta.");
            }
        } catch (Exception e) {
            logger.error("Erro ao ler da consola", e);
            throw new RuntimeException("Erro ao tentar alterar a password.", e);
        }
    }

    // Mét0do que verifica permissões e direciona para marcação de presença
    public void presencas() {
        if (this instanceof Professor || this instanceof Recepcionista) {
            marcarPresencas();
        } else {
            System.out.println("Este utilizador não tem permissão para marcar presenças.");
        }
    }

    // Mét0do que gere o processo de marcação de presenças numa aula específica
    public void marcarPresencas() {
        consultaGeralAulas();
        System.out.print("Digite o ID da aula que deseja marcar presenças: ");
        String ID = new VerificadorInputs().verificaInputString();

        // Verificação de ID de aula fornecido existe
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        boolean aulaEncontrada = false;
        Aula aulaSelecionada = null;

        for (Aula aula : aulas) {
            if (aula.getIDAula().equals(ID)) {
                aulaEncontrada = true;
                aulaSelecionada = aula;
                break;
            }
        }

        // Caso não encontre o ID da aula fornecido
        if (!aulaEncontrada) {
            System.out.println("ID de aula não encontrado. Por favor, escolha outra aula!");
        }

        // Caso encontre o ID da aula fornecido
        if (aulaEncontrada) {
            System.out.println("Aula escolhida");
            System.out.println(aulaSelecionada.aulaDetalhes());
            System.out.println();
            System.out.println("Confirma que pretende marcar presenças nesta aula de " + aulaSelecionada.getTipoAula().getNome() + "?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(2);

            if (opcao == 2) {
                if (this instanceof Recepcionista) {
                    ((Recepcionista) this).menuRecepcionista();
                } else if (this instanceof Professor) {
                    ((Professor) this).menuProfessor();
                }
                return;
            }

            // Mét0do para marcar presença numa aula
            List<Aluno> alunosInscritos = aulaSelecionada.getAlunosInscritos();

            if (alunosInscritos.isEmpty()) {
                System.out.println("Não há alunos inscritos nesta aula.");
                return;
            }

            System.out.println();
            System.out.println("Lista de alunos inscritos:");
            for (Aluno aluno : alunosInscritos) {
                System.out.println("Aluno: " + aluno.getNome() + " | ID: " + aluno.getId());
                System.out.println("O aluno está presente?");
                System.out.println("1. Sim");
                System.out.println("2. Não");
                System.out.print("Escolha uma opção: ");

                int opcaoPresenca = leOpcao(2);

                boolean presente = (opcaoPresenca == 1);
                aulaSelecionada.marcarPresenca(aluno, presente);

                System.out.println(aluno.getNome() + " marcado como " + (presente ? "presente" : "ausente"));
                System.out.println();
            }

            System.out.println("Presenças marcadas com sucesso!");
        }
    }

    // Mét0do que retorna a representação em string do objeto Utilizador
    @Override
    public String toString() {
        return "Utilizador{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                ", tipo='" + tipo + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}

