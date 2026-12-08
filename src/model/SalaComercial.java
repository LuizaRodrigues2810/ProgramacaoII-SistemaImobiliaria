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
        super(categoria, finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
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
                "\n Quantidade de banheiros:"+getQtdBanheiros()+
                "\n Quantidade de comodos:"+getQtdComodos();
    }
    @Override
    public boolean validarCaracteristicas(){
        if (!super.validarCaracteristicas()) {
            return false;
        }

        if (getArea() == null || getArea() <= 0) {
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
