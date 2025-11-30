package dados;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Paciente {
    private int id;
    private String nome;
    private Date dataNascimento;
    private String condicao;
    private String alergias;
    private String fotoPerfil;

    private List<Medicamento> listaMedicamentos;
    private List<Historico> historicoMedico;
    private List<Sintoma> sintomasRegistrados;
    private List<Tarefa> listaTarefas;
    private List<Compromisso> agenda;
    private Familiar responsavel;

    public Paciente(int id, String nome, Date dataNascimento, String condicao, String alergias, String fotoPerfil, Familiar responsavel) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.condicao = condicao;
        this.alergias = alergias;
        this.fotoPerfil = fotoPerfil;
        this.responsavel = responsavel;

        this.listaMedicamentos = new ArrayList<>();
        this.historicoMedico = new ArrayList<>();
        this.sintomasRegistrados = new ArrayList<>();
        this.listaTarefas = new ArrayList<>();
        this.agenda = new ArrayList<>();
    }

    public void adicionarMedicamento(Medicamento m) {
        this.listaMedicamentos.add(m);
    }

    public List<Historico> verHistorico() {
        return this.historicoMedico;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Date getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(Date dataNascimento) { this.dataNascimento = dataNascimento; }
    public String getCondicao() { return condicao; }
    public void setCondicao(String condicao) { this.condicao = condicao; }
    public String getAlergias() { return alergias; }
    public void setAlergias(String alergias) { this.alergias = alergias; }
    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String fotoPerfil) { this.fotoPerfil = fotoPerfil; }
    public Familiar getResponsavel() { return responsavel; }
    public void setResponsavel(Familiar responsavel) { this.responsavel = responsavel; }
    public List<Medicamento> getListaMedicamentos() { return listaMedicamentos; }
    public List<Sintoma> getSintomasRegistrados() { return sintomasRegistrados; }
    public List<Tarefa> getListaTarefas() { return listaTarefas; }
    public List<Compromisso> getAgenda() { return agenda; }
}
