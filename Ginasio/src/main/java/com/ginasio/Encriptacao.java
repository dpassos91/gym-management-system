package com.ginasio;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Properties;

/**
 * A classe Encriptacao fornece mét0dos utilitários estáticos para encriptar e desencriptar senhas
 * utilizando o algoritmo de encriptação AES no modo GCM. A encriptação garante a confidencialidade
 * e integridade dos dados.
 *
 * <p>
 * Esta classe gere o armazenamento e a recuperação de uma chave secreta de encriptação AES.
 * Caso uma chave armazenada não exista previamente, uma nova chave é automaticamente gerada
 * e guardada para utilização futura.
 * </p>
 *
 * <p>
 * O processo de encriptação combina o vetor de inicialização (IV) gerado com os dados encriptados,
 * permitindo que o processo de desencriptação recupere os dados originais de forma segura.
 * O IV é crucial para garantir a aleatoriedade da encriptação e nunca deve ser reutilizado em encriptações diferentes.
 * </p>
 *
 * <p>
 * As senhas encriptadas são codificadas em Base64 para facilitar o armazenamento e a transmissão.
 * </p>
 */
public class Encriptacao {
    private static final String ALGORITHM = "AES/GCM/NoPadding";
    private static final int GCM_IV_LENGTH = 12;
    private static final int GCM_TAG_LENGTH = 16;
    private static final String KEY_FILE = "src/main/resources/secret_key.properties";
    private static SecretKey secretKey;

    static {
        try {
            loadOrGenerateKey();
        } catch (Exception e) {
            throw new RuntimeException("Falha ao inicializar a chave secreta", e);
        }
    }

    /**
     * Carrega uma chave de encriptação existente a partir de um ficheiro de propriedades
     * ou gera uma nova chave caso o ficheiro não exista ou ocorra algum erro durante o processo de carregamento.
     *
     * <p>
     * O mét0do tenta primeiro ler e descodificar a chave secreta armazenada num ficheiro designado.
     * Caso o ficheiro não seja encontrado ou ocorra algum erro durante a leitura ou descodificação,
     * o mét0do gera uma nova chave de encriptação aleatória. A chave recém-gerada é então codificada
     * e guardada no ficheiro de propriedades para uso futuro.
     * </p>
     *
     * <p>
     * Nota: A chave secreta é utilizada com o algoritmo de encriptação AES.
     * </p>
     *
     * @throws Exception Se ocorrer um erro durante o carregamento ou o salvamento da chave.
     */
    private static void loadOrGenerateKey() throws Exception {
        Properties prop = new Properties();
        try (FileInputStream input = new FileInputStream(KEY_FILE)) {
            prop.load(input);
            String encodedKey = prop.getProperty("secret_key");
            byte[] decodedKey = Base64.getDecoder().decode(encodedKey);
            secretKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, "AES");
        } catch (Exception e) {
            // Se o arquivo não existir ou houver erro, gera uma nova chave
            SecureRandom random = new SecureRandom();
            byte[] key = new byte[32]; // 256 bits
            random.nextBytes(key);
            secretKey = new SecretKeySpec(key, "AES");

            // Salva a nova chave
            String encodedKey = Base64.getEncoder().encodeToString(key);
            prop.setProperty("secret_key", encodedKey);
            try (FileOutputStream output = new FileOutputStream(KEY_FILE)) {
                prop.store(output, "Secret Key");
            }
        }
    }

    /**
     * Encripta uma senha fornecida utilizando o algoritmo AES no modo GCM.
     * A saída encriptada inclui um IV gerado aleatoriamente, que é adicionado antes dos dados encriptados.
     *
     * @param password A senha em texto simples a ser encriptada.
     * @return A senha encriptada codificada como uma string em Base64.
     * @throws Exception Se ocorrer um erro durante o processo de encriptação.
     */
    public static String encriptaPassword(String password) throws Exception {
        byte[] iv = new byte[GCM_IV_LENGTH];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH * 8, iv);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, parameterSpec);

        byte[] encryptedData = cipher.doFinal(password.getBytes());
        byte[] combined = new byte[iv.length + encryptedData.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encryptedData, 0, combined, iv.length, encryptedData.length);

        return Base64.getEncoder().encodeToString(combined);
    }

    /**
     * Desencripta uma senha encriptada utilizando o algoritmo AES no modo GCM.
     * O mét0do descodifica a entrada codificada em Base64, extrai o IV e desencripta os dados.
     *
     * @param encryptedPassword A senha encriptada como uma string codificada em Base64.
     * @return A senha desencriptada como uma string em texto simples.
     * @throws Exception Se ocorrer um erro durante o processo de desencriptação.
     */
    public static String desencriptaPassword(String encryptedPassword) throws Exception {
        byte[] combined = Base64.getDecoder().decode(encryptedPassword);
        byte[] iv = new byte[GCM_IV_LENGTH];
        byte[] encryptedData = new byte[combined.length - GCM_IV_LENGTH];

        System.arraycopy(combined, 0, iv, 0, iv.length);
        System.arraycopy(combined, iv.length, encryptedData, 0, encryptedData.length);

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH * 8, iv);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, parameterSpec);

        byte[] decryptedData = cipher.doFinal(encryptedData);
        return new String(decryptedData);
    }
}
