package Os.Maiores;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static Os.Maiores.GestaoGinasio.logger;

public class Ginasio {

    // A classe mãe tem de ser serializável com implements Serialized

    // Esta frase está aqui para garantir que o merge foi bem feito_2

    public static void main(String[] args) {

        GestaoGinasio ginasio = new GestaoGinasio();
        logger.info("Ginásio aberto");
        ginasio.exibirLogin();
    }
}