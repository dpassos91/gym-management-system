package Os.Maiores;

import java.util.Scanner;

public class VerificadorInputs {
    private final Scanner sc;

    public VerificadorInputs(){
        this.sc = Ginasio.getInstance().getScanner();
    }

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
}
