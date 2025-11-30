package dados;
import java.util.Date;

public class Sintoma {
    private Date dataHora;
    private TipoSintoma tipo;
    private int intensidade;
    private String relato;
    private Usuario registradoPor;

    public Sintoma(Date dataHora, TipoSintoma tipo, int intensidade, String relato, Usuario registradoPor) {
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.intensidade = intensidade;
        this.relato = relato;
        this.registradoPor = registradoPor;
    }
    
    public Date getDataHora() { return dataHora; }
    public void setDataHora(Date dataHora) { this.dataHora = dataHora; }
    public TipoSintoma getTipo() { return tipo; }
    public void setTipo(TipoSintoma tipo) { this.tipo = tipo; }
    public int getIntensidade() { return intensidade; }
    public void setIntensidade(int intensidade) { this.intensidade = intensidade; }
    public String getRelato() { return relato; }
    public void setRelato(String relato) { this.relato = relato; }
    public Usuario getRegistradoPor() { return registradoPor; }
    public void setRegistradoPor(Usuario registradoPor) { this.registradoPor = registradoPor; }
}
