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
import java.util.concurrent.atomic.AtomicBoolean;

import static com.ginasio.GestaoGinasio.logger;

public abstract class Utilizador {
    // Armazena contadores de ID por classe
    private static final Map<String, Integer> contadorIDPorClasse = new HashMap<>();
    // Getter e Setter para id
    @Getter
    @Setter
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

    //TODO
    // Mudança para static para permitir validação no início do programa. Boa prática?

    // Mét0do para ler e validar a opção escolhida
    public static int leOpcao(int maxOpcao) {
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

    // Mét0do que verifica permissões e direciona para agendamento de aula
    public void agendar() {
        if (this instanceof Recepcionista || this instanceof Aluno) {
            agendarAula();
        } else {
            System.out.println("Este utilizador não tem permissão para agendar aulas.");
        }
    }

    // Mét0do para agendar aula
    protected void agendarAula() {
        System.out.println("Aulas disponíveis");
        System.out.println();
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            if ((aula.getLimiteParticipantes() - aula.getAlunosInscritos().size()) > 0) {
                if (this instanceof Aluno) {
                    System.out.println(aula.aulaDetalhes());
                    System.out.println();
                } if (this instanceof Recepcionista) {
                    System.out.println(aula.aulaDetalhes());
                    System.out.print("Alunos Inscritos: ");
                    for (Aluno aluno : aula.getInscricoes()) {
                        System.out.print(aluno.getNome() + ", ");
                    }
                    System.out.println("\n");  // Nova linha após listar alunos
                }
            }
        }
        System.out.println();

        if (this instanceof Aluno) {
            System.out.println("Deseja inscrever-se em alguma destas aulas?");
        } else if (this instanceof Recepcionista) {
            System.out.println("Deseja inscrever um aluno em alguma destas aulas?");
        }

        System.out.println("1. Sim");
        System.out.println("2. Não");
        System.out.print("Escolha uma opção: ");

        int opcao2 = leOpcao(2);

        if (opcao2 == 2) {
            if (this instanceof Aluno) {
                ((Aluno) this).menuAluno();
            } else if (this instanceof Recepcionista) {
                ((Recepcionista) this).menuRecepcionista();
            }
            return;
        }

        System.out.println();
        System.out.print("Indique o ID da aula a agendar: ");
        VerificadorInputs verificador = new VerificadorInputs();
        String ID = verificador.verificaInputString();

        // AtomicBoolean para podermos aceder à variável dentro da função lambda
        AtomicBoolean aulaEncontrada = new AtomicBoolean(false);

        Aula aulaSelecionada = aulas.stream()
                .filter(aula -> {
                    boolean encontrado = aula.getIDAula().equals(ID);
                    if (encontrado) {
                        aulaEncontrada.set(true); // Define como true se a aula foi encontrada
                    }
                    return encontrado; // Retorna verdadeiro se a aula corresponde ao ID
                })
                .findFirst() // Obtém a primeira aula que corresponde ao filtro
                .orElse(null); // Retorna null se nenhuma aula for encontrada

        if (aulaEncontrada.get()) {
            System.out.println("Aula encontrada: " + Objects.requireNonNull(aulaSelecionada).aulaDetalhes());
        } else {
            System.out.println("Aula não encontrada!");
        }

        if (aulaEncontrada.get()) {
            System.out.println();
            System.out.println("Aula escolhida");
            System.out.println(aulaSelecionada.aulaDetalhes());
            System.out.println();

            if (this instanceof Aluno) {
                System.out.println("Confirma que pretende inscrever-se nesta aula de " + aulaSelecionada.getTipoAula().getNome() + "?");
            } else if (this instanceof Recepcionista) {
                System.out.println("Confirma que pretende inscrever o aluno nesta aula de " + aulaSelecionada.getTipoAula().getNome() + "?");
            }

            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");

            int opcao3 = leOpcao(2);

            if (opcao3 == 2) {
                if (this instanceof Aluno) {
                    ((Aluno) this).menuAluno();
                } else if (this instanceof Recepcionista) {
                    ((Recepcionista) this).menuRecepcionista();
                }
                return;
            }

            if (this instanceof Aluno) {
                inscricaoAula(aulaSelecionada, (Aluno) this);
            } else if (this instanceof Recepcionista) {
                Aluno alunoSelecionado = ((Recepcionista) this).selecionarAluno();
                if (alunoSelecionado != null) {
                    inscricaoAula(aulaSelecionada, alunoSelecionado);
                    //alunoSelecionado.adicionarAula(aulaSelecionada);
                }
            }
        }
    }

