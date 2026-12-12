package model;

public class Fiador extends Pessoa {
    private String telefone;

    public Fiador(String nome, String cpf, String telefone, Endereco endereco) {
        super(nome,cpf,endereco);
        this.telefone = telefone;

    }

    public boolean validarDados() {
        if (getNome() == null || getNome().isBlank()) {
            return false;
        }
        if (getCpf() == null || getCpf().isBlank()) {
            return false;
        }
        if (this.telefone == null || this.telefone.isBlank()) {
            return false;
        }
        if (getEndereco() == null) {
            return false;
        }
        return true;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

}
