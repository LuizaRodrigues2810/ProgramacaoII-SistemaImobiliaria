package dao;

import java.util.ArrayList;
import java.util.List;
import model.Funcionario;
import model.Transacao;

public class TransacaoDAO {
    private final List<Transacao> transacoes = new ArrayList<>();

    public void salvar(Transacao transacao) {
        if (transacao == null){
            throw new IllegalArgumentException("Transação não pode ser nula.");
        }
        this.transacoes.add(transacao);
    }

    public List<Transacao> listarTodos() {
        return new ArrayList<>(this.transacoes);
    }

    public List<Transacao> buscarPorFuncionarioNoPeriodo(Funcionario funcionario, int mes, int ano) {
        List<Transacao> transacoesDoPeriodo = new ArrayList<>();
        if (funcionario == null || funcionario.getCpf() == null){
            return transacoesDoPeriodo;
        }
        for (Transacao t : this.transacoes) {
            if (t != null && t.getFuncionario() != null && t != null && t.getFuncionario().getCpf() != null
            && t.getDataTransacao() != null){
                if (funcionario.getCpf().equals(t.getFuncionario().getCpf())
                        && t.getDataTransacao().getMonthValue() == mes
                        && t.getDataTransacao().getYear() == ano){
                    transacoesDoPeriodo.add(t);
                }
            }
        }
        return transacoesDoPeriodo;
    }
}
