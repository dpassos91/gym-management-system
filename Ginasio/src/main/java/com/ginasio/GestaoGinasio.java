package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.*;

/**
 * A classe GestaoGinasio é responsável pela gestão do sistema de ginásio,
 * incluindo a administração de utilizadores, aulas e subscrições.
 *
 * <p>
 * Oferece funcionalidades para leitura, inicialização e atualização de dados,
 * além de mecanismos de autenticação.
 * </p>
 *
 * <p>
 * <strong>Campos:</strong>
 * </p>
 *
 * <p>
 * - logger: Utilizado para registar logs do sistema.
 * </p>
 * <p>
 * - configReader: Instância responsável por ler as configurações do sistema a partir de ficheiros de propriedades.
 * </p>
 * <p>
 * - username: Nome de utilizador para autenticação.
 * </p>
 * <p>
 * - password: Palavra-passe para autenticação.
 * </p>
 * <p>
 * - utilizadores: Lista de utilizadores do sistema.
 * </p>
 * <p>
 * - aulas: Lista de aulas disponíveis no ginásio.
 * </p>
 * <p>
 * - subs: Lista de subscrições registadas no ginásio.
 * </p>
 * <p>
 * - horarios: Horários disponíveis no ginásio.
 * </p>
 * <p>
 * - tipoAulas: Tipos de aulas oferecidas pelo ginásio.
 * </p>
 * <p>
 * - utilizadorActual: Representa o utilizador que está logado no sistema.
 * </p>
 * <p>
 * - scanner: Scanner utilizado para receber entrada de dados do utilizador.
 * </p>
 */
public class GestaoGinasio {

    static final Logger logger = LogManager.getLogger("LoggerGinasio");

    static final ConfigLeitor configReader = new ConfigLeitor();

    private String username;
    private String password;
    // Getter para hashmap de utilizadores
    @Getter
    protected HashMap<String, Utilizador> utilizadores;
    // Getter para aulas
    @Getter
    private ArrayList<Aula> aulas;
    // Getter para subscrições
    @Getter
    private ArrayList<Subscricao> subs;
    // Getter para horários
    @Getter
    private ArrayList<Horario> horarios;
    // Getter para tipos de aula
    @Getter
    private ArrayList<TipoAula> tipoAulas;
    // Getter para utilizadorActual
    @Getter
    @Setter
    private Utilizador utilizadorActual = null;
    // Getter para scanner
    @Getter
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Constrói uma instância de GestaoGinasio e inicializa as suas principais estruturas de dados
     * e configurações.
     *
     * <p>
     * Este construtor configura o seguinte:
     * </p>
     *
     * <p>
     * - Inicializa o mapa utilizadores para armazenar os utilizadores.
     * </p>
     * <p>
     * - Inicializa a lista aulas para gerir as aulas.
     * </p>
     * <p>
     * - Inicializa a lista subs para gerir as subscrições.
     * </p>
     * <p>
     * - Inicializa a lista horarios para gerir os horários.
     * </p>
     * <p>
     * - Inicializa a lista tipoAulas para gerir os tipos de aulas oferecidos.
     * </p>
     * <p>
     * - Invoca o configReader para inicializar as propriedades da aplicação a partir de um ficheiro de configuração.
     * </p>
     */
    public GestaoGinasio() {
        this.utilizadores = new HashMap<>();
        this.aulas = new ArrayList<>();
        this.subs = new ArrayList<>();
        this.horarios = new ArrayList<>();
        this.tipoAulas = new ArrayList<>();
        configReader.initProp();
    }

    /**
     * Adiciona um utilizador ao sistema, armazenando-o no mapa de utilizadores.
     *
     * <p>
     * @param utilizador O objeto do tipo Utilizador que será adicionado ao sistema.
     * </p>
     */
    public void adicionarUtilizador(Utilizador utilizador) {
        utilizadores.put(utilizador.getUsername(), utilizador);
    }


