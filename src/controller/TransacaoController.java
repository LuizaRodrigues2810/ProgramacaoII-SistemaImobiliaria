package controller;

import dao.TransacaoDAO;
import model.Transacao;
import model.exception.StatusImovelInvalidoException;
import model.exception.TransacaoInvalidaException;

public class TransacaoController {
    private final TransacaoDAO transacaoDAO;

    public TransacaoController(TransacaoDAO transacaoDAO) {
        this.transacaoDAO = transacaoDAO;
    }

    public void registrarTransacao(Transacao transacao) throws StatusImovelInvalidoException, TransacaoInvalidaException {
        throw new UnsupportedOperationException("A implementar");
    }
}
