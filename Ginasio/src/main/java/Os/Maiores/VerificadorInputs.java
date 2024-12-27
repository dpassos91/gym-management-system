package Os.Maiores;

import java.util.Scanner;

public class VerificadorInputs {
    public int verificaInputInt() {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                String input = sc.nextLine();
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, digite um número inteiro.");
                }
            }
        }
    }

    public String verificaInputString() {
        Scanner sc = new Scanner(System.in);
        String line;
        do {
            line = sc.nextLine();
            if (!line.isBlank()) {
                sc.close();
                return line;
            } else {
                System.out.println("A linha preenchida não pode estar vazia");
            }
        } while (true);
    }
}
