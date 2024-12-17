package Os.Maiores;

import static Os.Maiores.GestaoGinasio.logger;

public class Ginasio {

    // A classe mãe tem de ser serializável com implements Serialized

    public static void main(String[] args) {

        GestaoGinasio ginasio = new GestaoGinasio();
        logger.info("Ginásio aberto");
        ginasio.exibirLogin();
    }
}