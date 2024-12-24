package Os.Maiores;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class LeitorFicheiros {
    private final Logger log = LogManager.getLogger("LoggerGinasio");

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
        log.info("Ficheiro de alunos lido com sucesso. A criar alunos...");
        return file;

    }
}
