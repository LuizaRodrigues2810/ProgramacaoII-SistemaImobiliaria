package view;

import controller.ClienteController;

public class ClienteView {
    private final ClienteController clienteController;

    public ClienteView(ClienteController clienteController) {
        this.clienteController = clienteController;
    }

    public void exibir() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void cadastrar() {
        throw new UnsupportedOperationException("A implementar");
    }

    private void atualizar() {
        throw new UnsupportedOperationException("A implementar");
    }
}
