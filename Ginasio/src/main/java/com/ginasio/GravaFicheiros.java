package com.ginasio;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static com.ginasio.GestaoGinasio.logger;

/**
 * A classe GravaFicheiros é responsável por gravar dados JSON em caminhos de ficheiros específicos.
 *
 * <p>
 * Utiliza propriedades de configuração para determinar a localização do ficheiro de destino
 * e suporta registos estruturados para operações bem-sucedidas e erros.
 * </p>
 */
public class GravaFicheiros {

    private static final Logger log = LogManager.getLogger("LoggerGinasio");
    private static final String DATAPATH = "files//";
    private static final ConfigLeitor configReader = new ConfigLeitor();

    /**
     * Grava alterações num ficheiro JSON específico, estruturando os dados no formato desejado.
     *
     * <p>
     * @param tipoFicheiro O tipo de ficheiro a ser gravado, utilizado para determinar o caminho do ficheiro.
     * </p>
     *
     * <p>
     * @param jsonArray A estrutura de dados JSON a ser gravada no ficheiro.
     * </p>
     */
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


