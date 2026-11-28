package model;

import java.time.LocalDate;
import java.util.List;
import model.enums.FinalidadeImovel;

public abstract class ImovelResidencial extends Imovel {
    private int qtdQuartos;
    private int qtdSuites;
    private int qtdSalasEstar;
    private int qtdSalasJantar;
    private int vagasGaragem;
    private boolean possuiArmarioEmbutido;
    private String descricao;

    protected ImovelResidencial(FinalidadeImovel finalidade, LocalDate dataConstrucao, double area, Endereco endereco, double valorSugerido, List<ClienteProprietario> proprietarios, int qtdQuartos, int qtdSuites, int qtdSalasEstar, int qtdSalasJantar, int vagasGaragem, boolean possuiArmarioEmbutido, String descricao) {
        super(finalidade, dataConstrucao, area, endereco, valorSugerido, proprietarios);
        this.qtdQuartos = qtdQuartos;
        this.qtdSuites = qtdSuites;
        this.qtdSalasEstar = qtdSalasEstar;
        this.qtdSalasJantar = qtdSalasJantar;
        this.vagasGaragem = vagasGaragem;
        this.possuiArmarioEmbutido = possuiArmarioEmbutido;
        this.descricao = descricao;
    }

    public String formatarComodosResidenciais() {
        throw new UnsupportedOperationException("A implementar");
    }

    public int getQtdQuartos() {
        return qtdQuartos;
    }

    public int getQtdSuites() {
        return qtdSuites;
    }

    public int getQtdSalasEstar() {
        return qtdSalasEstar;
    }

    public int getQtdSalasJantar() {
        return qtdSalasJantar;
    }

    public int getVagasGaragem() {
        return vagasGaragem;
    }

    public boolean getPossuiArmarioEmbutido() {
        return possuiArmarioEmbutido;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setQtdQuartos(int qtdQuartos) {
        this.qtdQuartos = qtdQuartos;
    }

    public void setQtdSuites(int qtdSuites) {
        this.qtdSuites = qtdSuites;
    }

    public void setQtdSalasEstar(int qtdSalasEstar) {
        this.qtdSalasEstar = qtdSalasEstar;
    }

    public void setQtdSalasJantar(int qtdSalasJantar) {
        this.qtdSalasJantar = qtdSalasJantar;
    }

    public void setVagasGaragem(int vagasGaragem) {
        this.vagasGaragem = vagasGaragem;
    }

    public void setPossuiArmarioEmbutido(boolean possuiArmarioEmbutido) {
        this.possuiArmarioEmbutido = possuiArmarioEmbutido;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
