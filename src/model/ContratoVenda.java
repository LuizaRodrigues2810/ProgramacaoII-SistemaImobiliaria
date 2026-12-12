package model;

import model.enums.FormaPagamento;
import model.enums.SituacaoImovel;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;
import model.exception.TransacaoInvalidaException;
import java.time.LocalDate;

public class ContratoVenda extends Transacao {

    public ContratoVenda(LocalDate dataTransacao, double valorReal, FormaPagamento formaPagamento,
                         Imovel imovel, ClienteUsuario clienteUsuario, Funcionario funcionario)
            throws TransacaoInvalidaException, ImovelInvalidoException, StatusImovelInvalidoException {
        super(dataTransacao, valorReal, formaPagamento, imovel, clienteUsuario, funcionario);
        validarFormaPagamento();
        calcularRepasses(Imobiliaria.TAXA_IMOBILIARIA_VENDA);
        registrarEscritura();
    }

    @Override
    public void validarFormaPagamento() throws TransacaoInvalidaException {
        if (getFormaPagamento() == null) {
            throw new TransacaoInvalidaException("Forma de pagamento obrigatória para venda.");
        }
    }

    @Override
    public void calcularRepasses(double percImobiliaria) {
        if (getFuncionario() == null) {
            throw new IllegalStateException("Funcionário responsável é obrigatório para calcular comissão.");
        }
        this.valorImobiliaria = getValorReal() * percImobiliaria;
        this.comissaoFuncionario = getValorReal() * getFuncionario().getPercentualComissao();
    }

    public void registrarEscritura() throws ImovelInvalidoException, StatusImovelInvalidoException {
        if (!getImovel().validarCaracteristicas()) {
            throw new ImovelInvalidoException(
                    "Não é possível registrar escritura: as características do imóvel são inválidas."
            );
        }

        if (getImovel().getSituacao() != SituacaoImovel.DISPONIVEL) {
            throw new StatusImovelInvalidoException(
                    "Não é possível registrar escritura: o imóvel não está disponível."
            );
        }

        getImovel().alterarSituacao(SituacaoImovel.VENDIDO);
    }
}

