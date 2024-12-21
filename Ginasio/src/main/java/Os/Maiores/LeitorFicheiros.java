package Os.Maiores;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.rmi.RemoteException;

public class LeitorFicheiros {
    private final Logger log = LogManager.getLogger(LeitorFicheiros.class);

    public File readFile(String filePath) {
        final String DATAPATH = "files//";
        File file = new File(DATAPATH +filePath);

        if (!file.exists()) {
            boolean createdFile;
            try {
                createdFile = file.createNewFile();
            } catch (IOException e) {
                log.error("Erro ao criar o ficheiro: {}", e.getMessage());
                throw new RuntimeException("Ficheiro não encontrado");
            }

            if (createdFile) {
                log.info("Ficheiro de estudantes vazio. Criado: {}", filePath);
            }
        }

        return file;
    }
}
