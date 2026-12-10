package model;

public class Fiador extends Pessoa {
    private String telefone;

    public Fiador(String nome, String cpf, Endereco endereco, String telefone) {
        super(nome, cpf, endereco);
        this.telefone = telefone;
    }

    public boolean validarDados() {
        throw new UnsupportedOperationException("A implementar");
    }

    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

}