    /**
     * Inicializa os utilizadores do sistema carregando os dados dos alunos, professores
     * e rececionistas a partir de ficheiros definidos no sistema.
     *
     * <p>
     * Este mét0do realiza os seguintes passos:
     * </p>
     *
     * <ol>
     * <li>Invoca os mét0dos específicos para carregar alunos, professores e rececionistas.</li>
     * <li>Agrega todos os utilizadores carregados numa única coleção.</li>
     * <li>Inicializa o contador global de IDs de utilizadores com base nos utilizadores carregados.</li>
     * </ol>
     *
     * <p>
     * O mét0do depende da leitura de dados de configuração para os caminhos dos ficheiros
     * respetivos e do correto funcionamento dos mét0dos de carregamento de utilizadores.
     * </p>
     */
    // Mét0do que inicializa utilizadores no sistema
    void inicializarUtilizadores() {
        lerAlunos();
        lerProfessores();
        lerRecepcionistas();

        // Após carregar todos os utilizadores, inicialize o contador de IDs
        List<Utilizador> todosUtilizadores = new ArrayList<>();
        todosUtilizadores.addAll(getUtilizadores().values()); // Supondo que getUtilizadores() retorna um Map<String, Utilizador>

        Utilizador.inicializarContadorID(todosUtilizadores);

    }

