package view;

import controller.FuncionarioController;

public class FuncionarioView {
    private final FuncionarioController funcionarioController;

    public FuncionarioView(FuncionarioController funcionarioController) {
        this.funcionarioController = funcionarioController;
    }

    public void exibir() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void cadastrar() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void consultarSalario() {
        throw new UnsupportedOperationException("A implementar");
    }
}
