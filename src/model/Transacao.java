package model;

import java.time.LocalDate;
import model.enums.FormaPagamento;
import model.exception.TransacaoInvalidaException;

public class Transacao {
    private static int contadorContratos;
    private int nroContrato;
    private double valorImobiliaria;
    private double comissaoFuncionario;
    private LocalDate dataTransacao;
    private double valorReal;
    private FormaPagamento formaPagamento;
    private Imovel imovel;
    private ClienteUsuario clienteUsuario;
    private Funcionario funcionario;

    public Transacao(LocalDate dataTransacao, double valorReal, FormaPagamento formaPagamento, Imovel imovel, ClienteUsuario clienteUsuario, Funcionario funcionario) {
        this.dataTransacao = dataTransacao;
        this.valorReal = valorReal;
        this.formaPagamento = formaPagamento;
        this.imovel = imovel;
        this.clienteUsuario = clienteUsuario;
        this.funcionario = funcionario;
    }

    public void atribuirNumeroContrato() {
        if (nroContrato == 0) {
            nroContrato = ++contadorContratos;
        }
    }

    public void calcularRepasses(double percImobiliaria) throws TransacaoInvalidaException {
        throw new UnsupportedOperationException("A implementar");
    }

    public void validarFormaPagamento() throws TransacaoInvalidaException {
        throw new UnsupportedOperationException("A implementar");
    }

    public int getNroContrato() {
        return nroContrato;
    }

    public double getValorImobiliaria() {
        return valorImobiliaria;
    }

    public double getComissaoFuncionario() {
        return comissaoFuncionario;
    }

    public LocalDate getDataTransacao() {
        return dataTransacao;
    }

    public double getValorReal() {
        return valorReal;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public ClienteUsuario getClienteUsuario() {
        return clienteUsuario;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setDataTransacao(LocalDate dataTransacao) {
        this.dataTransacao = dataTransacao;
    }

    public void setValorReal(double valorReal) {
        this.valorReal = valorReal;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public void setImovel(Imovel imovel) {
        this.imovel = imovel;
    }

    public void setClienteUsuario(ClienteUsuario clienteUsuario) {
        this.clienteUsuario = clienteUsuario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
}
