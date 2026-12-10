package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.enums.FormaPagamento;
import model.enums.SituacaoImovel;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;
import model.exception.TransacaoInvalidaException;

public class ContratoLocacao extends Transacao {
    private List<Fiador> fiadores;
    private List<Indicacao> indicacoes;

    public ContratoLocacao(LocalDate dataTransacao, double valorReal, FormaPagamento formaPagamento,
                           Imovel imovel, ClienteUsuario clienteUsuario, Funcionario funcionario,
                           List<Fiador> fiadores, List<Indicacao> indicacoes) throws TransacaoInvalidaException,
            ImovelInvalidoException, StatusImovelInvalidoException {
        super(dataTransacao, valorReal, formaPagamento, imovel, clienteUsuario, funcionario);
        if(fiadores != null){
            this.fiadores = new ArrayList<>(fiadores);
        }else{
            this.fiadores = new ArrayList<>();
        }
        if(indicacoes != null){
            this.indicacoes = new ArrayList<>(indicacoes);
        }else{
            this.indicacoes = new ArrayList<>();
        }
        validarFormaPagamento();
        validarGarantiasLocacao();
        calcularRepasses(Imobiliaria.TAXA_IMOBILIARIA_LOCACAO);
        efetivarLocacao();
    }
    public void validarGarantiasLocacao() throws TransacaoInvalidaException{
        boolean temFiador = fiadores != null && !fiadores.isEmpty();
        boolean temIndicacoes = indicacoes != null && indicacoes.size() >= 2;

<<<<<<< HEAD
        if(!temFiador && !temIndicacoes){
            throw new TransacaoInvalidaException("A locação exige pelo menos um fiador ou no mínimo duas indicações.");
=======
    public void validarGarantiasLocacao() throws TransacaoInvalidaException {
        if (this.fiadores == null || this.fiadores.size() < 1){
            throw new TransacaoInvalidaException("Para alugar um imóvel, informe pelo menos 1 fiador!");
        }
        for (Fiador f : this.fiadores){
            if (f == null || f.getNome() == null|| f.getNome().isBlank()|| f.getCpf() == null || f.getCpf().isBlank()){
                throw new TransacaoInvalidaException("Preencha corretamente o nome e o CPF do fiador!");
            }
        }
        if (this.indicacoes == null || this.indicacoes.size() < 2){
            throw new TransacaoInvalidaException("Para alugar um imóvel, informe pelo menos 2 indicações!");
        }
        for (Indicacao ind : this.indicacoes){
            if (ind == null || ind.getNome() == null || ind.getNome().isBlank() || ind.getTelefone() == null || ind.getTelefone().isBlank()){
                throw new TransacaoInvalidaException("Preencha corretamente o nome e o telefone de cada indicação!");
            }
>>>>>>> b05495ef0a91f74c33d8e125461b25120a9b0feb
        }
    }
    @Override
<<<<<<< HEAD
    public void validarFormaPagamento() throws TransacaoInvalidaException{
        if(getFormaPagamento() == null){
            throw new TransacaoInvalidaException("Forma de pagamento obrigatória para locação.");
        }
        switch(getFormaPagamento()){
            case FINANCIAMENTO:
                throw new TransacaoInvalidaException("A locação não aceita financiamento.");
            default:
                break;
        }
    }
    @Override
    public void calcularRepasses(double percImobiliaria){
        this.valorImobiliaria = getValorReal() * percImobiliaria;
        this.comissaoFuncionario = getValorReal() * getFuncionario().getPercentualComissao();
    }
    public void efetivarLocacao() throws ImovelInvalidoException, StatusImovelInvalidoException{
        if(!getImovel().validarCaracteristicas()){
            throw new ImovelInvalidoException("Não é possível efetivar a locação: as características do imóvel" +
                    "são inválidas");
        }
        if(getImovel().getSituacao() != SituacaoImovel.DISPONIVEL){
            throw new StatusImovelInvalidoException("Não é possível efetivar a locação: o imóvel não está disponível.");
        }
        getImovel().alterarSituacao(SituacaoImovel.LOCADO);
=======
    public void validarFormaPagamento() throws TransacaoInvalidaException {
        super.validarFormaPagamento();
        if (getFormaPagamento() == FormaPagamento.FINANCIAMENTO){
            throw new TransacaoInvalidaException("A opção de financiamento não pode ser usada para aluguel!");
        }
>>>>>>> b05495ef0a91f74c33d8e125461b25120a9b0feb
    }
    public List<Fiador> getFiadores() {
        return fiadores;
    }

    public void setFiadores(List<Fiador> fiadores) {
        this.fiadores = (fiadores != null) ? new ArrayList<>(fiadores) : new ArrayList<>();
    }

    public List<Indicacao> getIndicacoes() {
        return indicacoes;
    }

    public void setIndicacoes(List<Indicacao> indicacoes) {
        this.indicacoes = (indicacoes != null) ? new ArrayList<>(indicacoes) : new ArrayList<>();
    }
}