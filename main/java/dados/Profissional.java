package dados;

public class Profissional extends Usuario {
    private String registro;
    private String especialidade;
    private String tipoProfissional;

    public Profissional(int id, String nome, String email, String senha, String telefone, Endereco endereco, String registro, String especialidade, String tipoProfissional) {
        super(id, nome, email, senha, telefone, endereco);
        this.registro = registro;
        this.especialidade = especialidade;
        this.tipoProfissional = tipoProfissional;
    }

    public String getRegistro() { return registro; }
    public void setRegistro(String registro) { this.registro = registro; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getTipoProfissional() { return tipoProfissional; }
    public void setTipoProfissional(String tipoProfissional) { this.tipoProfissional = tipoProfissional; }
}
