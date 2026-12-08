package controller;

import dao.FuncionarioDAO;
import dao.TransacaoDAO;
import model.Funcionario;
import model.exception.AutenticacaoException;
import model.exception.FuncionarioDuplicadoException;
import model.exception.FuncionarioInvalidoException;

public class FuncionarioController {
    private final FuncionarioDAO funcionarioDAO;
    private final TransacaoDAO transacaoDAO;

    public FuncionarioController(FuncionarioDAO funcionarioDAO, TransacaoDAO transacaoDAO) {
        this.funcionarioDAO = funcionarioDAO;
        this.transacaoDAO = transacaoDAO;
    }

    public void cadastrarFuncionario(Funcionario funcionario) throws FuncionarioDuplicadoException, FuncionarioInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public Funcionario autenticarFuncionario(String login, String senhaPlana) throws AutenticacaoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public double calcularSalarioFuncionario(Funcionario funcionario, int mes, int ano) {
        throw new UnsupportedOperationException("A implementar");
    }

    public Funcionario buscarFuncionarioPorCpf(String cpf) {
        throw new UnsupportedOperationException("A implementar");
    }
}
