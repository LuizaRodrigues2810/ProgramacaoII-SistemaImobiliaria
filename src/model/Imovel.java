package model;

import enums.CategoriaIMovel;
import enums.FinalidadeImovel;
import enums.SituacaoImovel;
import java.time.LocalDate;
import java.util.List;

public abstract class Imovel {
    protected CategoriaIMovel categoria;
    private FinalidadeImovel finalidade;
    private SituacaoImovel situacao;
    private LocalDate dataConstrucao;
    private LocalDate dataAnuncio;
    private Double area;
    private Endereco endereco;
    private Double valorSugerido;
    private List<ClienteProprietario> proprietarios;

    public Imovel(CategoriaIMovel categoria, FinalidadeImovel finalidade,
                  SituacaoImovel situacao, LocalDate dataConstrucao,
                  LocalDate dataAnuncio, Double area, Endereco endereco,
                  Double valorSugerido, List<ClienteProprietario> proprietarios) {

        this.categoria = categoria;
        this.finalidade = finalidade;
        this.situacao = situacao;
        this.dataConstrucao = dataConstrucao;
        this.dataAnuncio = dataAnuncio;
        this.area = area;
        this.endereco = endereco;
        this.valorSugerido = valorSugerido;
        this.proprietarios = proprietarios;
    }
    //precisa criar construtor, getters e setters


    public String gerarFichaDetalhada() {
        return  "\nCategoria: " + categoria +
                "\nFinalidade: " + finalidade +
                "\nSituação: " + situacao +
                "\nData de construção: " + dataConstrucao +
                "\nData do anúncio: " + dataAnuncio +
                "\nÁrea: " + area + " m²" +
                "\nEndereço: " + endereco +
                "\nValor sugerido: R$ " + valorSugerido +
                "\nProprietários: " + proprietarios;
    }
    public  void alterarSituacao(){}
    public void alterarFinalidade(){}
    public Boolean validarCaracteristicas(){}
}
