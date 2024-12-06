package Os.Maiores;

import org.junit.*;
import java.io.*;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GestaoGinasioTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private ByteArrayInputStream inContent;
    private GestaoGinasio gestaoGinasio;

    @Before
    public void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void testLoginSucesso() {
        String data = "Filipe\n12345\n";
        inContent = new ByteArrayInputStream(data.getBytes());
        gestaoGinasio = new GestaoGinasio(new Scanner(inContent));

        gestaoGinasio.exibirLogin();

        assertTrue(outContent.toString().contains("Login efetuado com sucesso"));
    }

    @Test
    public void testLoginFalha() {
        String data = "Filipe\nsenhaErrada\n";
        inContent = new ByteArrayInputStream(data.getBytes());
        gestaoGinasio = new GestaoGinasio(new Scanner(inContent));

        gestaoGinasio.exibirLogin();

        assertTrue(outContent.toString().contains("Credenciais inválidas"));
    }
}
