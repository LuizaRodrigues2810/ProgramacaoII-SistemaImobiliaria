package model;

import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;

public class SalaComercial extends Imovel{
    private Integer qtdBanheiros;
    private Integer qtdComodos;
    //FALTA A FICHA
    public SalaComercial(CategoriaImovel categoria, FinalidadeImovel finalidade,
                         SituacaoImovel situacao, LocalDate dataConstrucao,
                         LocalDate dataAnuncio, Double area, Endereco endereco,
                         Double valorSugerido, List<ClienteProprietario> proprietarios, Integer qtdBanheiros,
                         Integer qtdComodos) {
        super(finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
        this.categoria = CategoriaImovel.SALA_COMERCIAL;
        this.qtdBanheiros = qtdBanheiros;
        this.qtdComodos = qtdComodos;
    }

    public Integer getQtdBanheiros() {
        return qtdBanheiros;
    }

    public Integer getQtdComodos() {
        return qtdComodos;
    }

    public void setQtdBanheiros(Integer qtdBanheiros) {
        this.qtdBanheiros = qtdBanheiros;
    }

    public void setQtdComodos(Integer qtdComodos) {
        this.qtdComodos = qtdComodos;
    }
    //criar o construtor, getters e setters
    @Override
    public String gerarFichaDetalhada(){
        return super.gerarFichaDetalhada()+
                "\nQuantidade de banheiros:"+getQtdBanheiros()+
                "\nQuantidade de comodos:"+getQtdComodos();
    }
    @Override
    public boolean validarCaracteristicas(){
        if (!super.validarCaracteristicas()) {
            return false;
        }

        if (getQtdComodos() == null || getQtdComodos() < 1) {
            return false;
        }

        if (getQtdBanheiros() == null || getQtdBanheiros() < 1) {
            return false;
        }
        return true;
    }
}
