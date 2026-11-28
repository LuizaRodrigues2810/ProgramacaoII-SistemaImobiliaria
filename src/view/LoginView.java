package view;

import controller.FuncionarioController;
import model.Funcionario;

public class LoginView {
    private final FuncionarioController funcionarioController;

    public LoginView(FuncionarioController funcionarioController) {
        this.funcionarioController = funcionarioController;
    }

    public Funcionario exibir() {
        throw new UnsupportedOperationException("A implementar");
    }
}
