package dados;
import java.util.Date;

public class Historico {
    private Date data;
    private String descricao;
    private String observacao;

    public Historico(Date data, String descricao, String observacao) {
        this.data = data;
        this.descricao = descricao;
        this.observacao = observacao;
    }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}
