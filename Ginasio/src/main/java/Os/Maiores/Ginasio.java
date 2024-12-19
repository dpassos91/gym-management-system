package Os.Maiores;

import static Os.Maiores.GestaoGinasio.logger;

public class Ginasio {

    // A classe mãe tem de ser serializável com implements Serialized

    // Esta frase está aqui para garantir que o merge foi bem feito

    public static void main(String[] args) {

        GestaoGinasio ginasio = new GestaoGinasio();
        logger.info("Ginásio aberto");
        ginasio.exibirLogin();
    }
}