package model;

import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.StatusImovelInvalidoException;

import java.time.LocalDate;
import java.util.List;

public abstract class Imovel {
    private static int proximoCodigo = 1;
    private int codigo;
    protected CategoriaImovel categoria;
    private FinalidadeImovel finalidade;
    private SituacaoImovel situacao;
    private LocalDate dataConstrucao;
    private LocalDate dataAnuncio;
    private Double area;
    private Endereco endereco;
    private Double valorSugerido;
    private List<ClienteProprietario> proprietarios;

    protected Imovel(FinalidadeImovel finalidade,
                  SituacaoImovel situacao, LocalDate dataConstrucao,
                  LocalDate dataAnuncio, Double area, Endereco endereco,
                  Double valorSugerido, List<ClienteProprietario> proprietarios) {
        this.codigo = proximoCodigo++;
        this.finalidade = finalidade;

        if (situacao != null) {
            this.situacao = situacao;
        } else {
            this.situacao = SituacaoImovel.DISPONIVEL;
        }

        this.dataConstrucao = dataConstrucao;

        if (dataAnuncio != null) {
            this.dataAnuncio = dataAnuncio;
        } else {
            this.dataAnuncio = LocalDate.now();
        }

        this.area = area;
        this.endereco = endereco;
        this.valorSugerido = valorSugerido;
        this.proprietarios = proprietarios;
    }
 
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

    public Double getArea() {
        return area;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public Double getValorSugerido() {
        return valorSugerido;
    }

    public List<ClienteProprietario> getProprietarios() {
        return proprietarios;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public void setDataConstrucao(LocalDate dataConstrucao) {
        this.dataConstrucao = dataConstrucao;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public int getCodigo(){
        return this.codigo;
    }

    public void setValorSugerido(Double valorSugerido) {
        this.valorSugerido = valorSugerido;
    }

    public void setProprietarios(List<ClienteProprietario> proprietarios) {
        this.proprietarios = proprietarios;
    }

    public void alterarSituacao(SituacaoImovel novaSituacao) throws StatusImovelInvalidoException {
        if (novaSituacao == null) {
            throw new StatusImovelInvalidoException("A nova situação do imóvel não pode ser nula.");
        }
        boolean alterado = false;

        if (this.situacao == SituacaoImovel.DISPONIVEL && novaSituacao == SituacaoImovel.VENDIDO
                && this.finalidade == FinalidadeImovel.VENDA) {
            this.situacao = novaSituacao;
            alterado = true;
        }

        if (this.situacao == SituacaoImovel.DISPONIVEL && novaSituacao == SituacaoImovel.LOCADO
                && this.finalidade == FinalidadeImovel.LOCACAO) {
            this.situacao = novaSituacao;
            alterado = true;
        }

        if (this.situacao == SituacaoImovel.LOCADO && novaSituacao == SituacaoImovel.DISPONIVEL
                && this.finalidade == FinalidadeImovel.LOCACAO) {
            this.situacao = novaSituacao;
            this.dataAnuncio = LocalDate.now();
            alterado = true;
        }

        if (!alterado) {
            throw new StatusImovelInvalidoException("Transação inválida");
        }
    }
    public void alterarFinalidade(FinalidadeImovel novaFinalidade) throws  StatusImovelInvalidoException{
        if(this.situacao == SituacaoImovel.DISPONIVEL){
            this.finalidade = novaFinalidade;
            this.dataAnuncio = LocalDate.now();
        }else{
            throw new StatusImovelInvalidoException("Imovel inválido");
        }
    }
    private String formatarProprietarios() {
        if (proprietarios == null || proprietarios.isEmpty()) {
            return "Nenhum";
        }

        String resultado = "";
        for (ClienteProprietario p : proprietarios) {
            resultado = resultado + "\n  - " + p.getResumoProprietario();
        }
        return resultado;
    }
    public abstract String gerarFichaDetalhada();

    protected String gerarFichaBase() {
        return "\nCódigo: " + codigo +
                "\nCategoria: " + categoria +
                "\nFinalidade: " + finalidade +
                "\nSituação: " + situacao +
                "\nData de construção: " + dataConstrucao +
                "\nData do anúncio: " + dataAnuncio +
                "\nÁrea: " + area + " m²" +
                "\nEndereço: " + endereco +
                "\nValor sugerido: R$ " + valorSugerido +
                "\nProprietários:" + formatarProprietarios();
    }

    public abstract boolean validarCaracteristicas();

    protected boolean validarCaracteristicasBase(){
        if (getArea() == null || getArea() <= 0) {
            return false;
        }
        if (getEndereco() == null) {
            return false;
        }
        if (getDataAnuncio() == null) {
            return false;
        }
        if (getValorSugerido() == null || getValorSugerido() <= 0) {
            return false;
        }
        if (getProprietarios() == null || getProprietarios().isEmpty()) {
            return false;
        }
        return true;
    }

}
