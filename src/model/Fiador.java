package model;

public class Fiador {
    private String nome;
    private String cpf;
    private String telefone;
    private Endereco endereco;
    public Fiador(String nome,String cpf,String telefone,Endereco endereco){
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTelefone() {
        return telefone;
    }

    //criar o construtor, getters e setters
    public Boolean validarDados(){
        if(nome == null || telefone == null || cpf == null || endereco == null){
            return false;

        }
        return true;
    }
}
