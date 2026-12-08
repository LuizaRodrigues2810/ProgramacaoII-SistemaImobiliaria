package model;

import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;

public abstract class ImovelResidencial extends Imovel {
    private Integer qtdQuartos;
    private Integer qtdSuites;
    private Integer qtdSalasEstar;
    private Integer qtdSalasJantar;
    private Integer vagasGaragem;
    private Boolean armarioEmbutido;
    private String descricao;
    //FALTA FORMATAR OS COMODOS
    protected ImovelResidencial(CategoriaImovel categoria,
                             FinalidadeImovel finalidade, SituacaoImovel situacao,
                             LocalDate dataConstrucao, LocalDate dataAnuncio, Double area,
                             Endereco endereco, Double valorSugerido, List<ClienteProprietario> proprietarios,int qtdSuites,int qtdQuartos,
                             int qtdSalasEstar,int salasJantar,int vagasGaragem,boolean armarioEmbutido,String descricao) {
        super(categoria, finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
        this.qtdQuartos = qtdQuartos;
        this.qtdSuites = qtdSuites;
        this.qtdSalasEstar = qtdSalasEstar;
        this.vagasGaragem = vagasGaragem;
        this.qtdSalasJantar = salasJantar;
        this.armarioEmbutido = armarioEmbutido;
        this.descricao = descricao;
    }
    public Boolean getArmarioEmbutido() {
        return armarioEmbutido;
    }
    public Integer getQtdQuartos() {
        return qtdQuartos;
    }

    public Integer getQtdSalasEstar() {
        return qtdSalasEstar;
    }

    public Integer getQtdSalasJantar() {
        return qtdSalasJantar;
    }

    public Integer getQtdSuites() {
        return qtdSuites;
    }

    public Integer getVagasGaragem() {
        return vagasGaragem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setArmarioEmbutido(Boolean armarioEmbutido) {
        this.armarioEmbutido = armarioEmbutido;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setQtdQuartos(Integer qtdQuartos) {
        this.qtdQuartos = qtdQuartos;
    }

    public void setQtdSalasEstar(Integer qtdSalasEstar) {
        this.qtdSalasEstar = qtdSalasEstar;
    }

    public void setQtdSalasJantar(Integer qtdSalasJantar) {
        this.qtdSalasJantar = qtdSalasJantar;
    }

    public void setQtdSuites(Integer qtdSuites) {
        this.qtdSuites = qtdSuites;
    }

    public void setVagasGaragem(Integer vagasGaragem) {
        this.vagasGaragem = vagasGaragem;
    }

    @Override
    public String gerarFichaDetalhada() {
        return super.gerarFichaDetalhada()+
                "\nQuantidade de quartos: " + getQtdQuartos() +
                "\nQuantidade de suítes: " + getQtdSuites()+
                "\nSalas de estar: " + getQtdSalasEstar() +
                "\nSalas de jantar: " + getQtdSalasJantar() +
                "\nVagas de garagem: " + getVagasGaragem() +
                "\nArmários embutidos: " + getArmarioEmbutido() +
                "\nDescrição: " + getDescricao();
    }
    //precisa criar construtor, getters e setters

    public String formatarComodosResidenciais(){
        return "";
    }
    @Override
    public boolean validarCaracteristicas(){
        if(!super.validarCaracteristicas()) {
            return false;
        }
        if(getArea()==null || getArea()<=0){
            return false;
        }
        if(getQtdQuartos()==null || getQtdQuartos() < 1){
            return false;
        }
        if(getQtdSuites()==null||getQtdSuites()<0){
            return false;
        }
        if(getVagasGaragem()==null||getVagasGaragem()<0){
            return false;
        }
        return true;
    }
}
