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

/**
 * Classe Utilizador que define as propriedades e os mét0dos comuns a todos os utilizadores do sistema.<br>
 * <p>
 * É a classe base para diferentes tipos de utilizadores, como Aluno, Professor e Rececionista.<br>
 */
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

    /**
     * Constrói um novo objeto Utilizador ao analisar o JSONObject fornecido.<br><br>
     * <p>
     * Inicializa os campos username, password, tipo, nome e NIF com os valores correspondentes
     * presentes no objeto JSON. Caso o objeto JSON contenha um campo "id", este é utilizado
     * para definir o id; caso contrário, é gerado um novo id único.<br>
     *
     * @param jsonObject O JSONObject que contém os dados do utilizador, incluindo chaves como "username", "password", "tipo", "nome", "NIF" e, opcionalmente, "id".<br>
     */
    public Utilizador(JSONObject jsonObject) {
        this.username = jsonObject.getString("username");
        this.password = jsonObject.getString("password");
        this.tipo = jsonObject.getString("tipo");
        this.nome = jsonObject.getString("nome");
        this.NIF = jsonObject.getInt("NIF");
        // Gera um ID para o utilizador, quando é novo. Se não for novo, lê o "id" dos ficheiros json.
        this.id = (jsonObject.has("id") && !jsonObject.isNull("id")) ? jsonObject.getString("id") : gerarID();
    }

    /**
     * Gera um identificador único para uma instância de classe.<br><br>
     * <p>
     * O identificador é composto por uma letra inicial, correspondente à primeira letra
     * do nome da classe, seguida por um número sequencial formatado com 3 dígitos.<br>
     * Este mét0do é sincronizado para garantir exclusividade e evitar colisões durante
     * a geração de IDs em ambientes multithread.<br>
     *
     * @return Uma string que representa o ID único gerado, no formato "XYYY", onde "X" é a inicial do nome da classe e "YYY" é o número sequencial.<br>
     */
    // Mét0do que gera um ID único baseado no tipo de classe
    protected synchronized String gerarID() {
        String className = getClass().getSimpleName();
        // Incrementa o contador para a classe
        int novoId = contadorIDPorClasse.getOrDefault(className, 0) + 1;
        contadorIDPorClasse.put(className, novoId);

        String prefix = className.substring(0, 1).toUpperCase();
        return prefix + String.format("%03d", novoId);
    }

    /**
     * Lê e valida uma opção escolhida, garantindo que esteja dentro de um intervalo válido.<br>
     * <p>
     * Este mét0do solicita ao utilizador que insira um número inteiro, compreendido entre 1 e o valor máximo especificado, e valida essa entrada. Caso o valor esteja fora do intervalo ou seja inválido, será solicitado ao utilizador que insira novamente.<br>
     *
     * @param maxOpcao O valor máximo permitido para a opção escolhida (deve ser maior ou igual a 1).<br>
     * @return Um número inteiro que representa uma opção válida dentro do intervalo [1, maxOpcao].<br>
     */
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

    /**
     * Lê e valida uma hora de entrada para um horário de aula, garantindo que a hora esteja dentro<br>
     * do intervalo permitido de 7 a 21, inclusive.<br>
     * <p>
     * Este mét0do solicita continuamente ao utilizador que insira uma hora até que um número inteiro válido dentro do intervalo definido seja fornecido. Caso o valor introduzido seja inválido ou esteja fora do intervalo, uma mensagem de erro é exibida e o utilizador é solicitado novamente.<br>
     *
     * @return A hora validada como um número inteiro dentro do intervalo [7, 21].<br>
     */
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

    /**
     * Mét0do abstrato para realizar a consulta geral de aulas.<br><br>
     * <p>
     * Este mét0do é implementado de forma específica por subclasses,<br>
     * dependendo do tipo de Utilizador (Aluno, Professor ou Rececionista).<br>
     * Define a lógica para exibir informações sobre aulas<br>
     * que variam conforme as permissões e responsabilidades<br>
     * atribuídas ao tipo de utilizador.<br>
     */
    // Mét0do abstrato de consulta de aulas (diferente entre Aluno e Professor/Recepcionista)
    public abstract void consultaGeralAulas();

    // TODO Não está a gravar a nova password


    /**
     * Mét0do para permitir que o utilizador altere a sua palavra-passe atual.<br><br>
     * <p>
     * Este mét0do verifica a palavra-passe existente do utilizador antes de permitir
     * que introduza uma nova palavra-passe. O utilizador deve confirmar a nova palavra-passe
     * para que esta seja atualizada. Se a palavra-passe atual estiver incorreta ou
     * se a confirmação da nova palavra-passe não coincidir, o processo de alteração
     * da palavra-passe será interrompido.<br><br>
     * <p>
     * Operações principais:<br>
     * - Solicita ao utilizador que introduza a sua palavra-passe atual.<br>
     * - Valida a palavra-passe atual fornecida em comparação com a palavra-passe armazenada e desencriptada.<br>
     * - Permite que o utilizador introduza e confirme uma nova palavra-passe caso a atual seja validada.<br>
     * - Encripta e guarda a nova palavra-passe caso a confirmação seja bem-sucedida.<br>
     * - Regista mensagens de sucesso após uma atualização válida da palavra-passe ou erros em caso de problemas.<br>
     * <p>
     * Tratamento de exceções:<br>
     * - Captura e regista exceções em tempo de execução caso ocorram erros ao ler a entrada da consola.<br>
     * <p>
     * Pré-condições:<br>
     * - A palavra-passe existente deve coincidir com a palavra-passe armazenada (após desencriptação).<br>
     * - A nova palavra-passe e a sua confirmação devem coincidir para que a atualização ocorra.<br><br>
     * <p>
     * Pós-condições:<br>
     * - Atualiza a palavra-passe armazenada do utilizador com a nova palavra-passe encriptada
     * após uma verificação bem-sucedida.<br>
     */

    // Mét0do para alteração de própria password
    public void alterarPassword() {
        GestaoGinasio.clearScreen();
        System.out.println("ALTERAR PASSWORD\n");
        System.out.print("Digite a sua password atual: ");
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        try {
            String password = verificadorInputs.verificaInputString();

            // Confirmação da password atual
            if (password.equals(Encriptacao.desencriptaPassword(this.password))) {
                System.out.println("Password atual confirmada.\n");
                System.out.print("Digite a sua nova password: ");
                String novaPassword = verificadorInputs.verificaInputString();

                // Confirmação nova password
                System.out.println();
                System.out.print("Confirme a nova password: ");
                String confirmaPassword = verificadorInputs.verificaInputString();
                if (novaPassword.equals(confirmaPassword)) {
                    this.password = Encriptacao.encriptaPassword(novaPassword);
                    System.out.println("\nPassword alterada com sucesso.");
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

    /**
     * Gere o agendamento de uma aula verificando as permissões do utilizador.<br><br>
     * <p>
     * Se o utilizador for uma instância de Rececionista ou Aluno,
     * delega a tarefa de agendamento ao mét0do agendarAula.<br>
     * Caso contrário, exibe uma mensagem indicando permissões insuficientes.<br>
     */
    // Mét0do que verifica permissões e direciona para agendamento de aula
    public void agendar() {
        if (this instanceof Recepcionista || this instanceof Aluno) {
            agendarAula();
        } else {
            System.out.println("Este utilizador não tem permissão para agendar aulas.");
        }
    }

    /**
     * Mét0do utilizado para agendar uma aula para um aluno ou através de uma rececionista.<br><br>
     * <p>
     * Este mét0do exibe as aulas disponíveis, permite selecionar uma aula pelo ID e inscreve
     * o aluno na aula escolhida, caso haja disponibilidade. A lógica ajusta-se para diferentes
     * tipos de utilizadores (Aluno ou Rececionista).<br><br>
     * <p>
     * O processo inclui:<br>
     * - Listagem de todas as aulas disponíveis com limite de participantes ainda não atingido.<br>
     * - Seleção de uma aula pelo ID fornecido.<br>
     * - Verificação se a aula existe e confirmação da escolha.<br>
     * - Registo do aluno na aula selecionada.<br><br>
     * <p>
     * Comportamento:<br>
     * - Se o utilizador é uma instância da classe Aluno, este será inscrito diretamente na aula selecionada.<br>
     * - Se o utilizador é uma instância da classe Rececionista, é necessário selecionar um aluno para ser inscrito na aula escolhida.<br>
     * <p>
     * Caso a aula com o ID fornecido não seja encontrada, será exibida uma mensagem apropriada.<br>
     */
    // Mét0do para agendar aula
    protected void agendarAula() {
        GestaoGinasio.clearScreen();
        System.out.println("AGENDAR AULA\n");
        System.out.println("Aulas disponíveis\n");
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            if ((aula.getLimiteParticipantes() - aula.getAlunosInscritos().size()) > 0) {
                if (this instanceof Aluno) {
                    System.out.println(aula.aulaDetalhes());
                    System.out.println();
                }
                if (this instanceof Recepcionista) {
                    System.out.println(aula.aulaDetalhes());
                    System.out.print("Alunos Inscritos: ");
                    for (Aluno aluno : aula.getInscricoes()) {
                        System.out.print(aluno.getNome() + ", ");
                    }
                    System.out.println("\n");  // Nova linha após listar alunos
                }
            }
        }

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
                inscricaoAula(aulaSelecionada, (Aluno) this);
            } else if (this instanceof Recepcionista) {
                Aluno alunoSelecionado = ((Recepcionista) this).selecionarAluno();
                if (alunoSelecionado != null) {
                    inscricaoAula(aulaSelecionada, alunoSelecionado);
                }
            }

            //System.out.println("Inscrição na aula " + aulaSelecionada.getIDAula() + " realizada com sucesso!");
        }
    }

    /**
     * Mét0do para realizar a inscrição de um aluno numa aula, verificando previamente<br>
     * se a subscrição e a compatibilidade de horários são válidas.<br><br>
     *
     * @param aula  A aula na qual o aluno pretende inscrever-se.<br>
     * @param aluno O aluno que pretende inscrever-se na aula.<br>
     */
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

    /**
     * Verifica o tipo de subscrição do aluno e determina se é permitido inscrever-se numa<br>
     * aula com base nas restrições da subscrição específica.<br><br>
     *
     * @param aula  A aula para a qual a inscrição está a ser verificada.<br>
     * @param aluno O aluno cuja subscrição será verificada.<br>
     * @return true se o aluno pode inscrever-se na aula com base na sua subscrição,
     * false caso contrário.<br>
     */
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
        return false;
    }

    /**
     * Determina se o intervalo de tempo especificado está dentro do horário de pico.<br><br>
     *
     * @param inicio O horário de início do intervalo a ser verificado.<br>
     * @param fim    O horário de fim do intervalo a ser verificado.<br>
     * @return true se o intervalo de tempo estiver dentro do horário de pico (17:00 às 20:00),<br>
     * false caso contrário.<br>
     */
    // Mét0do para verificar se a aula está ou não em período de hora de ponta
    protected boolean horaPonta(LocalTime inicio, LocalTime fim) {
        LocalTime pontaInicio = LocalTime.of(17, 0);
        LocalTime pontaFim = LocalTime.of(20, 0);
        return !inicio.isBefore(pontaInicio) && !fim.isAfter(pontaFim);
    }

    /**
     * Conta o número de aulas em que um aluno está inscrito durante a semana da data de referência especificada.<br><br>
     *
     * @param dataReferencia A data de referência utilizada para identificar o intervalo da semana (de segunda-feira a domingo).<br>
     * @param aluno          O aluno cujas aulas inscritas serão contabilizadas.<br>
     * @return O número total de aulas em que o aluno está inscrito durante a semana especificada.<br>
     */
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

    /**
     * Converte uma instância de DayOfWeek para um LocalDate com base num LocalDate de referência.<br><br>
     *
     * @param dia        O DayOfWeek a ser convertido.<br>
     * @param referencia O LocalDate de referência usado para determinar o LocalDate alvo.<br>
     * @return O LocalDate correspondente ao DayOfWeek fornecido em relação ao LocalDate de referência.<br>
     */
    // Mét0do que converte objecto DayOfWeek para LocalDate
    protected LocalDate converterDayOfWeekParaLocalDate(DayOfWeek dia, LocalDate referencia) {
        LocalDate inicioDaSemana = referencia.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        return inicioDaSemana.plusDays(dia.getValue() - DayOfWeek.MONDAY.getValue());
    }

    /**
     * Verifica se é possível a inscrição numa nova aula para o aluno,
     * garantindo que não existam conflitos de horário com aulas já inscritas.
     *
     * <p>
     * <strong>Parâmetros:</strong><br>
     * novaAula: a nova aula em que o aluno pretende inscrever-se.<br>
     * aluno: o aluno que deseja efetuar a inscrição.
     * </p>
     *
     * <p>
     * <strong>Retorna:</strong><br>
     * true: se a inscrição na nova aula for permitida (sem conflitos de horário).<br>
     * false: caso contrário.
     * </p>
     */
    // Mét0do para verificar se é possível a inscrição na aula com base no conflito de horários
    protected boolean verificadorInscricao(Aula novaAula, Aluno aluno) {
        // Verifica se o aluno já está inscrito nalguma aula que gere conflitos de horário
        for (Aula aulaInscrita : aluno.getAulas()) {
            if (aulaInscrita.getHorario().conflitoHorarios(novaAula.getHorario())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Verifica as permissões do utilizador e redireciona para o processo de marcação de presenças.
     *
     * <p>
     * Este mét0do verifica se a instância atual tem permissão para marcar presenças.
     * Caso a instância pertença às classes Professor ou Rececionista,
     * o processo de marcação de presenças é invocado. Caso contrário,
     * é apresentada uma mensagem indicando que o utilizador não possui as permissões necessárias.
     * </p>
     */
    // Mét0do que verifica permissões e direciona para marcação de presença
    public void presencas() {
        if (this instanceof Professor || this instanceof Recepcionista) {
            marcarPresencas();
        } else {
            System.out.println("Este utilizador não tem permissão para marcar presenças.");
        }
    }

    /**
     * Realiza o processo de marcação de presenças para uma aula específica.
     *
     * <p>
     * Este mét0do apresenta uma lista de aulas disponíveis, solicita ao utilizador
     * o ID da aula para a qual deseja marcar presenças e verifica se o ID fornecido
     * corresponde a uma aula existente. Caso a aula seja encontrada, exibe os detalhes
     * da aula e a lista de alunos inscritos, permitindo ao utilizador assinalar a
     * presença de cada aluno como presente ou ausente.
     * </p>
     *
     * <p>
     * <strong>Funcionalidades:</strong>
     * </p>
     * <p>
     * Exibe a lista geral de aulas disponíveis para escolha.<br>
     * Solicita o ID da aula e garante a validação do mesmo.<br>
     * Exibe os detalhes da aula escolhida, caso seja válida.<br>
     * Permite marcar cada aluno inscrito como presente ou ausente.<br>
     * Atualiza a presença dos alunos na aula selecionada.
     * </p>
     *
     * <p>
     * <strong>Procedimento:</strong>
     * </p>
     * <p>
     * 1. Limpa o ecrã e exibe a mensagem inicial de marcação de presenças.<br>
     * 2. Solicita ao utilizador o ID da aula desejada e valida a sua existência.<br>
     * 3. Caso o ID seja válido, exibe detalhes da aula e começa o processo de
     * marcação de presenças para os alunos inscritos.<br>
     * 4. Para cada aluno inscrito na aula, solicita ao utilizador que indique se o
     * aluno está presente ou ausente.<br>
     * 5. Finaliza o processo exibindo uma confirmação de que as presenças foram
     * marcadas com sucesso.
     * </p>
     *
     * <p>
     * <strong>Notas:</strong>
     * </p>
     * <p>
     * Se o ID da aula fornecido não for encontrado, uma mensagem de erro é exibida
     * e o utilizador deve reiniciar o processo.<br>
     * Caso não existam alunos inscritos na aula selecionada, o processo termina com
     * uma mensagem informativa.<br>
     * A validação de entradas (como o ID da aula e opção de presença) é feita
     * por meio de mét0dos auxiliares.
     * </p>
     */
    // Mét0do que gere o processo de marcação de presenças numa aula específica
    protected void marcarPresencas() {
        GestaoGinasio.clearScreen();
        System.out.println("MARCAÇÃO DE PRESENÇAS EM AULAS\n");
        consultaGeralAulas();

        System.out.print("\n\nDigite o ID da aula que deseja marcar presenças: ");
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

    /**
     * Retorna uma representação em formato de texto do objeto Utilizador.
     *
     * <p>
     * A representação inclui os campos: id, username, tipo e nome.
     * </p>
     *
     * @return Uma representação em formato de texto do objeto Utilizador.
     */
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


    /**
     * Retorna uma representação em formato de texto do objeto Utilizador.
     *
     * <p>
     * A representação inclui os campos: id, username, tipo e nome.
     * </p>
     *
     * @return Uma representação em formato de texto do objeto Utilizador.
     */
    // Mét0do abstrato para obter o salário base
    protected abstract double getSalarioBase();


    /**
     * Inicializa o mapa de contadores de ID (contadorIDPorClasse) para cada classe de utilizador,
     * garantindo que os IDs gerados sejam únicos e sequenciais com base nos IDs existentes.
     *
     * <p>
     * @param utilizadores Uma coleção de utilizadores (Utilizador) a partir da qual é determinado
     * o ID mais alto para cada classe.
     * </p>
     */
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

