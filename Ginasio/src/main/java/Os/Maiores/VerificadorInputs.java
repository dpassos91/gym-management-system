package Os.Maiores;

import java.util.Scanner;

public class VerificadorInputs {
    public int verificaInputInt(Scanner sc) {
        while (true) {
            String input = sc.nextLine();
            int numero;
            try {
                numero = Integer.parseInt(input);
                return numero;
            } catch (NumberFormatException e) {
                System.out.println("Por favor digite um número inteiro.");
            }
        }
    }
}
