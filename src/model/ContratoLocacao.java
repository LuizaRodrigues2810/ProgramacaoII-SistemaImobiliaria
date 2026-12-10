package model;

import model.enums.FormaPagamento;
import model.enums.SituacaoImovel;
import model.exception.StatusImovelInvalidoException;
import model.exception.TransacaoInvalidaException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContratoLocacao extends Transacao {

    private List<Fiador> fiadores;
    private List<Indicacao> indicacoes;

    public ContratoLocacao(LocalDate dataTransacao, double valorReal, FormaPagamento formaPagamento,
                           Imovel imovel, ClienteUsuario clienteUsuario, Funcionario funcionario,
                           List<Fiador> fiadores, List<Indicacao> indicacoes) throws StatusImovelInvalidoException,
            TransacaoInvalidaException {
        super(dataTransacao, valorReal, formaPagamento, imovel, clienteUsuario, funcionario);
        if (fiadores != null) {
            this.fiadores = new ArrayList<>(fiadores);
        } else {
            this.fiadores = new ArrayList<>();
        }

        if (indicacoes != null) {
            this.indicacoes = new ArrayList<>(indicacoes);
        } else {
            this.indicacoes = new ArrayList<>();
        }

        validarFormaPagamento();
        validarGarantiasLocacao();
        calcularRepasses(Imobiliaria.TAXA_IMOBILIARIA_LOCACAO);

        getImovel().alterarSituacao(SituacaoImovel.LOCADO);

        contadorContratos++;
        setNroContrato(contadorContratos);
    }

    public void validarGarantiasLocacao() {
        boolean temFiador = (fiadores != null && !fiadores.isEmpty());
        boolean temDuasIndicacoes = (indicacoes != null && indicacoes.size() >= 2);
        if (!temFiador || !temDuasIndicacoes) {
            throw new IllegalArgumentException("É necessário ter ao menos 1 fiador e 2 indicações.");
        }
    }

    @Override
    public void validarFormaPagamento() throws TransacaoInvalidaException {
        if (getFormaPagamento() == null) {
            throw new TransacaoInvalidaException("Forma de pagamento obrigatória para locação.");
        }

        switch (getFormaPagamento()) {
            case FINANCIAMENTO:
                throw new TransacaoInvalidaException("A locação não aceita financiamento.");
            default:
                break;
        }
    }

    @Override
    public void calcularRepasses(double percImobiliaria) {
        this.valorImobiliaria = getValorReal() * percImobiliaria;
        this.comissaoFuncionario = getValorReal() * getFuncionario().getPercentualComissao();
    }

    public List<Fiador> getFiadores() {
        return fiadores;
    }

    public void setFiadores(List<Fiador> fiadores) {
        this.fiadores = fiadores;
    }

    public List<Indicacao> getIndicacoes() {
        return indicacoes;
    }

    public void setIndicacoes(List<Indicacao> indicacoes) {
        this.indicacoes = indicacoes;
    }
}
