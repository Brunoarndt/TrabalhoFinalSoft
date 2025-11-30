package dados;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class HistoricoTest {

    @Test
    public void testConstrutor() {
        Date d = new Date();
        Historico h = new Historico(d, "Descrição", "Obs");

        assertEquals(d, h.getData());
        assertEquals("Descrição", h.getDescricao());
        assertEquals("Obs", h.getObservacao());
    }
}
