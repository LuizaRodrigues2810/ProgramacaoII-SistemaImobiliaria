package model;

import java.time.LocalDate;
import java.util.List;
import model.enums.FinalidadeImovel;
import model.enums.CategoriaImovel;

public class Terreno extends Imovel {
    private double largura;
    private double comprimento;
    private boolean possuiAcliveDeclive;

    public Terreno(FinalidadeImovel finalidade, LocalDate dataConstrucao, double area, Endereco endereco, double valorSugerido, List<ClienteProprietario> proprietarios, double largura, double comprimento, boolean possuiAcliveDeclive) {
        super(finalidade, dataConstrucao, area, endereco, valorSugerido, proprietarios);
        this.categoria = CategoriaImovel.TERRENO;
        this.largura = largura;
        this.comprimento = comprimento;
        this.possuiAcliveDeclive = possuiAcliveDeclive;
    }

    @Override
    public String gerarFichaDetalhada() {
        throw new UnsupportedOperationException("A implementar");
    }

    @Override
    public boolean validarCaracteristicas() {
        throw new UnsupportedOperationException("A implementar");
    }

    public double getLargura() {
        return largura;
    }

    public double getComprimento() {
        return comprimento;
    }

    public boolean getPossuiAcliveDeclive() {
        return possuiAcliveDeclive;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public void setComprimento(double comprimento) {
        this.comprimento = comprimento;
    }

    public void setPossuiAcliveDeclive(boolean possuiAcliveDeclive) {
        this.possuiAcliveDeclive = possuiAcliveDeclive;
    }
}
