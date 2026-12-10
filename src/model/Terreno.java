package model;

import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;

public class Terreno extends Imovel{
    private Double largura;
    private Double comprimento;
    private Boolean acliveDeclive;

    public Terreno(CategoriaImovel categoria, FinalidadeImovel finalidade, SituacaoImovel situacao, LocalDate dataConstrucao,
                   LocalDate dataAnuncio, Double area, Endereco endereco, Double valorSugerido,
                   List<ClienteProprietario> proprietarios, Double largura, Double comprimento, Boolean acliveDeclive) {
        super(categoria, finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
        this.acliveDeclive = acliveDeclive;
        this.comprimento = comprimento;
        this.largura = largura;
    }

    public Boolean getAcliveDeclive() {
        return acliveDeclive;
    }

    public Double getComprimento() {
        return comprimento;
    }

    public Double getLargura() {
        return largura;
    }

    public void setAcliveDeclive(Boolean acliveDeclive) {
        this.acliveDeclive = acliveDeclive;
    }

    public void setComprimento(Double comprimento) {
        this.comprimento = comprimento;
    }

    public void setLargura(Double largura) {
        this.largura = largura;
    }

    //criar o construtor, getters e setters
    @Override
    public String gerarFichaDetalhada(){
        return super.gerarFichaDetalhada() +
                "\nLargura: " + getLargura() +
                "\nComprimento: " + getComprimento() +
                "\nAclive / Declive: " + getAcliveDeclive();

    }
    @Override
    public boolean validarCaracteristicas(){
        if (!super.validarCaracteristicas()) {
            return false;
        }
        if (getLargura() == null || getLargura() <= 0) {
            return false;
        }
        if (getComprimento() == null || getComprimento() <= 0) {
            return false;
        }
        if (getAcliveDeclive() == null) {
            return false;
        }
        if (Math.abs(getArea() - (getLargura() * getComprimento())) > 0.01) {
            return false;
        }
        return true;
    }
}
