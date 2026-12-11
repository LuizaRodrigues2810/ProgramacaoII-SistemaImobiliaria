package model;

import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;

import java.time.LocalDate;
import java.util.List;
//ESTA OK
public class Apartamento extends ImovelResidencial{
    private Integer andar;
    private Double valorCondominio;
    private Boolean portaria24Hrs;

    public Apartamento(CategoriaImovel categoria,
                       FinalidadeImovel finalidade, SituacaoImovel situacao,
                       LocalDate dataConstrucao, LocalDate dataAnuncio, Double area,
                       Endereco endereco, Double valorSugerido, List<ClienteProprietario> proprietarios, int qtdQuartos, int qtdSuites,
                       int qtdSalasEstar, int salasJantar, int vagasGaragem, boolean armarioEmbutido, String descricao,
                       Integer andar,Double valorCondominio, Boolean portaria24Hrs) {
        super(finalidade,situacao,dataConstrucao,dataAnuncio,area,endereco,valorSugerido,proprietarios,
                qtdQuartos,qtdSuites,qtdSalasEstar,salasJantar,vagasGaragem,armarioEmbutido,descricao);
        this.categoria = CategoriaImovel.APARTAMENTO;
        this.andar = andar;
        this.valorCondominio = valorCondominio;
        this.portaria24Hrs = portaria24Hrs;
    }

    public void setAndar(Integer andar) {
        this.andar = andar;
    }

    public void setValorCondominio(Double valorCondominio) {
        this.valorCondominio = valorCondominio;
    }

    public void setPortaria24Hrs(Boolean portaria24Hrs) {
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

    @Override
    public String gerarFichaDetalhada(){
        return super.gerarFichaDetalhada() +
                "\nAndar:"+getAndar()+
                "\nValor do condomínio:"+getValorCondominio()+
                "\nPortaria 24 Horas:"+getPortaria24Hrs();

    }
    @Override
    public boolean validarCaracteristicas(){
        if (!super.validarCaracteristicas()) {
            return false;
        }
        if (getAndar() == null || getAndar() < 0) {
            return false;
        }
        if (getValorCondominio() == null || getValorCondominio() < 0) {
            return false;
        }
        return true;
    }
}
