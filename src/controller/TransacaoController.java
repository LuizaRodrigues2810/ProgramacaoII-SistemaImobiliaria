package controller;

import dao.TransacaoDAO;
import model.ContratoLocacao;
import model.Imobiliaria;
import model.Imovel;
import model.Transacao;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.StatusImovelInvalidoException;
import model.exception.TransacaoInvalidaException;

public class TransacaoController {
    private final TransacaoDAO transacaoDAO;

    public TransacaoController(TransacaoDAO transacaoDAO) {
        this.transacaoDAO = transacaoDAO;
    }

    public void registrarTransacao(Transacao transacao) throws StatusImovelInvalidoException, TransacaoInvalidaException {
        if (transacao == null){
            throw new TransacaoInvalidaException("Dados da negociação não foram informados!");
        }
        if (transacao.getDataTransacao() == null){
            throw new TransacaoInvalidaException("Informe a data da negociação!");
        }
        if (transacao.getImovel() == null){
            throw new TransacaoInvalidaException("Selecione o imóvel da negociação!");
        }
        if (transacao.getClienteUsuario() == null){
            throw new TransacaoInvalidaException("Selecione o cliente (comprador ou inquilino)!");
        }
        if (transacao.getFuncionario() == null){
            throw new TransacaoInvalidaException("Informe o funcionário responsável!");
        }
        if (transacao.getValorReal() <= 0){
            throw new TransacaoInvalidaException("O valor fechado deve ser maior que zero!");
        }

        Imovel imovel = transacao.getImovel();
        if (imovel.getSituacao() != SituacaoImovel.DISPONIVEL) {
            throw new StatusImovelInvalidoException("Este imóvel já foi vendido ou alugado!");
        }

        if (transacao instanceof ContratoLocacao) {
            if (imovel.getFinalidade() != FinalidadeImovel.LOCACAO) {
                throw new TransacaoInvalidaException("Este imóvel está anunciado apenas para venda, não pode ser alugado!");
            }
            ContratoLocacao locacao = (ContratoLocacao) transacao;
            locacao.validarFormaPagamento();
            locacao.validarGarantiasLocacao();
            locacao.calcularRepasses(Imobiliaria.TAXA_IMOBILIARIA_LOCACAO);
            imovel.alterarSituacao(SituacaoImovel.LOCADO);
        } else {
            if (imovel.getFinalidade() != FinalidadeImovel.VENDA) {
                throw new TransacaoInvalidaException("Este imóvel está anunciado apenas para aluguel, não pode ser vendido!");
            }
            transacao.validarFormaPagamento();
            transacao.calcularRepasses(Imobiliaria.TAXA_IMOBILIARIA_VENDA);
            imovel.alterarSituacao(SituacaoImovel.VENDIDO);
        }

        transacao.atribuirNumeroContrato();
        this.transacaoDAO.salvar(transacao);
    }
}
