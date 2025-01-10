package com.ginasio;

import lombok.Getter;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * <p><b>Representa um Professor no sistema.</b></p>
 *
 * <p>Esta classe estende a funcionalidade da classe <code>Utilizador</code>, adicionando
 * propriedades e métodos específicos ao papel do professor, como a consulta de salário e o acesso
 * a menus especializados.</p>
 */
public class Professor extends Utilizador {
    @Getter
    double salarioBase;

    /**
     * <p><b>Construtor da classe Professor.</b></p>
     *
     * <p>Inicializa uma nova instância de <code>Professor</code> com o salário padrão definido para 2400.</p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>jsonObject</code> - Objeto JSON que contém os dados iniciais para a instância de <code>Professor</code>.</li>
     * </ul>
     */
    public Professor(JSONObject jsonObject) {
        super(jsonObject);
        this.salarioBase = 2400d;
    }

    // MENUS
    /**
     * <p><b>Método responsável por configurar e apresentar o menu principal do professor.</b></p>
     *
     * <p>Este menu principal contém três submenus específicos que oferecem diferentes
     * funcionalidades organizadas em categorias:</p>
     *
     * <ol>
     *   <li><b>"Gestão de Conta"</b> - Permite acessar e realizar operações relacionadas com a
     *       gestão da conta do professor, como a alteração de password.</li>
     *   <li><b>"Gestão de Aulas"</b> - Inclui funcionalidades para a gestão de aulas, como
     *       marcar presenças ou realizar consultas gerais das aulas.</li>
     *   <li><b>"Gestão Financeira"</b> - Possibilita a consulta do próprio salário.</li>
     * </ol>
     *
     * <p>O método utiliza a estrutura de menus fornecida pela classe <code>Menu</code> e se
     * encarrega de criar e vincular os submenus às respectivas funcionalidades. Após configurar o
     * menu principal e seus submenus, ele chama o método para exibir e interagir com as opções disponíveis.</p>
     *
     * <p>Este método melhora a organização das funcionalidades atribuídas ao professor,
     * promovendo uma navegação eficiente e simplificada pelo sistema.</p>
     */
    // Mét0do de Menu de Professor
    public void menuProfessor() {
        Menu menuPrincipal = new Menu("Menu Principal");

        menuPrincipal.adicionarSubmenu("Gestão de Conta", menuProfessorGestaoConta());
        menuPrincipal.adicionarSubmenu("Gestão de Aulas", menuProfessorGestaoAulas());
        menuPrincipal.adicionarSubmenu("Gestão Financeira", menuGestaoFinanceira());

        menuPrincipal.executar();
    }

    /**
     * <p><b>Cria e retorna um menu especificamente para a gestão de conta do professor no sistema.</b></p>
     *
     * <p><b>O menu inclui a seguinte opção:</b></p>
     * <ul>
     *   <li><b>"Alterar Password"</b>: direciona para o método responsável pela alteração da password do professor.</li>
     * </ul>
     *
     * <p>Este mét0do organiza funcionalidades relacionadas com a gestão de conta, permitindo
     * que o professor altere a sua password de maneira acessível e eficiente.</p>
     *
     * <p><b>Retorna:</b> um objeto <code>Menu</code> que representa o menu de gestão de conta com opções predefinidas.</p>
     */
    // Mét0do de Menu para Gestão de Conta
    private Menu menuProfessorGestaoConta() {
        Menu menuGestaoConta = new Menu("Gestão de Conta");

        menuGestaoConta.adicionarOpcao("Alterar Password", this::alterarPassword);
        return menuGestaoConta;
    }

    /**
     * <p><b>Cria e retorna um menu especificamente para a gestão de aulas no sistema.</b></p>
     *
     * <p><b>O menu inclui as seguintes opções:</b></p>
     * <ul>
     *   <li><b>"Marcar presenças"</b>: direciona para o mét0do responsável pela marcação de presenças.</li>
     *   <li><b>"Consulta Geral de Aulas"</b>: permite ao utilizador realizar uma consulta geral de aulas.</li>
     * </ul>
     *
     * <p>Este mét0do é utilizado para encapsular funcionalidades relacionadas com a gestão de aulas,
     * apresentando-as de forma organizada e acessível aos utilizadores com as permissões adequadas.</p>
     *
     * <p><b>Retorna:</b> um objeto <code>Menu</code> que representa o menu de gestão de aulas com opções predefinidas.</p>
     */
    // Mét0do de Menu de para Gestão de Aulas
    private Menu menuProfessorGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão de Aulas");

