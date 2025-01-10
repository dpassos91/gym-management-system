package com.ginasio;

import java.io.FileInputStream;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * <p><b>Uma classe utilitária para lidar com a leitura de ficheiros de configuração
 * e recuperação de propriedades.</b></p>
 *
 * <p>Esta classe fornece funcionalidades para carregar propriedades a partir de
 * um ficheiro de configuração e obter valores específicos de propriedades
 * com base em chaves fornecidas.</p>
 */
public class ConfigLeitor {
    private final Logger logger = Logger.getLogger(
            Thread.currentThread().getStackTrace()[0].getClassName());

    //This is used to read from properties files and returns properties object
    public Properties initProp() {
        Properties properties = new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream("src/main/resources/config.properties");
            properties.load(fileInputStream);
        } catch (Exception e) {
            logger.info("Impossível ler ficheiro de propriedades.");
        }
        return properties;
    }

    /**
     * <p><b>Obtém o valor da chave especificada do ficheiro de configuração.</b></p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>key</code>: A chave da propriedade cujo valor precisa de ser obtido.</li>
     * </ul>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>O valor da propriedade associado à chave fornecida, ou <code>null</code>
     *       se a chave não for encontrada.</li>
     * </ul>
     */
    public String getProperty(String key) {
        ConfigLeitor configReader = new ConfigLeitor();
        Properties properties = configReader.initProp();
        return properties.getProperty(key);
    }
}