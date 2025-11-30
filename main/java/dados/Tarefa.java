package dados;
import java.util.Date;

public class Tarefa {
    private String descricao;
    private Date prazo;
    private int prioridade;
    private StatusTarefa status;
    private Usuario criadaPor;
    private Usuario responsavel;

    public Tarefa(String descricao, Date prazo, int prioridade, Usuario criadaPor) {
        this.descricao = descricao;
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.status = StatusTarefa.PENDENTE;
        this.criadaPor = criadaPor;
    }

    public boolean concluirTarefa() {
        this.status = StatusTarefa.CONCLUIDA;
        return true;
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Date getPrazo() { return prazo; }
    public void setPrazo(Date prazo) { this.prazo = prazo; }
    public int getPrioridade() { return prioridade; }
    public void setPrioridade(int prioridade) { this.prioridade = prioridade; }
    public StatusTarefa getStatus() { return status; }
    public void setStatus(StatusTarefa status) { this.status = status; }
    public Usuario getCriadaPor() { return criadaPor; }
    public void setCriadaPor(Usuario criadaPor) { this.criadaPor = criadaPor; }
    public Usuario getResponsavel() { return responsavel; }
    public void setResponsavel(Usuario responsavel) { this.responsavel = responsavel; }
}
