package model;
import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;
//ESTA OK
public class Casa extends ImovelResidencial{
    public Casa(CategoriaImovel categoria,
                FinalidadeImovel finalidade, SituacaoImovel situacao,
                LocalDate dataConstrucao, LocalDate dataAnuncio, Double area,
                Endereco endereco, Double valorSugerido, List<ClienteProprietario> proprietarios, int qtdSuites, int qtdQuartos,
                int qtdSalasEstar, int salasJantar, int vagasGaragem, boolean armarioEmbutido, String descricao) {
        super(categoria,finalidade,situacao,dataConstrucao,dataAnuncio,area,endereco,valorSugerido,proprietarios,
                qtdSuites,qtdQuartos,qtdSalasEstar,salasJantar,vagasGaragem,armarioEmbutido,descricao);
    }
    //vai herdar os atributos de Imovel e ImovelResidencial

    @Override
    public String gerarFichaDetalhada(){
        return super.gerarFichaDetalhada();
    }
    @Override
    public boolean validarCaracteristicas(){
        return super.validarCaracteristicas();
    }


}
