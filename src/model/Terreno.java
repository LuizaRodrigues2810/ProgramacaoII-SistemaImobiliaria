package model;

import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import java.time.LocalDate;
import java.util.List;

public class Terreno extends Imovel{
    private double largura;
    private double comprimento;
    private boolean possuiAcliveDeclive;

    public Terreno(FinalidadeImovel finalidade,
                   Double area, Endereco endereco, Double valorSugerido,
                   List<ClienteProprietario> proprietarios,
                   double largura, double comprimento, boolean possuiAcliveDeclive) {
        super(finalidade, SituacaoImovel.DISPONIVEL,
                null, LocalDate.now(), area, endereco, valorSugerido, proprietarios);
        this.categoria = CategoriaImovel.TERRENO;
        this.largura = largura;
        this.comprimento = comprimento;
        this.possuiAcliveDeclive = possuiAcliveDeclive;
    }

    public Boolean getPossuiAcliveDeclive() {
        return possuiAcliveDeclive;
    }

    public Double getComprimento() {
        return comprimento;
    }

    public Double getLargura() {
        return largura;
    }

    public void setAcliveDeclive(boolean acliveDeclive) {
        this.possuiAcliveDeclive = acliveDeclive;
    }

    public void setComprimento(double comprimento) {
        this.comprimento = comprimento;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    //criar o construtor, getters e setters
    @Override
    public String gerarFichaDetalhada(){
        return super.gerarFichaDetalhada() +
                "\nLargura: " + getLargura() +
                "\nComprimento: " + getComprimento() +
                "\nAclive / Declive: " + getPossuiAcliveDeclive();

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
        if (getPossuiAcliveDeclive() == null) {
            return false;
        }
        if (Math.abs(getArea() - (getLargura() * getComprimento())) > 0.01) {
            return false;
        }
        return true;
    }
}
