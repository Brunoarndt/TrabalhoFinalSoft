package dados;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EnderecoTest {

    @Test
    public void testGettersSetters() {
        Endereco e = new Endereco("Rua X", "Cidade", "Estado", "00000-000");

        assertEquals("Rua X", e.getRua());
        assertEquals("Cidade", e.getCidade());
        assertEquals("Estado", e.getEstado());
        assertEquals("00000-000", e.getCep());

        e.setRua("Nova Rua");
        e.setCidade("Outra Cidade");
        e.setEstado("Outro Estado");
        e.setCep("11111-111");

        assertEquals("Nova Rua", e.getRua());
        assertEquals("Outra Cidade", e.getCidade());
        assertEquals("Outro Estado", e.getEstado());
        assertEquals("11111-111", e.getCep());
    }
}
