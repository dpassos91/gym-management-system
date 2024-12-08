package Os.Maiores;

import java.util.Scanner;

public class Recepcionista extends Utilizador {

    public Recepcionista(String username, String password, String tipo, String nome, String NIF) {
        super(username, password, tipo, nome, NIF);
    }

    protected void menuRecepcionista() {
        Scanner sc = new Scanner(System.in);
        boolean continua = true;

        while (continua) {
            System.out.println("Bem-vindo(a) Recepcionista.");
            System.out.println("O que deseja fazer?");
            System.out.println("1. Gestão Utilizadores");
            System.out.println("2. Gestão Aulas");
            System.out.println("3. Gestão Financeira ");
            System.out.println("4. Consultar Estatísticas");
            System.out.println("5. Logout");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // Limpa buffer de entrada

            while (opcao < 1 || opcao > 5) {
                System.out.print("Opção inválida. Por favor, escolha uma opção entre 1 e 5: ");
                opcao = sc.nextInt();
                sc.nextLine();
            }

            switch (opcao) {
                case 1:
                    continua = false;
                    System.out.println("Sistema em manutenção. Boas festas!");
                    break;
                case 2:
                    continua = false;
                    System.out.println("Sistema em manutenção. Boas festas!");
                    break;
                case 3:
                    continua = false;
                    System.out.println("Sistema em manutenção. Boas festas!");
                    break;
                case 4:
                    continua = false;
                    System.out.println("Sistema em manutenção. Boas festas!");
                    break;
                case 5:
                    continua = false;
                    GestaoGinasio ginasio = new GestaoGinasio(sc);
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    break;
            }
        }

    }
}