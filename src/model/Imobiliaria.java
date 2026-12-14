package model;
public class Imobiliaria {
    public static final Double TAXA_IMOBILIARIA_VENDA = 0.06;
    public static final Double TAXA_IMOBILIARIA_LOCACAO = 0.10;

    private String nome;

    public Imobiliaria(String nome){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("O nome da imobiliária é obrigatório.");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da imobiliária é obrigatório.");
        }
        this.nome = nome;
    }
}
