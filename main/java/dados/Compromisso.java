package dados;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Compromisso {
    private LocalDateTime dataHora;
    private String local;
    private String descricao;
    private List<Usuario> participantes;

    public Compromisso(LocalDateTime dataHora, String local, String descricao) {
        this.dataHora = dataHora;
        this.local = local;
        this.descricao = descricao;
        this.participantes = new ArrayList<>();
    }
    
    public void adicionarParticipante(Usuario u) {
        this.participantes.add(u);
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Usuario> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(List<Usuario> participantes) {
        this.participantes = participantes;
    }
    
}
