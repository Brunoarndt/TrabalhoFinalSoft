package dados;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MedicamentoTest {

    @Test
    public void testAdicionarRegistro() {
        Endereco e = new Endereco("Rua", "Cidade", "Estado", "00000-000");
        Profissional p = new Profissional(1, "Dr", "dr@mail.com", "123", "9999", e, "CRM123", "Geriatria", "Médico");

        Medicamento m = new Medicamento("Rivastigmina", "10mg", "2x dia", "url.com", p);

        RegistraMedicamento r = new RegistraMedicamento(java.time.LocalDateTime.now(), "Aplicado");
        m.adicionarRegistro(r);

        assertEquals(1, m.getRegistrosAdministracao().size());
        assertTrue(m.getRegistrosAdministracao().contains(r));
    }
}
