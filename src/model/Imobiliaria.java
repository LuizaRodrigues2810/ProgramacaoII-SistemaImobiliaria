package model;

public class Imobiliaria {
    public static final double TAXA_IMOBILIARIA_VENDA = 0.06;
    public static final double TAXA_IMOBILIARIA_LOCACAO = 0.10;
    private String nome;

    public Imobiliaria(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
