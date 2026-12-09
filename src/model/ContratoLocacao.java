package model;

import java.time.LocalDate;
import java.util.List;
import model.enums.FormaPagamento;
import model.exception.TransacaoInvalidaException;

public class ContratoLocacao extends Transacao {
    private List<Fiador> fiadores;
    private List<Indicacao> indicacoes;

    public ContratoLocacao(LocalDate dataTransacao, double valorReal, FormaPagamento formaPagamento, Imovel imovel, ClienteUsuario clienteUsuario, Funcionario funcionario, List<Fiador> fiadores, List<Indicacao> indicacoes) {
        super(dataTransacao, valorReal, formaPagamento, imovel, clienteUsuario, funcionario);
        this.fiadores = fiadores;
        this.indicacoes = indicacoes;
    }

    public void validarGarantiasLocacao() throws TransacaoInvalidaException {
        if (this.fiadores == null || this.fiadores.size() < 1){
            throw new TransacaoInvalidaException("Contrato de locação exige pelo menos 1 fiador!");
        }
        for (Fiador f : this.fiadores){
            if (f == null || f.getNome() == null || f.getNome().isBlank() || f.getCpf() == null || f.getCpf().isBlank()){
                throw new TransacaoInvalidaException("Dados do fiador são inválidos!");
            }
        }
        if (this.indicacoes == null || this.indicacoes.size() < 2){
            throw new TransacaoInvalidaException("Contrato de locação exige pelo menos 2 indicações!");
        }
        for (Indicacao ind : this.indicacoes){
            if (ind == null || ind.getNome() == null || ind.getNome().isBlank() || ind.getTelefone() == null || ind.getTelefone().isBlank()){
                throw new TransacaoInvalidaException("Dados da indicação são inválidos!");
            }
        }
    }

    @Override
    public void validarFormaPagamento() throws TransacaoInvalidaException {
        super.validarFormaPagamento();
        if (getFormaPagamento() == FormaPagamento.FINANCIAMENTO){
            throw new TransacaoInvalidaException("Financiamento não é permitido para contratos de locação!");
        }
    }

    public List<Fiador> getFiadores() {
        return fiadores;
    }

    public List<Indicacao> getIndicacoes() {
        return indicacoes;
    }

    public void setFiadores(List<Fiador> fiadores) {
        this.fiadores = fiadores;
    }

    public void setIndicacoes(List<Indicacao> indicacoes) {
        this.indicacoes = indicacoes;
    }
}
