package dados;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProfissionalTest {

    @Test
    public void construtorEGettersDevemRetornarValoresInformados() {
        Endereco end = new Endereco("Rua Prof", "CidadeX", "EstadoY", "12345-678");
        Profissional prof = new Profissional(
                42,
                "Dr. Pedro",
                "pedro@clinica.com",
                "segredo",
                "99999-4242",
                end,
                "CRM-00042",
                "Neurologia",
                "Médico"
        );

        assertEquals(42, prof.getId());
        assertEquals("Dr. Pedro", prof.getNome());
        assertEquals("pedro@clinica.com", prof.getEmail());
        assertEquals("99999-4242", prof.getTelefone());
        assertSame(end, prof.getEndereco());

        assertEquals("CRM-00042", prof.getRegistro());
        assertEquals("Neurologia", prof.getEspecialidade());
        assertEquals("Médico", prof.getTipoProfissional());
    }

    @Test
    public void settersDevemAtualizarOsCampos() {
        Endereco end = new Endereco("Rua A", "CidadeA", "EstadoA", "00000-000");
        Profissional prof = new Profissional(1, "Nome", "a@b.com", "pwd", "1111", end, "REG1", "Cardio", "Enfermeiro");

        prof.setRegistro("REG2");
        prof.setEspecialidade("Geriatria");
        prof.setTipoProfissional("Médico");

        assertEquals("REG2", prof.getRegistro());
        assertEquals("Geriatria", prof.getEspecialidade());
        assertEquals("Médico", prof.getTipoProfissional());
    }

    @Test
    public void deveHerdarComportamentoDeLoginDaClasseUsuario() {
        Endereco end = new Endereco("Rua Login", "CidadeL", "EstadoL", "22222-222");
        Profissional prof = new Profissional(2, "Dr. Login", "login@ex.com", "minhaSenha", "8888", end, "CRM-88", "Clinico", "Médico");

        // login correto
        assertTrue(prof.login("minhaSenha", "login@ex.com"));

        // senha incorreta
        assertFalse(prof.login("senhaErrada", "login@ex.com"));

        // email incorreto
        assertFalse(prof.login("minhaSenha", "outra@ex.com"));
    }
}
