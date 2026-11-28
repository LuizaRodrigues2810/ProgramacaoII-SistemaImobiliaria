package model;

import java.time.LocalDate;
import java.util.List;
import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.StatusImovelInvalidoException;

public abstract class Imovel {
    protected CategoriaImovel categoria;
    private FinalidadeImovel finalidade;
    private SituacaoImovel situacao;
    private LocalDate dataConstrucao;
    private LocalDate dataAnuncio;
    private double area;
    private Endereco endereco;
    private double valorSugerido;
    private List<ClienteProprietario> proprietarios;

    protected Imovel(FinalidadeImovel finalidade, LocalDate dataConstrucao, double area, Endereco endereco, double valorSugerido, List<ClienteProprietario> proprietarios) {
        this.finalidade = finalidade;
        this.dataConstrucao = dataConstrucao;
        this.area = area;
        this.endereco = endereco;
        this.valorSugerido = valorSugerido;
        this.proprietarios = proprietarios;
        this.situacao = SituacaoImovel.DISPONIVEL;
        this.dataAnuncio = LocalDate.now();
    }

    public abstract String gerarFichaDetalhada();

    public void alterarSituacao(SituacaoImovel novaSituacao) throws StatusImovelInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public void alterarFinalidade(FinalidadeImovel novaFinalidade) throws StatusImovelInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public abstract boolean validarCaracteristicas();

    public CategoriaImovel getCategoria() {
        return categoria;
    }

    public FinalidadeImovel getFinalidade() {
        return finalidade;
    }

    public SituacaoImovel getSituacao() {
        return situacao;
    }

    public LocalDate getDataConstrucao() {
        return dataConstrucao;
    }

    public LocalDate getDataAnuncio() {
        return dataAnuncio;
    }

    public double getArea() {
        return area;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public double getValorSugerido() {
        return valorSugerido;
    }

    public List<ClienteProprietario> getProprietarios() {
        return proprietarios;
    }

    public void setDataConstrucao(LocalDate dataConstrucao) {
        this.dataConstrucao = dataConstrucao;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void setValorSugerido(double valorSugerido) {
        this.valorSugerido = valorSugerido;
    }

    public void setProprietarios(List<ClienteProprietario> proprietarios) {
        this.proprietarios = proprietarios;
    }
}
