package Os.Maiores;

import java.util.Scanner;

public class VerificadorInputs {
    public int verificaInputInt(Scanner sc) {
        while (true) {
            String input = sc.nextLine();
            int number;
            try {
                number = Integer.parseInt(input);
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Por favor digite um número inteiro.");
            }
        }
    }
}
