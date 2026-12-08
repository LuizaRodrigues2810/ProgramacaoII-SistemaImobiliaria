package view;

public class MenuPrincipal {
    private final LoginView loginView;
    private final ImovelView imovelView;
    private final ClienteView clienteView;
    private final FuncionarioView funcionarioView;
    private final FiadorView fiadorView;
    private final TransacaoView transacaoView;

    public MenuPrincipal(LoginView loginView, ImovelView imovelView, ClienteView clienteView, FuncionarioView funcionarioView, FiadorView fiadorView, TransacaoView transacaoView) {
        this.loginView = loginView;
        this.imovelView = imovelView;
        this.clienteView = clienteView;
        this.funcionarioView = funcionarioView;
        this.fiadorView = fiadorView;
        this.transacaoView = transacaoView;
    }

    public void exibir() {
        throw new UnsupportedOperationException("A implementar");
    }
}
