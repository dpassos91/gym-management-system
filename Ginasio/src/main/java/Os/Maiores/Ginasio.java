package Os.Maiores;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static Os.Maiores.GestaoGinasio.logger;

public class Ginasio {

    private static GestaoGinasio instance;

    public static GestaoGinasio getInstance() {
        if (instance == null) {
            instance = new GestaoGinasio();
        }
        return instance;
    }

    public static void main(String[] args) {
        instance = new GestaoGinasio();

        instance.inicializarSubscricoes();
        instance.inicializarUtilizadores();
        instance.inicializarAulas();

        logger.info("Ginásio aberto");
        instance.exibirLogin();
    }
}