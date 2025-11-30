package negocio;
import dados.*;
import java.util.ArrayList;
import java.util.List;

public class Sistema {

    private static Sistema instance;

    private List<Paciente> pacientesCadastrados;
    private List<Usuario> usuariosCadastrados;
    private List<Medicamento> medicamentosCadastrados;

    private Sistema() {
        this.pacientesCadastrados = new ArrayList<>();
        this.usuariosCadastrados = new ArrayList<>();
        this.medicamentosCadastrados = new ArrayList<>();
    }

    public static Sistema getInstance() {
        if (instance == null) {
            instance = new Sistema();
        }
        return instance;
    }

    public List<Paciente> busca(Filtro filtro, String valor) {
        List<Paciente> resultado = new ArrayList<>();
        if (filtro == Filtro.NOME) {
            for (Paciente p : pacientesCadastrados) {
                if (p.getNome().contains(valor)) {
                    resultado.add(p);
                }
            }
        }
        return resultado;
    }

    public boolean cadastrarPaciente(Paciente p) {
        if (p != null) {
            return this.pacientesCadastrados.add(p);
        }
        return false;
    }

    public Usuario autenticar(String email, String senha) {
        for (Usuario u : usuariosCadastrados) {
            if (u.login(senha, email)) {
                return u;
            }
        }
        return null;
    }

    public boolean adicionarMedicamento(Medicamento m, Paciente p) {
        if (p != null && m != null) {
            p.adicionarMedicamento(m);
            this.medicamentosCadastrados.add(m);
            return true;
        }
        return false;
    }

    public boolean registrarSintoma(Sintoma s, Paciente p) {
        if (p != null && s != null) {
            p.getSintomasRegistrados().add(s);
            return true;
        }
        return false;
    }

    public boolean agendarCompromisso(Compromisso c, Paciente p) {
        if (p != null && c != null) {
            p.getAgenda().add(c);
            return true;
        }
        return false;
    }

    public boolean atribuirTarefa(Tarefa t, Usuario responsavel) {
        if (t != null && responsavel != null) {
            t.setResponsavel(responsavel);
            return true;
        }
        return false;
    }
    
    //método auxiliar que não ta no uml
    public void adicionarUsuario(Usuario u) {
        this.usuariosCadastrados.add(u);
    }
}
