package Os.Maiores;

import java.util.Scanner;

public class Professor extends Utilizador {

    public Professor(String username, String password, String tipo, String nome, String NIF) {
        super(username, password, tipo, nome, NIF);
    }

    protected void menuProfessor(GestaoGinasio ginasio) {
        Scanner sc = new Scanner(System.in);
        boolean continua = true;

        System.out.println("Bem-vindo(a) " + ginasio.utilizadorActual.getNome() + "!");

        while (continua) {
            System.out.println("O que deseja fazer?");
            System.out.println("1. Gestão de Conta");
            System.out.println("2. Gestão Aulas");
            System.out.println("3. Gestão Financeira");
            System.out.println("4. Logout");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // Limpa buffer de entrada após ler o número

            int opcao1 = sc.nextInt();
            sc.nextLine(); // Limpa buffer de entrada

            while (opcao1 < 1 || opcao1 > 4) {
                System.out.println("Opção inválida. Por favor, escolha uma opção entre 1 e 4.");
                opcao1 = sc.nextInt();
                sc.nextLine();
            }

            switch (opcao) {
                case 1:
                    System.out.println();
                    System.out.println("Gestão de Conta em manutenção. Boas festas!");
                    break;
                case 2:
                    System.out.println();
                    System.out.println("Gestão de Aulas em manutenção. Boas festas!");
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Gestão Financeira em manutenção. Boas festas!");
                    break;
                case 4:
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    continua = false; // Encerra o loop
                    continue; // Salta para a verificação final sem perguntar se quer continuar
            }

            if (!continua) {
                break; // Se já decidido para sair, saia do loop
            }

            // Condição para voltar ao início do menu ou para sair do programa
            System.out.println();
            System.out.print(ginasio.utilizadorActual.getNome() +
                    ", deseja fazer mais alguma operação? (sim/não): ");
            String resposta = sc.nextLine().toLowerCase();

            while (!resposta.equals("não") && !resposta.equals("sim")) {
                System.out.print("Resposta inválida. Por favor, responda com 'sim' ou 'não': ");
                resposta = sc.nextLine().toLowerCase();
            }

            if (resposta.equals("não")) {
                continua = false;
                GestaoGinasio.clearScreen();
                System.out.println("Obrigado por utilizar os nossos serviços :)");
                ginasio.logout();
            }
        }
    }
}
