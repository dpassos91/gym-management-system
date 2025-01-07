package com.ginasio;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static com.ginasio.GestaoGinasio.logger;

public class GravaFicheiros {

    private static final Logger log = LogManager.getLogger("LoggerGinasio");
    private static final String DATAPATH = "files//";
    private static final ConfigReader configReader = new ConfigReader();

    public static void gravarAlteracoes(String tipoFicheiro, JSONArray jsonArray) {
        String filePath = DATAPATH + configReader.getProperty("caminho" + tipoFicheiro);
        try {
            Files.writeString(Paths.get(filePath), jsonArray.toString(4));
            logger.info("Escrita do ficheiro de %s concluída com sucesso.".formatted(tipoFicheiro));
        } catch (IOException e) {
            System.err.println("Erro ao escrever no ficheiro: " + e.getMessage());
        }

    }
}


