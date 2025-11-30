package dados;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FamiliarTest {

    @Test
    public void testConstrutorEGetters() {
        Endereco e = new Endereco("Rua A", "Cidade", "Estado", "00000-000");
        Familiar f = new Familiar(3, "João", "joao@mail.com", "123", "9999", e, "Irmão");

        assertEquals("Irmão", f.getParentesco());
        assertEquals("João", f.getNome());
    }

    @Test
    public void testSetParentesco() {
        Endereco e = new Endereco("Rua B", "Cidade", "Estado", "00000-000");
        Familiar f = new Familiar(3, "João", "joao@mail.com", "123", "9999", e, "Pai");

        f.setParentesco("Filho");
        assertEquals("Filho", f.getParentesco());
    }
}
