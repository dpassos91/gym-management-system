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
