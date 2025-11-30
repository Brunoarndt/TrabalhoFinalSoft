package dados;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class RegistraMedicamentoTest {

    @Test
    public void testConstrutor() {
        LocalDateTime t = LocalDateTime.now();
        RegistraMedicamento r = new RegistraMedicamento(t, "Ok");

        assertEquals(t, r.getDataHora());
        assertEquals("Ok", r.getObservacao());
    }
}
