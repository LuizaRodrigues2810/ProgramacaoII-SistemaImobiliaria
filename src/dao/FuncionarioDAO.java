package dao;

import java.util.ArrayList;
import java.util.List;
import model.Funcionario;

public class FuncionarioDAO {
    private final List<Funcionario> funcionarios = new ArrayList<>();

    public void salvar(Funcionario funcionario) {
        if (funcionario != null){
            this.funcionarios.add(funcionario);
        }
    }

    public List<Funcionario> listarTodos() {
        return new ArrayList<>(this.funcionarios);
    }

    public Funcionario buscarPorCpf(String cpf) {
        if (cpf != null) {
            for (Funcionario f : this.funcionarios){
                if (cpf.equals(f.getCpf())) {
                    return f;
                }
            }
        }
        return null;
    }

    public Funcionario buscarPorLogin(String login) {
        if (login != null){
            for (Funcionario f : this.funcionarios){
                if (login.equals(f.getUsuarioLogin())){
                    return f;
                }
            }
        }
        return null;
    }
}
