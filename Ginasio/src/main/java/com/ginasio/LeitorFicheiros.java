package com.ginasio;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * A classe LeitorFicheiros é responsável por ler ficheiros de um diretório especificado.
 *
 * <p>
 * Se o ficheiro não existir, tenta criá-lo, inicializa-o com um array JSON vazio
 * e armazena-o no diretório especificado.
 * </p>
 */
public class LeitorFicheiros {
    private final Logger log = LogManager.getLogger("LoggerGinasio");

    /**
     * Lê um ficheiro do diretório especificado. Se o ficheiro não existir, cria um novo ficheiro,
     * inicializa-o com um array JSON vazio e escreve-o no diretório.
     *
     * <p>
     * @param filePath o caminho relativo do ficheiro a ser lido ou criado no diretório especificado
     * </p>
     *
     * <p>
     * @return o objeto File que representa o ficheiro que foi lido ou criado
     * </p>
     *
     * <p>
     * @throws RuntimeException se ocorrer um erro ao criar ou escrever no ficheiro
     * </p>
     */
    public File readFile(String filePath) {
        final String DATAPATH = "files//";
        File file = new File(DATAPATH + filePath);

        if (!file.exists()) {
            boolean createdFile;
            try {
                createdFile = file.createNewFile();
                JSONArray jsonArray = new JSONArray();

                try (FileWriter fileWriter = new FileWriter(file)) {
                    fileWriter.write(jsonArray.toString()); // Converte o JSONArray vazio para String e escreve no arquivo
                    log.info("JSONArray vazio gravado com sucesso em {}", file.getAbsolutePath());
                } catch (IOException e) {
                    log.error("Erro ao gravar o JSONArray: {}", e.getMessage());
                    throw new RuntimeException("Erro ao gravar o JSONArray: {}%s".formatted(e.getMessage()));
                }
            } catch (IOException e) {
                log.error("Erro ao criar o ficheiro: {}", e.getMessage());
                throw new RuntimeException("Ficheiro não encontrado");
            }

            if (createdFile) {
                log.info("Ficheiro de estudantes vazio. Criado: {}", filePath);
            }
        }
        log.info("Ficheiro lido com sucesso. A criar ...");
        return file;

    }
}
