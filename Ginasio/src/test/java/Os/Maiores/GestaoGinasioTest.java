package Os.Maiores;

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
        String input = "anocas\n456\nnão\n";
        scanner = new Scanner(new StringReader(input));
        ginasio = new GestaoGinasio(scanner);
    }

    @Test
    public void testLoginSucesso() {
        ginasio.exibirLogin();
        assertNotNull(ginasio.getUtilizadorActual());
        assertTrue(ginasio.getUtilizadorActual() instanceof Professor);
        assertEquals("Ana", ginasio.getUtilizadorActual().getNome());
    }

    @Test
    public void testLoginFalha() {
        String input = "anocas\nincorrecta\nnão\n";  // Entrada com senha incorreta e depois não tentar novamente
        scanner = new Scanner(new StringReader(input));
        ginasio = new GestaoGinasio(scanner);

        ginasio.exibirLogin();
        assertNull(ginasio.getUtilizadorActual());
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


