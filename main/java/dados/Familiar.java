package dados;

public class Familiar extends Usuario {
    private String parentesco;

    public Familiar(int id, String nome, String email, String senha, String telefone, Endereco endereco, String parentesco) {
        super(id, nome, email, senha, telefone, endereco);
        this.parentesco = parentesco;
    }

    public void cadastrarPaciente() {
        System.out.println("Iniciando cadastro de paciente pelo familiar " + this.nome);
    }

    public String getParentesco() { return parentesco; }
    public void setParentesco(String parentesco) { this.parentesco = parentesco; }    
}
