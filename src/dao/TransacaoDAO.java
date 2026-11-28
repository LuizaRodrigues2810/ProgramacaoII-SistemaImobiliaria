package dao;

import java.util.ArrayList;
import java.util.List;
import model.Funcionario;
import model.Transacao;

public class TransacaoDAO {
    private final List<Transacao> transacoes = new ArrayList<>();

    public void salvar(Transacao transacao) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Transacao> listarTodos() {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Transacao> buscarPorFuncionarioNoPeriodo(Funcionario funcionario, int mes, int ano) {
        throw new UnsupportedOperationException("A implementar");
    }
}
