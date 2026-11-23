package model;

import enums.CategoriaIMovel;
import enums.FinalidadeImovel;
import enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;

public class Casa extends ImovelResidencial{
    public Casa(CategoriaIMovel categoria, FinalidadeImovel finalidade, SituacaoImovel situacao,
                LocalDate dataConstrucao, LocalDate dataAnuncio, Double area, Endereco endereco,
                Double valorSugerido, List<ClienteProprietario> proprietarios) {
        super(categoria, finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
    }
    //vai herdar os atributos de Imovel e ImovelResidencial

    @Override
    public String gerarFichaDetalhada(){
        return super.gerarFichaDetalhada();
    }
    @Override
    public Boolean validarCaracteristicas(){}


}
