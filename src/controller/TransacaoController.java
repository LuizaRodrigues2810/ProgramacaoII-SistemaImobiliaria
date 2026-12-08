package controller;

import dao.TransacaoDAO;
import model.Transacao;
import exception.StatusImovelInvalidoException;
import exception.TransacaoInvalidaException;

public class TransacaoController {
    private final TransacaoDAO transacaoDAO;

    public TransacaoController(TransacaoDAO transacaoDAO) {
        this.transacaoDAO = transacaoDAO;
    }

    public void registrarTransacao(Transacao transacao) throws StatusImovelInvalidoException, TransacaoInvalidaException {
        throw new UnsupportedOperationException("A implementar");
    }
}
