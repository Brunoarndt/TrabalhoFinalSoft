package dados;
import java.util.ArrayList;
import java.util.List;

public class Medicamento {
    private String nome;
    private String dosagem;
    private String frequencia;
    private String bulaUrl;
    private Profissional prescritoPor;
    private List<RegistraMedicamento> registrosAdministracao;

    public Medicamento(String nome, String dosagem, String frequencia, String bulaUrl, Profissional prescritoPor) {
        this.nome = nome;
        this.dosagem = dosagem;
        this.frequencia = frequencia;
        this.bulaUrl = bulaUrl;
        this.prescritoPor = prescritoPor;
        this.registrosAdministracao = new ArrayList<>();
    }

    public void adicionarRegistro(RegistraMedicamento registro) {
        this.registrosAdministracao.add(registro);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDosagem() { return dosagem; }
    public void setDosagem(String dosagem) { this.dosagem = dosagem; }
    public String getFrequencia() { return frequencia; }
    public void setFrequencia(String frequencia) { this.frequencia = frequencia; }
    public String getBulaUrl() { return bulaUrl; }
    public void setBulaUrl(String bulaUrl) { this.bulaUrl = bulaUrl; }
    public Profissional getPrescritoPor() { return prescritoPor; }
    public void setPrescritoPor(Profissional prescritoPor) { this.prescritoPor = prescritoPor; }
    public List<RegistraMedicamento> getRegistrosAdministracao() { return registrosAdministracao; }
}
