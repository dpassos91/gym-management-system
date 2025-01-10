package com.ginasio;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Uma classe utilitária para verificar e validar entradas de utilizador a partir da consola.<br><br>
 *
 * Esta classe fornece mét0dos para garantir a validade de vários tipos de entradas,<br>
 * como números inteiros, strings, IDs formatados específicos, usernames e palavras-passe.<br>
 */
public class VerificadorInputs {
    private final Scanner sc;

    /**
     * Construtor da classe VerificadorInputs.<br><br>
     *
     * Inicializa o scanner utilizado pela classe, recuperando-o a partir da<br>
     * instância singleton da classe Ginasio.<br>
     */
    public VerificadorInputs(){
        this.sc = Ginasio.getInstance().getScanner();
    }

    /**
     * Mét0do que assegura que a entrada fornecida pelo utilizador é um número inteiro válido.<br>
     *
     * Solicita repetidamente a entrada até que seja introduzido um número inteiro.<br>
     * Em caso de erro (entrada inválida), é exibida uma mensagem de orientação ao utilizador.<br>
     *
     * @return O número inteiro fornecido pelo utilizador.<br>
     */
    // Mét0do que assegura que a entrada é um número inteiro válido
    public int verificaInputInt() {
        do {
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Por favor, escolha um número inteiro entre as opções disponíveis.");
            }
        } while (true);
    }

    /**
     * Assegura que a string fornecida pelo utilizador não está vazia nem contém apenas espaços.<br><br>
     *
     * Este mét0do solicita ao utilizador que insira um valor e valida a entrada<br>
     * para garantir que a string introduzida não está em branco.<br>
     * Caso a entrada seja inválida (vazia ou contendo apenas espaços), uma mensagem é exibida
     * e o utilizador é solicitado novamente até que uma entrada válida seja fornecida.<br><br>
     *
     * @return Uma string válida e não vazia introduzida pelo utilizador.<br>
     */
    // Mét0do que assegura que a entrada de texto não está vazia
    public String verificaInputString() {
        String line;
        do {
            line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("A String não pode estar vazia ou só com espaços.");
            }
        } while (line.isEmpty());

        return line;
    }


    /**
     * Valida e recolhe um nome de utilizador seguindo critérios específicos.<br>
     *
     * O username deve conter entre 5 e 12 caracteres, utilizando exclusivamente
     * letras de "a" a "z" em minúsculas.<br>
     * Caso o username seja inválido, será exibida uma mensagem de erro e o utilizador
     * será solicitado a introduzir um novo nome.<br>
     * Além disso, o mét0do verifica se o username já está em uso no sistema.<br>
     *
     * @return O username validado e único fornecido pelo utilizador.<br>
     */
    // Mét0do que valida e recolhe um nome de utilizador conforme critérios específicos
    public String verificaUsername() {
        String username;
        Pattern pattern = Pattern.compile("^[a-z]{5,12}$");
        Matcher matcher;
        boolean usernameValido;

        do {
            System.out.print("Escolha um username para o Utilizador: ");
            username = this.verificaInputString();
            assert username != null;
            matcher = pattern.matcher(username);
            usernameValido = matcher.matches();

            if (!usernameValido) {
                System.out.println("Username inválido. Deve ter entre 5 a 12 caracteres e letras de \"a\" a \"z\", minúsculas.");
            } else if (Ginasio.getInstance().getUtilizadores().containsKey(username)) {
                System.out.println("Este username já está em uso. Por favor, escolha outro.");
                usernameValido = false;
            }
        } while (!usernameValido);

        return username;
    }

    /**
     * Valida e recolhe uma palavra-passe de utilizador seguindo critérios específicos.<br><br>
     *
     * Este mét0do solicita ao utilizador que insira uma palavra-passe e realiza as seguintes validações:<br>
     * 1. Deve conter entre 6 a 12 caracteres.<br>
     * 2. Deve incluir pelo menos uma letra minúscula (a-z), uma letra maiúscula (A-Z) e um número (0-9).<br>
     * 3. Verifica se a palavra-passe não está já em uso, garantindo que seja única.<br>
     *
     * Caso a palavra-passe seja inválida, será exibida uma mensagem de erro e o utilizador
     * será solicitado a introduzir uma nova palavra-passe até que os critérios sejam preenchidos.<br>
     *
     * @return A palavra-passe validada e única introduzida pelo utilizador.<br>
     */
    // Mét0do que valida e recolhe uma palavra-passe de utilizador conforme critérios específicos.
    public String verificaPassword(){
        String password;
        Pattern pattern = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.{6,12}$).*$");
        Matcher matcher;
        do{
            System.out.print("Escolha uma password para o Utilizador: ");
            password = new VerificadorInputs().verificaInputString();
            assert password != null;
            matcher = pattern.matcher(password);

            if (!matcher.matches()) {
                System.out.println("Password inválida. Deve ter entre 6 a 12 caracteres, incluindo pelo menos uma letra minúscula (a-z), uma letra maiúscula (A-Z) e um dígito (0-9).");
            }
        } while(!matcher.matches() && !Ginasio.getInstance().getUtilizadores().containsKey(password));

        return password;
    }
}
