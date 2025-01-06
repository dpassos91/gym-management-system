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
    public void testLoginSucesso() {
        ginasio.exibirLogin();
        assertNotNull(ginasio.getUtilizadorActual());
        assertInstanceOf(Professor.class, ginasio.getUtilizadorActual());
        assertEquals("Ana", ginasio.getUtilizadorActual().getNome());
    }

    @Test
    public void testLoginFalha() {
        String input = "anocas\n incorrecta\n não\n";  // Entrada com senha incorrecta e depois não tentar novamente
        scanner = new Scanner(new StringReader(input));

        //TODO
        // Adaptar teste unitário
//        ginasio = new GestaoGinasio(scanner);
//
//        ginasio.exibirLogin();
//        assertNull(ginasio.getUtilizadorActual());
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