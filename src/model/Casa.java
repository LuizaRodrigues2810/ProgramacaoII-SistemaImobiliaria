package model;
import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;

public class Casa extends ImovelResidencial{
    public Casa(FinalidadeImovel finalidade, SituacaoImovel situacao,
                LocalDate dataConstrucao, LocalDate dataAnuncio, Double area,
                Endereco endereco, Double valorSugerido, List<ClienteProprietario> proprietarios, int qtdQuartos, int qtdSuites,
                int qtdSalasEstar, int salasJantar, int vagasGaragem, boolean armarioEmbutido, String descricao) {
        super(finalidade,situacao,dataConstrucao,dataAnuncio,area,endereco,valorSugerido,proprietarios,
                qtdQuartos,qtdSuites,qtdSalasEstar,salasJantar,vagasGaragem,armarioEmbutido,descricao);
        this.categoria = CategoriaImovel.CASA;
    }
    @Override
    public String gerarFichaDetalhada(){
        return super.gerarFichaDetalhada();
    }
    @Override
    public boolean validarCaracteristicas(){
        return !(getArea() <= 0 || getQtdQuartos() < 1 || getQtdSuites() < 0
                || getQtdSalasEstar() < 0 || getQtdSalasJantar() < 0 || getVagasGaragem() < 0);
    }


}
