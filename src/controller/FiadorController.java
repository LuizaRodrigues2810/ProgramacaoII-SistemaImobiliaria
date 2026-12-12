package controller;

import dao.FiadorDAO;
import model.Fiador;
import model.exception.FiadorDuplicadoException;
import model.exception.FiadorInvalidoException;

import java.util.List;

public class FiadorController {
    private final FiadorDAO fiadorDAO;

    public FiadorController(FiadorDAO fiadorDAO) {
        this.fiadorDAO = fiadorDAO;
    }

    public void cadastrarFiador(Fiador fiador) throws FiadorInvalidoException, FiadorDuplicadoException {
        if (fiador == null) {
            throw new FiadorInvalidoException("Fiador não pode ser nulo.");
        }
        if (fiador.getCpf() == null || fiador.getCpf().isBlank()) {
            throw new FiadorInvalidoException("CPF do fiador é obrigatório.");
        }

        Fiador existente = fiadorDAO.buscarPorCpf(fiador.getCpf().trim());
        if (existente != null) {
            throw new FiadorDuplicadoException("Já existe um fiador cadastrado com este CPF.");
        } else {
            fiadorDAO.salvar(fiador);
        }
    }

    public Fiador buscarFiadorPorCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            return null;
        } else {
            return fiadorDAO.buscarPorCpf(cpf.trim());
        }
    }

    public List<Fiador> listarFiadores() {
        // O controller só repassa o pedido; quem guarda a lista é o DAO
        return fiadorDAO.listarTodos();
    }
}
