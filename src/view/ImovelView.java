package view;

import controller.ClienteController;
import controller.ImovelController;

public class ImovelView {
    private final ImovelController imovelController;
    private final ClienteController clienteController;

    public ImovelView(ImovelController imovelController, ClienteController clienteController) {
        this.imovelController = imovelController;
        this.clienteController = clienteController;
    }

    public void exibir() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void cadastrar() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void filtrar() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void buscarPorProprietario() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void encerrarLocacao() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void alterarFinalidade() {
        throw new UnsupportedOperationException("A implementar");
    }
}
