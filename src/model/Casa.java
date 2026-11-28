package model;

import java.time.LocalDate;
import java.util.List;
import model.enums.FinalidadeImovel;
import model.enums.CategoriaImovel;

public class Casa extends ImovelResidencial {

    public Casa(FinalidadeImovel finalidade, LocalDate dataConstrucao, double area, Endereco endereco, double valorSugerido, List<ClienteProprietario> proprietarios, int qtdQuartos, int qtdSuites, int qtdSalasEstar, int qtdSalasJantar, int vagasGaragem, boolean possuiArmarioEmbutido, String descricao) {
        super(finalidade, dataConstrucao, area, endereco, valorSugerido, proprietarios, qtdQuartos, qtdSuites, qtdSalasEstar, qtdSalasJantar, vagasGaragem, possuiArmarioEmbutido, descricao);
        this.categoria = CategoriaImovel.CASA;
    }

    @Override
    public String gerarFichaDetalhada() {
        throw new UnsupportedOperationException("A implementar");
    }

    @Override
    public boolean validarCaracteristicas() {
        throw new UnsupportedOperationException("A implementar");
    }
}
