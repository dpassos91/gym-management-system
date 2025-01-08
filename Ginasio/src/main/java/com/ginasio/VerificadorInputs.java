package com.ginasio;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VerificadorInputs {
    private final Scanner sc;

    public VerificadorInputs(){
        this.sc = Ginasio.getInstance().getScanner();
    }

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

    // Mét0do que valida e recolhe um ID com formato específico
    public String verificaInputID() {
        Pattern pattern = Pattern.compile("^[APR]\\d{3}$");
        Matcher matcher;
        String input;

        do {
            System.out.println("Por favor, insira o ID (A, P ou R seguido de 3 números):");
            input = sc.nextLine().trim();
            matcher = pattern.matcher(input);

            if (!matcher.matches()) {
                System.out.println("ID inválido. O formato deve ser A, P ou R seguido de 3 números (ex: A001, P123, R999).");
            }
        } while (!matcher.matches());

        return input;
    }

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







//    public String verificaUsername(){
//        String username;
//        Pattern pattern = Pattern.compile("^[a-z]{5,12}$");
//        Matcher matcher;
//        do{
//            System.out.print("Escolha um username para o Utilizador: ");
//            username = new VerificadorInputs().verificaInputString();
//            assert username != null;
//            matcher = pattern.matcher(username);
//
//            if (!matcher.matches()) {
//                System.out.println("Username inválido. Deve ter entre 5 a 12 caracteres e letras de \"a\" a \"z\", minúsculas.");
//            }
//        } while(!matcher.matches() && !Ginasio.getInstance().getUtilizadores().containsKey(username));
//        return username;
//    }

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
                System.out.println("Password inválida. Deve ter entre 6 a 12 caracteres, letras de \"a\" a \"z\" minúsculas ou minúsculas e pelo menos um número.");
            }
        } while(!matcher.matches() && !Ginasio.getInstance().getUtilizadores().containsKey(password));

        return password;
    }
}
