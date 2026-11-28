package dao;

import java.util.ArrayList;
import java.util.List;
import model.Funcionario;

public class FuncionarioDAO {
    private final List<Funcionario> funcionarios = new ArrayList<>();

    public void salvar(Funcionario funcionario) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Funcionario> listarTodos() {
        throw new UnsupportedOperationException("A implementar");
    }

    public Funcionario buscarPorCpf(String cpf) {
        throw new UnsupportedOperationException("A implementar");
    }

    public Funcionario buscarPorLogin(String login) {
        throw new UnsupportedOperationException("A implementar");
    }
}