    /**
     * Carrega e cria objetos do tipo Aluno a partir de um ficheiro JSON especificado.
     *
     * <p>
     * Este mét0do realiza a leitura do caminho do ficheiro JSON a partir do ficheiro de configuração
     * e, posteriormente, utiliza esse ficheiro para carregar os dados dos alunos.
     * Os dados são convertidos em objetos JSON e, em seguida, os objetos do tipo Aluno são criados
     * e adicionados ao sistema.
     * </p>
     *
     * <p><strong>Fluxo principal do mét0do:</strong></p>
     *
     * <ol>
     * <li>Obtém o caminho do ficheiro JSON de alunos através do ficheiro de configuração.</li>
     * <li>Usa a classe LeitorFicheiros para ler o ficheiro no sistema ou inicializá-lo, se não existir.</li>
     * <li>Lê o conteúdo do ficheiro como uma String e converte-a num JSONArray, contendo objetos JSON.</li>
     * <li>Itera sobre cada objeto do JSONArray:
     *   <ul>
     *     <li>Extrai os dados relevantes (subscrição, data de inscrição, saldo de dívida).</li>
     *     <li>Cria um novo objeto do tipo Aluno com base nos dados extraídos.</li>
     *     <li>Adiciona o objeto Aluno ao sistema utilizando o mét0do <code>adicionarUtilizador</code>.</li>
     *   </ul>
     * </li>
     * </ol>
     *
     * <p>
     * Em caso de erro na leitura do ficheiro ou conversão para JSON, o mét0do regista o erro e lança uma exceção.
     * </p>
     *
     * <p><strong>Este mét0do depende dos seguintes elementos:</strong></p>
     * <ul>
     *   <li><code>configReader.getProperty</code>: Para obter o caminho do ficheiro JSON que armazena os dados dos alunos.</li>
     *   <li><code>LeitorFicheiros</code>: Para manipulação do ficheiro (leitura e inicialização, caso seja necessário).</li>
     *   <li><code>Subscricao</code>: Para criar objetos de subscrição a partir dos dados JSON.</li>
     *   <li><code>Aluno</code>: Para instanciar os objetos dos alunos com os dados carregados.</li>
     *   <li><code>adicionarUtilizador</code>: Para adicionar os novos alunos ao sistema.</li>
     * </ul>
     *
     * <p><strong>Lança:</strong></p>
     * <ul>
     *   <li><code>RuntimeException</code> em caso de falha de leitura do ficheiro.</li>
     * </ul>
     */
    // Mét0do para carregar e criar objectos Aluno a partir de um arquivo JSON
    private void lerAlunos() {
        String STUDENTS_FILE_PATH = configReader.getProperty("caminhoAlunos");
        File ficheiro = new LeitorFicheiros().readFile(STUDENTS_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("A criar " + jsonArray.length() + " alunos...");
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject alunoJsonObject) {
                    Subscricao subscricao = new Subscricao(alunoJsonObject.getJSONObject("subscricao"));
                    LocalDate dataInscricao = LocalDate.parse(alunoJsonObject.getString("dataInscricao"));
                    double saldoDivida = alunoJsonObject.optDouble("saldoDivida", 0);
                    Utilizador utilizador = new Aluno(alunoJsonObject, subscricao, dataInscricao, saldoDivida);
                    adicionarUtilizador(utilizador);
                }
            });
        }

    }

    /**
     * Carrega e cria objetos do tipo Professor a partir de um ficheiro JSON especificado.
     *
     * <p>
     * Este mét0do realiza a leitura do caminho do ficheiro JSON a partir do ficheiro de configuração e,
     * posteriormente, utiliza esse ficheiro para carregar os dados dos professores. Os dados são convertidos
     * em objetos JSON e, em seguida, os objetos do tipo Professor são criados e adicionados ao sistema.
     * </p>
     *
     * <p><strong>Fluxo principal do mét0do:</strong></p>
     * <ul>
     *   <li>Obtém o caminho do ficheiro JSON de professores através do ficheiro de configuração.</li>
     *   <li>Usa a classe LeitorFicheiros para ler o ficheiro no sistema ou inicializá-lo, se não existir.</li>
     *   <li>Lê o conteúdo do ficheiro como uma String e converte-a num JSONArray, contendo objetos JSON.</li>
     *   <li>Itera sobre cada objeto do JSONArray:
     *     <ul>
     *       <li>Identifica os dados correspondentes a um professor.</li>
     *       <li>Cria um novo objeto do tipo Professor com base nos dados carregados.</li>
     *       <li>Adiciona o objeto Professor ao sistema utilizando o mét0do <code>adicionarUtilizador</code>.</li>
     *     </ul>
     *   </li>
     * </ul>
     *
     * <p>
     * Em caso de erro na leitura do ficheiro ou conversão para JSON, o mét0do regista o erro e lança uma exceção.
     * </p>
     *
     * <p><strong>Dependências:</strong></p>
     * <ul>
     *   <li><code>configReader.getProperty</code>: Para obter o caminho do ficheiro JSON que armazena os dados dos professores.</li>
     *   <li><code>LeitorFicheiros</code>: Para manipulação do ficheiro (leitura e inicialização, caso seja necessário).</li>
     *   <li><code>Professor</code>: Para instanciar os objetos dos professores com os dados carregados.</li>
     *   <li><code>adicionarUtilizador</code>: Para adicionar os novos professores ao sistema.</li>
     * </ul>
     *
     * <p><strong>Lança:</strong></p>
     * <ul>
     *   <li><code>RuntimeException</code> em caso de falha de leitura do ficheiro ou erro de entrada/saída.</li>
     * </ul>
     */
    // Mét0do para carregar e criar objectos Professor a partir de um arquivo JSON
    private void lerProfessores() {
        String PROFESSORES_FILE_PATH = configReader.getProperty("caminhoProfessores");
        File ficheiro = new LeitorFicheiros().readFile(PROFESSORES_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("A criar " + jsonArray.length() + " professores...");
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject professorJsonObject) {
                    Utilizador utilizador = new Professor(professorJsonObject);
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }

    /**
     * Carrega e cria objetos do tipo Rececionista a partir de um ficheiro JSON.
     *
     * <p>
     * Este mét0do lê um ficheiro JSON especificado por uma propriedade de configuração, analisa o seu conteúdo
     * e instancia objetos do tipo Rececionista com base nos dados do ficheiro JSON. Os objetos criados
     * são então adicionados ao sistema através do mét0do <code>adicionarUtilizador</code>.
     * </p>
     *
     * <p>
     * O ficheiro JSON deve conter um array de objetos JSON, cada um representando os dados necessários
     * para inicializar uma instância de Rececionista.
     * </p>
     *
     * <p>
     * Em caso de falha de leitura ou análise do ficheiro, uma {@link RuntimeException} será lançada.
     * </p>
     *
     * <p>
     * O registo de logs é utilizado para fornecer informações sobre o número de Rececionistas a serem criados,
     * bem como para relatar quaisquer erros encontrados durante a leitura do ficheiro.
     * </p>
     */
    // Mét0do para carregar e criar objectos Recepcionista partir de um arquivo JSON
    private void lerRecepcionistas() {
        String RECEPCIONISTAS_FILE_PATH = configReader.getProperty("caminhoRecepcionistas");
        File ficheiro = new LeitorFicheiros().readFile(RECEPCIONISTAS_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("A criar " + jsonArray.length() + " Recepcionistas...");
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject recepcionistaJsonObject) {
                    Utilizador utilizador = new Recepcionista(recepcionistaJsonObject);
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }


    /**
     * Lê e processa um ficheiro JSON contendo informações sobre aulas (Aulas),
     * criando objetos do tipo Aula e associando-os ao modelo de dados da aplicação.
     *
     * <p>
     * Este mét0do realiza as seguintes operações:
     * </p>
     *
     * <ul>
     *   <li>Lê o caminho do ficheiro JSON para as aulas a partir da configuração da aplicação.</li>
     *   <li>Lê o conteúdo do ficheiro JSON como uma string e converte-o num JSONArray.</li>
     *   <li>Itera sobre o JSONArray e cria objetos do tipo Aula para cada elemento JSON.</li>
     *   <li>Adiciona os objetos do tipo Aula criados a uma coleção de aulas.</li>
     *   <li>Associa cada aula aos respetivos alunos (Alunos), com base na correspondência de IDs
     *       da lista de alunos presente no ginásio (Ginasio).</li>
     * </ul>
     *
     * <p>
     * Lança uma <code>RuntimeException</code> se o ficheiro JSON não puder ser lido ou processado.
     * </p>
     *
     * <p>
     * Regista logs com o progresso da execução e quaisquer erros encontrados durante a execução.
     * </p>
     */
    // Mét0do para carregar e criar objectos Aula a partir de um arquivo JSON
    private void lerAulas() {
        String AULAS_FILE_PATH = configReader.getProperty("caminhoAulas");
        File ficheiro = new LeitorFicheiros().readFile(AULAS_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("A criar " + jsonArray.length() + " aulas...");
        if (!jsonArray.isEmpty()) {

            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject aulasJsonObject) {

                    Aula aula = new Aula(aulasJsonObject);

                    aulas.add(aula);
                }
            });
        }

        for (Utilizador utilizador : Ginasio.getInstance().getUtilizadores().values()) {
            if (utilizador instanceof Aluno aluno) {
                for (Aula aula : aulas) {
                    if (aula.getAlunosInscritos().stream().anyMatch(student -> student.getId().equals(aluno.getId()))) {
                        aluno.getAulas().add(aula);
                    }
                }
            }
        }
    }

    /**
     * Inicializa as sessões de aulas no sistema.
     *
     * <p>
     * Este mét0do é responsável por preparar a lista de aulas disponíveis no sistema.
     * Ele recupera os dados existentes sobre as aulas, seleciona professores aleatórios
     * para cada aula a partir da lista de utilizadores registados no sistema e associa-os
     * com tipos específicos de aulas.
     * </p>
     *
     * <p><strong>Passos realizados pelo mét0do:</strong></p>
     * <ol>
     *   <li>Lê os dados existentes sobre as aulas invocando o mét0do <code>lerAulas</code>.</li>
     *   <li>Cria uma lista com todos os professores encontrados entre os utilizadores registados.</li>
     *   <li>Garante que pelo menos um professor está disponível; caso contrário,
     *       regista um erro e lança uma exceção de execução.</li>
     *   <li>Seleciona aleatoriamente professores para atribuí-los a diferentes tipos de aulas,
     *       evitando a reutilização de professores já selecionados.</li>
     * </ol>
     *
     * <p><strong>Pré-condições:</strong></p>
     * <ul>
     *   <li>O mapa <code>utilizadores</code> deve estar preenchido com os dados dos utilizadores,
     *       onde os professores elegíveis são instâncias da classe <code>Professor</code>.</li>
     *   <li>Os tipos de aulas (por exemplo, "Pilates para iniciantes") devem estar definidos
     *       de forma apropriada.</li>
     * </ul>
     *
     * <p><strong>Lança:</strong></p>
     * <ul>
     *   <li><code>RuntimeException</code> se não forem encontrados professores no sistema.</li>
     * </ul>
     */
    // Mét0do que inicializa aulas no sistema
    void inicializarAulas() {
        lerAulas();

        Random random = new Random();

        List<Professor> professorList = new ArrayList<>();
        List<Integer> posicoesUsadas = new ArrayList<>();

        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Professor) {
                professorList.add((Professor) utilizador);
            }
        }

        if (professorList.isEmpty()) {
            logger.error("Não houve nenhum professor encontrado.");
            throw new RuntimeException();
        }

        int randomInt = random.nextInt(professorList.size());
        posicoesUsadas.add(randomInt);

        //aulas.add(new Aula(horario, aulaYoga, professorList.get(randomInt), 10));

        TipoAula aulaPilates = new TipoAula("Pilates", "Pilates para iniciantes", "Acessível");

        do {
            randomInt = random.nextInt(professorList.size());
        } while (posicoesUsadas.contains(randomInt));
        //aulas.add(new Aula(horario, aulaPilates, professorList.get(randomInt), 18));
    }

    /**
     * Inicializa as subscrições no sistema.
     *
     * <p>
     * Este mét0do adiciona tipos de subscrição predefinidos à lista de subscrições.
     * </p>
     *
     * <p><strong>Os tipos de subscrição incluem:</strong></p>
     * <ul>
     *   <li>SubLivreTransito</li>
     *   <li>SubOffPeak</li>
     *   <li>SubRegular</li>
     * </ul>
     *
     * <p>
     * Estas subscrições representam diferentes categorias de subscrição de utilizadores
     * disponíveis no sistema.
     * </p>
     */
    // Mét0do que incializa subsrições no sistema
    void inicializarSubscricoes() {
        subs.add(new SubLivreTransito());
        subs.add(new SubOffPeak());
        subs.add(new SubRegular());
    }

    /**
     * Gere o login de utilizadores no sistema.
     *
     * <p>
     * Este mét0do fornece funcionalidade para autenticar utilizadores,
     * verificando os dados de nome de utilizador e palavra-passe introduzidos.
     * O mét0do solicita continuamente ao utilizador que forneça credenciais válidas,
     * oferecendo a opção de tentar novamente ou sair do processo de autenticação
     * caso o login falhe.
     * </p>
     *
     * <p><strong>Funcionalidades incluem:</strong></p>
     * <ul>
     *   <li>Verificar a existência do nome de utilizador fornecido.</li>
     *   <li>Desencriptar palavras-passe armazenadas para autenticação.</li>
     *   <li>Registar e exibir mensagens de erro apropriadas para problemas como
     *       nomes de utilizador inválidos, palavras-passe incorretas ou erros de desencriptação.</li>
     *   <li>Redirecionar o utilizador autenticado para o respetivo menu
     *       (por exemplo, Rececionista, Professor ou Aluno) após o login bem-sucedido.</li>
     *   <li>Registar operações como sucesso no login, falhas de autenticação
     *       ou terminação de sessões.</li>
     * </ul>
     *
     * <p>
     * O mét0do emprega interação contínua com o utilizador e termina
     * após um login bem-sucedido ou caso o utilizador opte por não tentar novamente.
     * </p>
     */
    // Mét0do para login no sistema
    public void exibirLogin() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        while (true) {
            System.out.println("Bem-vindo ao Ginásio");
            //System.out.print("Credenciais existentes:" + utilizadores + "\n");
            System.out.println("Introduza as suas credenciais");


            System.out.print("Username: ");
            username = verificadorInputs.verificaInputString();

            System.out.print("Password: ");
            password = verificadorInputs.verificaInputString();

            Utilizador utilizador = utilizadores.get(username);

            if (utilizador == null) {
                logger.error("Username não encontrado --> User: " + username);
                System.out.println();
                System.out.println("Username não encontrado.");
            } else {
                String passwordDesencriptada;
                try {
                    passwordDesencriptada = Encriptacao.desencriptaPassword(utilizador.getPassword());
                } catch (Exception e) {
                    logger.error("Erro ao desencriptar a senha", e);
                    System.out.println("Ocorreu um erro. Por favor, tente novamente.");
                    continue;
                }

                if (passwordDesencriptada.equals(password)) {
                    System.out.println("Login efetuado com sucesso, a redirecionar:");
                    utilizadorActual = utilizador;

                    if (utilizadorActual instanceof Recepcionista recepcionista) {
                        clearScreen();
                        logger.info("Login de Recepcionista efetuado --> User: " + utilizador.getUsername());
                        recepcionista.menuRecepcionista();
                    } else if (utilizadorActual instanceof Professor professor) {
                        clearScreen();
                        logger.info("Login de Professor efetuado --> User: " + utilizador.getUsername());
                        professor.menuProfessor();
                    } else if (utilizadorActual instanceof Aluno aluno) {
                        clearScreen();
                        logger.info("Login de Aluno efetuado --> User: " + utilizador.getUsername());
                        aluno.menuAluno();
                    }
                    return;
                } else {
                    logger.error("Senha incorreta --> User: " + username);
                    System.out.println();
                    System.out.println("Password incorreta.");
                }
            }

            System.out.println();
            System.out.println("Deseja tentar novamente?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.println();
            System.out.print("Escolha uma opção: ");

            int escolha = Utilizador.leOpcao(2);

            if (escolha == 2) {
                GestaoGinasio.clearScreen();
                logger.info("Sessão encerrada sem autenticação.");
                System.out.println("Obrigado por utilizar os nossos serviços :)");
                logout();
                return;
            }
            clearScreen();
        }
    }

    /**
     * Termina a sessão do utilizador atual no sistema.
     *
     * <p>
     * Este mét0do realiza as seguintes ações:
     * </p>
     * <ol>
     *   <li>Verifica se há um utilizador atualmente com sessão iniciada.</li>
     *   <li>Exibe uma mensagem de logout indicando o nome do utilizador.</li>
     *   <li>Regista o evento de logout para o utilizador atual.</li>
     *   <li>Executa quaisquer atualizações necessárias chamando o mét0do <code>atualizarTudo</code>.</li>
     *   <li>Fecha o recurso do scanner para liberar recursos do sistema.</li>
     *   <li>Termina a aplicação.</li>
     * </ol>
     *
     * <p><strong>Pré-condições:</strong></p>
     * <ul>
     *   <li>Um utilizador deve estar com sessão iniciada (<code>utilizadorActual</code> não pode ser null).</li>
     * </ul>
     *
     * <p><strong>Pós-condições:</strong></p>
     * <ul>
     *   <li>A aplicação será encerrada após terminar com sucesso a sessão do utilizador.</li>
     * </ul>
     */
    // Mét0do para logout do sistema
    public void logout() {
        if (utilizadorActual != null) {
            System.out.println("Logout efetuado com sucesso. Até breve, " + utilizadorActual.getNome() + "!");
            logger.info("Programa a terminar, utilizador %s a fazer logout.".formatted(utilizadorActual.getId()));
            atualizarTudo();
            scanner.close();
            setUtilizadorActual(null);
        }
    }

    /**
     * Limpa o ecrã da consola ao imprimir várias linhas vazias.
     *
     * <p>
     * Este mét0do é utilizado principalmente para criar o efeito de limpar
     * o ecrã, adicionando múltiplas linhas em branco e simulando o comportamento
     * de um ecrã limpo.
     * </p>
     */
    // Mét0do para limpar visor
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    /**
     * Procura um utilizador na coleção pelo seu identificador único.
     *
     * @param ID O identificador único do utilizador a localizar.
     * @return O objeto do utilizador, se encontrado, ou null caso nenhum utilizador
     *         com o ID especificado exista na coleção.
     */
    public Utilizador encontrarUtilizadorPorID(String ID) {
        for (Utilizador u : utilizadores.values()) {
            if (u.getId().equals(ID)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Conta o número de utilizadores que são instâncias da classe Aluno.
     *
     * @return o número total de utilizadores que são instâncias de Aluno.
     */
    // Mét0do para contar o número de alunos
    public int contarAlunos() {
        int contador = 0;
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Atualiza todos os ficheiros relevantes no sistema ao chamar mét0dos
     * individuais de atualização para várias entidades, como turmas, alunos,
     * professores e rececionistas.
     *
     * <p>
     * Algumas ações de atualização podem estar atualmente comentadas
     * ou planeadas para implementação futura.
     * </p>
     */
    // Mét0do para actualização geral de ficheiros
    public void atualizarTudo() {
        atualizarAulas(); //
        atualizarAlunos();
        atualizarProfessores();
        atualizarRecepcionistas();

    }

    /**
     * Atualiza o ficheiro de alunos com a lista atual de estudantes.
     *
     * <p>
     * Este mét0do itera através da coleção de utilizadores e identifica
     * aqueles que são instâncias da classe Aluno. Para cada Aluno,
     * o objeto é convertido numa representação JSONObject e adicionado
     * a um array JSON. O array JSON resultante é serializado para uma
     * string e escrito num ficheiro utilizando o mét0do
     * GravaFicheiros.gravarAlteracoes.
     * </p>
     *
     * <p>
     * A gestão de erros é implementada para captar problemas durante a
     * serialização e gravação no ficheiro, registando mensagens de erro
     * apropriadas e terminando a execução quando necessário.
     * </p>
     */
    // Mét0do para actualizar o ficheiro de alunos
    public void atualizarAlunos() {
        JSONArray jsonArray = new JSONArray();

        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno aluno) {
                JSONObject jsonObject = aluno.toJSONObject();
//                try {
//                    jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
                jsonArray.put(jsonObject);
            }
        }
        String jsonString = null;
        try {
            jsonString = jsonArray.toString();
        } catch (Exception e) {
            logger.error("Erro ao serializar a lista de alunos para gravar.");
        }
        if (jsonString == null) {
            logger.error("Erro ao converter a String.");
            System.exit(1);
        }

        GravaFicheiros.gravarAlteracoes("Alunos", jsonArray);
    }

    /**
     * Atualiza o ficheiro "Professores" com a lista atual de professores.
     *
     * <p>
     * Este mét0do itera por uma coleção de utilizadores, identifica quais
     * os utilizadores que são instâncias da classe Professor e, em seguida,
     * converte as suas informações não sensíveis numa representação JSON.
     * Os dados JSON resultantes são guardados no ficheiro utilizando o mét0do
     * de manipulação de ficheiros apropriado.
     * </p>
     *
     * <p>
     * O mét0do garante que informações sensíveis, como palavras-passe,
     * sejam excluídas dos dados guardados, utilizando o mét0do toJSONObject
     * do objeto Professor.
     * </p>
     */
    // Mét0do para actualizar o ficheiro de professores
    public void atualizarProfessores() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Professor professor) {
                //Mét0do separada por forma a não gravar informação sensível, como a password.
                JSONObject jsonObject = professor.toJSONObject();
                jsonArray.put(jsonObject);
            }
        }
        GravaFicheiros.gravarAlteracoes("Professores", jsonArray);
    }

    /**
     * Atualiza o ficheiro que contém informações sobre rececionistas.
     *
     * <p>
     * Este mét0do itera por uma coleção de utilizadores e identifica aqueles
     * que são instâncias da classe Recepcionista. Para cada Recepcionista
     * identificado, os seus detalhes são convertidos num objeto JSON utilizando
     * o mét0do toJSONObject, e este objeto é adicionado a um array JSON.
     * </p>
     *
     * <p>
     * Por fim, o mét0do escreve o array JSON que contém os dados dos rececionistas
     * num ficheiro externo utilizando o mét0do gravarAlteracoes da classe
     * GravaFicheiros.
     * </p>
     */
    // Mét0do para actualizar o ficheiro de recepcionistas
    public void atualizarRecepcionistas() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Recepcionista recepcionista) {
                JSONObject jsonObject = recepcionista.toJSONObject();
//                try {
//                    jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
                jsonArray.put(jsonObject);
            }
        }
        GravaFicheiros.gravarAlteracoes("Recepcionistas", jsonArray);
    }

    /**
     * Atualiza o ficheiro que contém informações sobre as aulas.
     *
     * <p>
     * Este mét0do converte a lista de objetos da classe Aula num array JSON
     * e guarda-o num ficheiro externo. Cada objeto da classe é transformado
     * num objeto JSON utilizando o seu mét0do toJSONObject, e o array resultante
     * é guardado através do mét0do gravarAlteracoes da classe GravaFicheiros.
     * </p>
     */
    // Mét0do para actualizar o ficheiro de aulas
    public void atualizarAulas() {
        JSONArray jsonArray = new JSONArray();
        for (Aula aula : aulas) {
            jsonArray.put(aula.toJSONObject());
        }
        GravaFicheiros.gravarAlteracoes("Aulas", jsonArray);
    }
}