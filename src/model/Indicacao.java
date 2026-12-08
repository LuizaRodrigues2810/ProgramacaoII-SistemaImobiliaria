package model;

public class Indicacao {
    private String nome;
    private String telefone;
    private String observacao;

    public Indicacao(String nome, String telefone, String observacao) {
        this.nome = nome;
        this.telefone = telefone;
        this.observacao = observacao;
    }

    public String getResumoIndicacao() {
        throw new UnsupportedOperationException("A implementar");
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
