package model;

import enums.CategoriaIMovel;
import enums.FinalidadeImovel;
import enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;

public class Apartamento extends ImovelResidencial{
    private Integer andar;
    private Double valorCondominio;
    private Boolean portaria24Hrs;

    public Apartamento(CategoriaIMovel categoria, FinalidadeImovel finalidade,
                       SituacaoImovel situacao, LocalDate dataConstrucao, LocalDate dataAnuncio, Double area,
                       Endereco endereco, Double valorSugerido, List<ClienteProprietario> proprietarios,Boolean portaria24Hrs,
                       Double valorCondominio,Integer andar) {
        super(categoria, finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
        this.andar = andar;
        this.valorCondominio = valorCondominio;
        this.portaria24Hrs = portaria24Hrs;
    }

    public Boolean getPortaria24Hrs() {
        return portaria24Hrs;
    }

    public Double getValorCondominio() {
        return valorCondominio;
    }

    public Integer getAndar() {
        return andar;
    }

    //criar o construtor, getters e setters
    @Override
    public String gerarFichaDetalhada(){
        return "\nAndar:"+getAndar()+
                "\nValor do condomínio:"+getValorCondominio()+
                "\nPortaria 24 Horas:"+getPortaria24Hrs();

    }
    @Override
    public Boolean validarCaracteristicas(){}
}
