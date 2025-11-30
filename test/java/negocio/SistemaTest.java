package negocio;

import dados.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SistemaTest {

    private Sistema sistema;
    private Familiar familiar;
    private Profissional profissional;
    private Paciente paciente;

    @BeforeEach
    public void setup() {
        // Reset manual do singleton para evitar poluição entre testes
        // (como não há método público para limpar, recriamos via reflexão simples)
        try {
            var field = Sistema.class.getDeclaredField("instance");
            field.setAccessible(true);
            field.set(null, null);
        } catch (Exception ignored) {}

        sistema = Sistema.getInstance();

        Endereco end = new Endereco("Rua Teste", "Cidade", "Estado", "00000-000");

        familiar = new Familiar(
                1, "Ana", "ana@mail.com", "123", "9999", end, "Filha"
        );

        profissional = new Profissional(
                2, "Dr João", "dr@mail.com", "abc", "8888",
                end, "CRM-123", "Geriatria", "Médico"
        );

        sistema.adicionarUsuario(familiar);
        sistema.adicionarUsuario(profissional);

        paciente = new Paciente(
                10,
                "Carlos Almeida",
                new Date(),
                "Alzheimer",
                "Nenhuma",
                "foto.png",
                familiar
        );
    }

    // ------------------------------------------------------------
    // TESTE DO SINGLETON
    // ------------------------------------------------------------

    @Test
    public void testSingletonRetornaSempreAMesmaInstancia() {
        Sistema s1 = Sistema.getInstance();
        Sistema s2 = Sistema.getInstance();

        assertSame(s1, s2);
    }

    // ------------------------------------------------------------
    // CADASTRAR PACIENTE
    // ------------------------------------------------------------

    @Test
    public void testCadastrarPaciente() {
        boolean resultado = sistema.cadastrarPaciente(paciente);

        assertTrue(resultado);
    }

    // ------------------------------------------------------------
    // BUSCA POR FILTRO (NOME)
    // ------------------------------------------------------------

    @Test
    public void testBuscaPorNome() {
        sistema.cadastrarPaciente(paciente);

        List<Paciente> encontrados = sistema.busca(Filtro.NOME, "Carlos");

        assertEquals(1, encontrados.size());
        assertEquals("Carlos Almeida", encontrados.get(0).getNome());
    }

    // ------------------------------------------------------------
    // AUTENTICAÇÃO
    // ------------------------------------------------------------

    @Test
    public void testAutenticarUsuarioCorreto() {
        Usuario u = sistema.autenticar("ana@mail.com", "123");
        assertNotNull(u);
        assertEquals("Ana", u.getNome());
    }

    @Test
    public void testAutenticarComSenhaIncorreta() {
        Usuario u = sistema.autenticar("ana@mail.com", "errado");
        assertNull(u);
    }

    // ------------------------------------------------------------
    // ADICIONAR MEDICAMENTO
    // ------------------------------------------------------------

    @Test
    public void testAdicionarMedicamento() {
        Sistema sistema = Sistema.getInstance();

        Medicamento med = new Medicamento(
                "Donepezila",
                "10mg",
                "Diário",
                "bula.com",
                profissional
        );

        boolean ok = sistema.adicionarMedicamento(med, paciente);

        assertTrue(ok);
        assertEquals(1, paciente.getListaMedicamentos().size());
        assertEquals(med, paciente.getListaMedicamentos().get(0));
    }

    // ------------------------------------------------------------
    // REGISTRAR SINTOMA
    // ------------------------------------------------------------

    @Test
    public void testRegistrarSintoma() {
        Sintoma sintoma = new Sintoma(
                new Date(), TipoSintoma.APATIA, 3, "Calmo", familiar
        );

        boolean ok = sistema.registrarSintoma(sintoma, paciente);

        assertTrue(ok);
        assertEquals(1, paciente.getSintomasRegistrados().size());
        assertEquals(sintoma, paciente.getSintomasRegistrados().get(0));
    }

    // ------------------------------------------------------------
    // AGENDAR COMPROMISSO
    // ------------------------------------------------------------

    @Test
    public void testAgendarCompromisso() {
        Compromisso c = new Compromisso(
                LocalDateTime.of(2025, 1, 1, 10, 0),
                "Clínica",
                "Consulta"
        );

        boolean ok = sistema.agendarCompromisso(c, paciente);

        assertTrue(ok);
        assertEquals(1, paciente.getAgenda().size());
        assertEquals(c, paciente.getAgenda().get(0));
    }

    // ------------------------------------------------------------
    // ATRIBUIR TAREFA
    // ------------------------------------------------------------

    @Test
    public void testAtribuirTarefa() {
        Tarefa t = new Tarefa(
                "Levar ao médico",
                new Date(),
                5,
                familiar
        );

        boolean ok = sistema.atribuirTarefa(t, profissional);

        assertTrue(ok);
        assertEquals(profissional, t.getResponsavel());
    }
}