    // Mét0do para inscrição em aulas
    protected void inscricaoAula(Aula aula, Aluno aluno) {
        boolean subscricaoValida = verificarSubscricao(aula, aluno);
        boolean inscricaoValida = verificadorInscricao(aula, aluno);

        if (subscricaoValida && inscricaoValida) {
            aluno.adicionarAula(aula);  // Adiciona a aula à lista de aulas inscritas do aluno
            aula.inscreverAluno(aluno);  // Inscreve o aluno na lista de alunos inscritos da aula
            System.out.println("Inscrição realizada com sucesso na aula: " + aula.getIDAula() +
                    " | " + aula.getTipoAula().getNome() + ".");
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
    protected boolean verificarSubscricao(Aula aula, Aluno aluno) {
        Subscricao subscricaoDoAluno = aluno.getSubscricao();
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
                if (contarAulasInscritasNaSemana(dataAula, aluno) < 2) {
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
    protected boolean horaPonta(LocalTime inicio, LocalTime fim) {
        LocalTime pontaInicio = LocalTime.of(17, 0);
        LocalTime pontaFim = LocalTime.of(20, 0);
        return !inicio.isBefore(pontaInicio) && !fim.isAfter(pontaFim);
    }

    // Mét0do para contar numero de aulas inscritas por semana
    protected int contarAulasInscritasNaSemana(LocalDate dataReferencia, Aluno aluno) {

        LocalDate inicioDaSemana = dataReferencia.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate fimDaSemana = dataReferencia.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        long longretornado = aluno.getAulas().stream()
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
    protected LocalDate converterDayOfWeekParaLocalDate(DayOfWeek dia, LocalDate referencia) {
        LocalDate inicioDaSemana = referencia.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        return inicioDaSemana.plusDays(dia.getValue() - DayOfWeek.MONDAY.getValue());
    }

    // Mét0do para verificar se é possível a inscrição na aula com base no conflito de horários
    protected boolean verificadorInscricao(Aula novaAula, Aluno aluno) {
        // Verifica se o aluno já está inscrito nalguma aula que gere conflitos de horário
        for (Aula aulaInscrita : aluno.getAulas()) {
            if (aulaInscrita.getHorario().conflitoHorarios(novaAula.getHorario())) {
                System.out.println();
                System.out.println("Não é possível a inscrição na aula: " + novaAula.getTipoAula().getNome() +
                        " | ID: " + novaAula.getIDAula() +
                        " --> Conflito de horário com a aula: " + aulaInscrita.getTipoAula().getNome() +
                        " | ID: " + aulaInscrita.getIDAula());
                return false; // Há um conflito de horário
            }
        }
        return true;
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
    protected void marcarPresencas() {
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
                aulaSelecionada.assinalarPresenca(aluno, presente);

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

    // Mét0do para consulta de salário
    public void consultarSalario() {
        if (this instanceof Professor || this instanceof Recepcionista) {
            mostrarSalario();
        } else {
            System.out.println("Este utilizador não tem permissão para consultar salários.");
        }
    }

    // Méto0do que gera o processo de consulta de salário
    protected void mostrarSalario() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        double salarioBase = getSalarioBase();
        int numeroDeAlunos = ginasio.contarAlunos();
        double bonusSalarial = calcularBonusSalarial(numeroDeAlunos);
        double salarioFinal = salarioBase + bonusSalarial;

        System.out.println("Consulta de Salário");
        System.out.println();
        System.out.println("Salário bruto: " + salarioBase + "€ (base)");
        System.out.println("Bónus Salarial: " + bonusSalarial + "€");
        System.out.println("Salário final: " + salarioFinal + "€");
    }

    // Mét0do abstrato para obter o salário base
    protected abstract double getSalarioBase();

    // Mét0do para calcular bónus salarial
    protected double calcularBonusSalarial(int numeroDeAlunos) {
        return (numeroDeAlunos > 50) ? (numeroDeAlunos * 0.50) : 0;
    }

    // Mét0do que inicializa o mapa de contadores de ID (contadorIDPorClasse) para cada classe de Utilizador, garantindo que novos IDs gerados sejam únicos e sequenciais com base nos IDs existentes
    public static void inicializarContadorID(Collection<Utilizador> utilizadores) {
        for (Utilizador utilizador : utilizadores) {
            String className = utilizador.getClass().getSimpleName();
            String idStr = utilizador.getId().substring(1); // Remove o prefixo
            int id = Integer.parseInt(idStr);
            contadorIDPorClasse.merge(className, id, Integer::max);
        }
    }
}

