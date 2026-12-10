package model;

import java.time.LocalDate;
import model.enums.FormaPagamento;
import model.exception.TransacaoInvalidaException;

public abstract class Transacao {
    private static int contadorContratos;
    private int nroContrato;
    protected double valorImobiliaria;
    protected double comissaoFuncionario;
    private LocalDate dataTransacao;
    private double valorReal;
    private FormaPagamento formaPagamento;
    private Imovel imovel;
    private ClienteUsuario clienteUsuario;
    private Funcionario funcionario;

    protected Transacao(LocalDate dataTransacao, double valorReal, FormaPagamento formaPagamento,
                        Imovel imovel, ClienteUsuario clienteUsuario, Funcionario funcionario) throws
            TransacaoInvalidaException {
        if(dataTransacao == null){
            throw new TransacaoInvalidaException("A data da transação não pode ser nula.");
        }
        if(valorReal <= 0){
            throw new TransacaoInvalidaException("O valor real da transação não pode ser menor ou igual a zero");
        }
        if(formaPagamento == null){
            throw new TransacaoInvalidaException("A forma de pagamento não pode ser nula.");
        }
        if(imovel == null){
            throw new TransacaoInvalidaException("O imóvel não pode ser nulo.");
        }
        if(clienteUsuario == null){
            throw new TransacaoInvalidaException("O cliente usuário não pode ser nulo.");
        }
        if(funcionario == null){
            throw new TransacaoInvalidaException("O funcionário não pode ser nulo.");
        }
        this.dataTransacao = dataTransacao;
        this.valorReal = valorReal;
        this.formaPagamento = formaPagamento;
        this.imovel = imovel;
        this.clienteUsuario = clienteUsuario;
        this.funcionario = funcionario;

        atribuirNumeroContrato();
    }

    public void atribuirNumeroContrato() {
        if (this.nroContrato == 0) {
            nroContrato = ++contadorContratos;
        }
    }

<<<<<<< HEAD
    public abstract void calcularRepasses(double percImobiliaria);

    public abstract void validarFormaPagamento() throws TransacaoInvalidaException;
=======
    public void calcularRepasses(double percImobiliaria) throws TransacaoInvalidaException {
        if (valorReal <= 0){
            throw new TransacaoInvalidaException("O valor fechado da negociação deve ser maior que zero!");
        }
        if (funcionario == null){
            throw new TransacaoInvalidaException("Informe o funcionário responsável pela negociação!");
        }
        if (percImobiliaria <= 0 || percImobiliaria > 1){
            throw new TransacaoInvalidaException("O percentual da imobiliária informado é inválido!");
        }
        if (funcionario.getPercentualComissao()< 0 || funcionario.getPercentualComissao()> percImobiliaria){
            throw new TransacaoInvalidaException("A comissão do funcionário não pode ser maior que a taxa da imobiliária!");
        }
        this.comissaoFuncionario = valorReal * funcionario.getPercentualComissao();
        this.valorImobiliaria = (valorReal * percImobiliaria) - this.comissaoFuncionario;
    }

    public void validarFormaPagamento() throws TransacaoInvalidaException {
        if (this.formaPagamento == null){
            throw new TransacaoInvalidaException("Selecione uma forma de pagamento!");
        }
    }
>>>>>>> b05495ef0a91f74c33d8e125461b25120a9b0feb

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
