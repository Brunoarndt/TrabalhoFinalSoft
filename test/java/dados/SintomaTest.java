package dados;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class SintomaTest {

    @Test
    public void testConstrutor() {
        Endereco end = new Endereco("Rua", "Cidade", "Estado", "00000-000");
        Familiar fam = new Familiar(1, "João", "j@mail.com", "123", "9999", end, "Filho");

        Date d = new Date();

        Sintoma s = new Sintoma(d, TipoSintoma.APATIA, 3, "Calmo", fam);

        assertEquals(d, s.getDataHora());
        assertEquals(TipoSintoma.APATIA, s.getTipo());
        assertEquals(3, s.getIntensidade());
        assertEquals("Calmo", s.getRelato());
        assertEquals(fam, s.getRegistradoPor());
    }
}
