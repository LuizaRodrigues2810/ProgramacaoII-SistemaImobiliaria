package controller;

import dao.FiadorDAO;
import model.Fiador;

public class FiadorController {
    private final FiadorDAO fiadorDAO;

    public FiadorController(FiadorDAO fiadorDAO) {
        this.fiadorDAO = fiadorDAO;
    }

    public boolean cadastrarFiador(Fiador fiador) {
        throw new UnsupportedOperationException("A implementar");
    }

    public Fiador buscarFiadorPorCpf(String cpf) {
        throw new UnsupportedOperationException("A implementar");
    }
}
