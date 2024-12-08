package Os.Maiores;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

public class Ginasio {

    // A classe mãe tem de ser serializável com implements Serialized

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestaoGinasio ginasio = new GestaoGinasio(sc);
        ginasio.exibirLogin();
        ginasio.logout();
    }
}