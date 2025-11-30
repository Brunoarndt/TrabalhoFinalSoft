package dados;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class TarefaTest {

    @Test
    public void testConcluirTarefa() {
        Endereco end = new Endereco("Rua", "Cidade", "Estado", "00000-000");
        Familiar fam = new Familiar(1, "Maria", "m@mail.com", "123", "9999", end, "Filha");

        Tarefa t = new Tarefa("Comprar medicamento", new Date(), 5, fam);

        assertEquals(StatusTarefa.PENDENTE, t.getStatus());
        t.concluirTarefa();
        assertEquals(StatusTarefa.CONCLUIDA, t.getStatus());
    }
}
