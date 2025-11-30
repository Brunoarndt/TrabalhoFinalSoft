package dados;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class CompromissoTest {

    private Compromisso compromisso;
    private Familiar familiar;

    @BeforeEach
    public void setup() {
        compromisso = new Compromisso(
                LocalDateTime.of(2025, 1, 1, 10, 0),
                "Clínica",
                "Consulta mensal"
        );

        Endereco e = new Endereco("Rua A", "Cidade", "Estado", "00000-000");
        familiar = new Familiar(1, "Maria", "maria@teste.com", "123", "9999-9999", e, "Filha");
    }

    @Test
    public void testAdicionarParticipante() {
        compromisso.adicionarParticipante(familiar);

        assertEquals(1, compromisso.getParticipantes().size());
        assertTrue(compromisso.getParticipantes().contains(familiar));
    }

    @Test
    public void testSetters() {
        LocalDateTime novaData = LocalDateTime.of(2025, 2, 1, 8, 30);
        compromisso.setDataHora(novaData);
        compromisso.setLocal("Hospital");
        compromisso.setDescricao("Exame");

        assertEquals(novaData, compromisso.getDataHora());
        assertEquals("Hospital", compromisso.getLocal());
        assertEquals("Exame", compromisso.getDescricao());
    }
}
