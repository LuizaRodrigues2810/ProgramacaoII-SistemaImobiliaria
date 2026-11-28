package model;

import java.time.LocalDate;
import java.util.List;
import model.enums.FinalidadeImovel;
import model.enums.CategoriaImovel;

public class SalaComercial extends Imovel {
    private int qtdBanheiros;
    private int qtdComodos;

    public SalaComercial(FinalidadeImovel finalidade, LocalDate dataConstrucao, double area, Endereco endereco, double valorSugerido, List<ClienteProprietario> proprietarios, int qtdBanheiros, int qtdComodos) {
        super(finalidade, dataConstrucao, area, endereco, valorSugerido, proprietarios);
        this.categoria = CategoriaImovel.SALA_COMERCIAL;
        this.qtdBanheiros = qtdBanheiros;
        this.qtdComodos = qtdComodos;
    }

    @Override
    public String gerarFichaDetalhada() {
        throw new UnsupportedOperationException("A implementar");
    }

    @Override
    public boolean validarCaracteristicas() {
        throw new UnsupportedOperationException("A implementar");
    }

    public int getQtdBanheiros() {
        return qtdBanheiros;
    }

    public int getQtdComodos() {
        return qtdComodos;
    }

    public void setQtdBanheiros(int qtdBanheiros) {
        this.qtdBanheiros = qtdBanheiros;
    }

    public void setQtdComodos(int qtdComodos) {
        this.qtdComodos = qtdComodos;
    }
}
