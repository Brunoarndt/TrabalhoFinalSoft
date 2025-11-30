package dados;
import java.time.LocalDateTime;

public class RegistraMedicamento {
    private LocalDateTime dataHora;
    private String observacao;

    public RegistraMedicamento(LocalDateTime dataHora, String observacao ) {
        this.dataHora = dataHora;
        this.observacao = observacao;
    }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}