        menuGestaoAulas.adicionarOpcao("Marcar presenças", this::presencas);
        menuGestaoAulas.adicionarOpcao("Consulta Geral de Aulas", this::consultaGeralAulas);
        return menuGestaoAulas;
    }

    /**
     * <p><b>Cria e retorna um menu de gestão financeira para o sistema.</b></p>
     *
     * <p>Esse menu inclui opções para receber pagamentos e consultar salários,
     * permitindo que funcionalidades específicas relacionadas à gestão financeira sejam executadas.</p>
     *
     * <p><b>Funcionalidades:</b></p>
     * <ul>
     *   <li>A opção <b>"Receber Pagamentos"</b> permite que o utilizador selecione um aluno e valide o status
     *       de pagamento deste. Se nenhum aluno for selecionado, uma mensagem será exibida.</li>
     *   <li>A opção <b>"Consultar Salário"</b> destina-se a obter informações relacionadas a salários.</li>
     *   <li>Opções adicionais específicas para gestão financeira podem ser incluídas conforme necessário.</li>
     * </ul>
     *
     * <p><b>Retorna:</b> um objeto <code>Menu</code> que representa o menu de gestão financeira
     * com opções predefinidas e personalizáveis.</p>
     */
    // Mét0do de Menu para Gestão Financeira
    private Menu menuGestaoFinanceira() {
        Menu menuGestaoFinanceira = new Menu("Gestão Financeira");

        menuGestaoFinanceira.adicionarOpcao("Consultar Salário", this::consultaProfessorSalario);

        return menuGestaoFinanceira;
    }

    // MÉT0DOS
    /**
     * <p><b>Mét0do responsável por consultar e exibir detalhes sobre as aulas disponíveis no ginásio.</b></p>
     *
     * <p>Este mét0do acede a todas as aulas registadas no sistema por meio da instância do ginásio
     * e exibe informações detalhadas sobre cada aula, incluindo os alunos inscritos.</p>
     *
     * <p><b>Para cada aula:</b></p>
     * <ul>
     *   <li>Os detalhes da aula são exibidos com recurso ao mét0do <code>aulaDetalhes()</code> da classe <code>Aula</code>.</li>
     *   <li>Exibe-se a lista de alunos inscritos na aula e apresentam-se os respetivos nomes.</li>
     * </ul>
     *
     * <p>As informações são exibidas diretamente na consola, com o título <b>"CONSULTA GERAL DE AULAS"</b>
     * seguido pelos detalhes individuais de cada aula e os nomes dos alunos inscritos.</p>
     *
     * <p>Este mét0do não possui argumentos de entrada nem retorna valores.</p>
     */
    // Mét0do para consulta de aulas
    public void consultaGeralAulas() {
        System.out.println("CONSULTA GERAL DE AULAS\n");
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.aulaDetalhes());
            System.out.print("Alunos Inscritos: ");
            for (Aluno aluno : aula.getInscricoes()) {
                System.out.print(aluno.getNome() + ", ");
            }
            System.out.println();
        }
    }

    /**
     * <p><b>Mét0do responsável por consultar e exibir o salário do professor.</b></p>
     *
     * <p>A consulta considera o salário base do professor e adiciona um bónus
     * salarial caso existam pelo menos 50 alunos no ginásio. O bónus é calculado
     * com base na multiplicação de 0.50€ pelo número total de alunos presentes
     * no ginásio.</p>
     *
     * <p><b>O mét0do realiza o seguinte:</b></p>
     * <ol>
     *   <li>Obtém a instância única do ginásio e acede aos utilizadores.</li>
     *   <li>Identifica os alunos filtrando os utilizadores do tipo <code>Aluno</code>.</li>
     *   <li>Calcula o bónus salarial com base na quantidade de alunos filtrados.</li>
     *   <li>Soma o salário base com o bónus (se aplicável) para determinar o salário final.</li>
     *   <li>Exibe uma saída detalhada informando o salário base, o bónus (se houver),
     *       e o salário total final.</li>
     * </ol>
     *
     * <p><b>Considerações:</b></p>
     * <ul>
     *   <li>Se o número de alunos for inferior a 50, não será adicionado bónus ao
     *       salário base.</li>
     *   <li>Utiliza o campo <code>salarioBase</code> da classe para determinar o valor inicial
     *       do salário.</li>
     * </ul>
     *
     * <p>Não requer argumentos e realiza a apresentação das informações diretamente
     * na consola.</p>
     */
    // Mét0do para consulta de salário do Professor
    protected void consultaProfessorSalario() {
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
     * Converte as informações do objeto Professor para uma representação em formato JSON.
     * O objeto JSON inclui os campos username, password, tipo, nome, NIF e ID.
     *
     * @return um {@code JSONObject} que representa as informações do Professor.
     */
    // Mét0do que converte informações de Professor para formato JSON (leitura e gravação do professor.json)
    public JSONObject toJSONObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("username", this.getUsername());
        jsonObject.put("password", this.getPassword());
        jsonObject.put("tipo", this.getTipo());
        jsonObject.put("nome", this.getNome());
        jsonObject.put("NIF", this.getNIF());
        jsonObject.put("id", this.getId());
        return jsonObject;
    }
}

