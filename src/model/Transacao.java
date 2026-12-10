package model;
import model.enums.FormaPagamento;
import model.exception.TransacaoInvalidaException;

import java.time.LocalDate;

public abstract class Transacao {

    protected static int contadorContratos = 0;
    private int nroContrato = 0;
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
            TransacaoInvalidaException{
        if (dataTransacao == null) {
            throw new TransacaoInvalidaException("A data da transação não pode ser nula.");
        }
        if (valorReal <= 0) {
            throw new TransacaoInvalidaException("O valor real da transação deve ser maior que zero.");
        }
        if (formaPagamento == null) {
            throw new TransacaoInvalidaException("A forma de pagamento não pode ser nula.");
        }
        if (imovel == null) {
            throw new TransacaoInvalidaException("O imóvel não pode ser nulo.");
        }
        if (clienteUsuario == null) {
            throw new TransacaoInvalidaException("O cliente usuário não pode ser nulo.");
        }
        if (funcionario == null) {
            throw new TransacaoInvalidaException("O funcionário não pode ser nulo.");
        }

        if (imovel.getProprietarios() != null) {
            for (ClienteProprietario prop : imovel.getProprietarios()) {
                if (prop.getCpf() != null && prop.getCpf().equals(clienteUsuario.getCpf())) {
                    throw new TransacaoInvalidaException(
                            "O proprietário do imóvel não pode atuar como cliente usuário na mesma transação."
                    );
                }
            }
        }

        this.dataTransacao = dataTransacao;
        this.valorReal = valorReal;
        this.formaPagamento = formaPagamento;
        this.imovel = imovel;
        this.clienteUsuario = clienteUsuario;
        this.funcionario = funcionario;

        atribuirNumeroContrato();
    }

    public final void atribuirNumeroContrato() {
        if (this.nroContrato == 0) {
            contadorContratos++;
            this.nroContrato = contadorContratos;
        }
    }

    public abstract void calcularRepasses(double percImobiliaria);

    public abstract void validarFormaPagamento() throws TransacaoInvalidaException;

    public int getNroContrato() {
        return nroContrato;
    }

    protected void setNroContrato(int nroContrato) {
        this.nroContrato = nroContrato;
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