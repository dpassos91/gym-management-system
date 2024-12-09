package Os.Maiores;

import java.util.Scanner;

import static Os.Maiores.GestaoGinasio.logger;

public class Ginasio {

    // A classe mãe tem de ser serializável com implements Serialized

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestaoGinasio ginasio = new GestaoGinasio(sc);
        logger.info("Ginásio aberto");
        ginasio.exibirLogin();
    }
}