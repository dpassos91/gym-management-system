package Os.Maiores;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class GestaoGinasioTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private ByteArrayInputStream inContent;
    private GestaoGinasio gestaoGinasio;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outContent)); // Redireciona a saída do sistema para capturar mensagens.
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut); // Restaura a saída do sistema.
    }

    @Test
    public void testLoginSuccess() {
        // Inclui dados suficientes para todas as leituras esperadas, incluindo 'nextInt()' e respostas do menu
        String data = "baratheon\n123\n1\nsim\nnão\n2\nsim\nnão\n3\nsim\nnão\n4\nsim\nnão\n5\n"; // Entradas correspondentes às opções do menu, incluindo respostas "sim" e "não"
        Scanner sc = new Scanner(new ByteArrayInputStream(data.getBytes()));
        inContent = new ByteArrayInputStream(data.getBytes());
        System.setIn(inContent); // Configura a entrada simulada

        gestaoGinasio = new GestaoGinasio(sc);
        gestaoGinasio.exibirLogin();

        assertTrue(outContent.toString().contains("Login efetuado com sucesso, a redirecionar:"));
        assertNotNull(gestaoGinasio.getUtilizadorActual()); // Verifica se o utilizador está realmente logado
    }

    @Test
    public void testLoginFailure() {
        String data = "baratheon\nsenhaErrada\nnão\n"; // Certifique-se de fornecer entrada para todas as perguntas
        Scanner sc = new Scanner(new ByteArrayInputStream(data.getBytes()));
        inContent = new ByteArrayInputStream(data.getBytes());
        System.setIn(inContent);

        gestaoGinasio = new GestaoGinasio(sc);
        gestaoGinasio.exibirLogin();

        assertTrue(outContent.toString().contains("Credenciais inválidas"));
        assertNull(gestaoGinasio.getUtilizadorActual());
    }
}


