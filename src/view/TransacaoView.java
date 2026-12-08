package view;

import controller.ClienteController;
import controller.FiadorController;
import controller.ImovelController;
import controller.TransacaoController;
import model.Funcionario;

public class TransacaoView {
    private final TransacaoController transacaoController;
    private final ImovelController imovelController;
    private final ClienteController clienteController;
    private final FiadorController fiadorController;

    public TransacaoView(TransacaoController transacaoController, ImovelController imovelController, ClienteController clienteController, FiadorController fiadorController) {
        this.transacaoController = transacaoController;
        this.imovelController = imovelController;
        this.clienteController = clienteController;
        this.fiadorController = fiadorController;
    }

    public void exibir(Funcionario funcionarioLogado) {
        throw new UnsupportedOperationException("A implementar");
    }

    private void registrarVenda(Funcionario funcionarioLogado) {
        throw new UnsupportedOperationException("A implementar");
    }

    private void registrarLocacao(Funcionario funcionarioLogado) {
        throw new UnsupportedOperationException("A implementar");
    }
}
