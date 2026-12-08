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
        throw new UnsupportedOperationException("A implementar");
    }

    @Override
    public void validarFormaPagamento() throws TransacaoInvalidaException {
        throw new UnsupportedOperationException("A implementar");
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
