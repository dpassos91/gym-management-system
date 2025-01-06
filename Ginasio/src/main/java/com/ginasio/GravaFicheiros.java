package com.ginasio;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;

import java.io.FileWriter;
import java.io.IOException;

public class GravaFicheiros {

    private static final Logger log = LogManager.getLogger("LoggerGinasio");
    private static final String DATAPATH = "files//";
    private static final ConfigReader configReader = new ConfigReader();

    public static void gravarAlteracoes(String tipoFicheiro, JSONArray jsonArray) {
        String filePath = DATAPATH + configReader.getProperty("caminho" + tipoFicheiro);

        try (FileWriter fileWriter = new FileWriter(filePath)) {
            fileWriter.write(jsonArray.toString(4)); // Indentação de 4 espaços
            log.info("Alterações gravadas com sucesso em {}", filePath);
        } catch (IOException e) {
            log.error("Erro ao gravar alterações: {}", e.getMessage());
            throw new RuntimeException("Erro ao gravar alterações: " + e.getMessage());
        }
    }
}


