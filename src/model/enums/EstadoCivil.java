package model.enums;

public enum EstadoCivil {
    CASADO("Casado(a)"),
    SOLTEIRO("Solteiro(a)"),
    DIVORCIADO("Divorciado(a)"),
    VIUVO("Viúvo(a)");

    private final String descricao;

    EstadoCivil(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
