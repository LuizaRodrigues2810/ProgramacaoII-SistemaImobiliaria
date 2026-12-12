package model.enums;

public enum Sexo {
    FEMININO("Feminino"),
    MASCULINO("Masculino"),
    PREFIRO_NAO_INFORMAR("Prefiro não informar");

    private final String descricao;

    Sexo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
