package dados;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class PacienteTest {

    @Test
    public void testAdicionarMedicamento() {
        Endereco e = new Endereco("Rua", "Cidade", "Estado", "00000-000");
        Familiar f = new Familiar(1, "Ana", "ana@mail.com", "123", "9999", e, "Filha");

        Paciente p = new Paciente(10, "Carlos", new Date(), "Alzheimer", "Nenhuma", "foto.png", f);

        Medicamento med = new Medicamento("Nome", "5mg", "1x dia", "url", null);

        p.adicionarMedicamento(med);

        assertEquals(1, p.getListaMedicamentos().size());
        assertTrue(p.getListaMedicamentos().contains(med));
    }
}
