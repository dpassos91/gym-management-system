package com.ginasio;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;
import java.io.StringReader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GestaoGinasioTest {
    private GestaoGinasio ginasio;
    private Scanner scanner;

    @BeforeEach
    public void setUp() {
        String input = "anocas\n 456\n não\n";
        scanner = new Scanner(new StringReader(input));
        //TODO
        // Adaptar teste unitário
        ginasio = new GestaoGinasio();
    }

    @Test
    public void encriptaPassword(){
        String passwordDesencriptada = "456";

        try {
            assertNotEquals(passwordDesencriptada, Encriptacao.encriptaPassword(passwordDesencriptada));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void desencriptaPassword(){
        String paswordEncriptada = "Sn34S6NTBB+XqB6Sqy4uaP+mixJ9IwuXIoj4W2Wcpw==";

        try {
            String passwordDesencriptada = Encriptacao.desencriptaPassword(paswordEncriptada);
            assertEquals(passwordDesencriptada, Encriptacao.desencriptaPassword(paswordEncriptada));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testLoginSucesso() {
        String username = "anocas";


        ginasio.inicializarSubscricoes();
        ginasio.inicializarUtilizadores();

        Utilizador utilizador = ginasio.getUtilizadores().get(username);
        assertNotNull(utilizador);

        assertInstanceOf(Professor.class, utilizador);
        assertEquals("Ana", utilizador.getNome());
    }

    @Test
    public void testLoginFalha() {
        String username = "anocas";
        String paswordEncriptada = "Sn34S6NTBB+XqB6Sqy4uaP+mixJ9IwuXIoj4W2Wcpw==";
        String passwordDesencriptada = "456";

        try {
            passwordDesencriptada = Encriptacao.desencriptaPassword(paswordEncriptada);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertNotNull(passwordDesencriptada);

        try {
            assertEquals(passwordDesencriptada, Encriptacao.desencriptaPassword(paswordEncriptada));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        ginasio.inicializarSubscricoes();
        ginasio.inicializarUtilizadores();

        Utilizador utilizador = ginasio.getUtilizadores().get(username);
        assertNotNull(utilizador);

        assertInstanceOf(Professor.class, utilizador);
        assertEquals("Ana", utilizador.getNome());
    }

    @Test
    public void testLogout() {
        // Testa se o logout é efetuado corretamente após um login bem-sucedido
        ginasio.exibirLogin();  // Primeiro realiza o login
        assertNotNull(ginasio.getUtilizadorActual());

        ginasio.logout();
        assertNull(ginasio.getUtilizadorActual());
    }
}