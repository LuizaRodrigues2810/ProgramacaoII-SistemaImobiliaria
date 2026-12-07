package view;

import javax.swing.*;
import java.awt.GridLayout;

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

    public void exibir(){
        JFrame janela = new JFrame("Sistema Imobiliária");
        janela.setSize(400,400);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Sistema Imobiliaria", SwingConstants.CENTER);

        JButton buttonImoveis = new JButton("Imóveis");
        JButton buttonClientes = new JButton("Clientes");
        JButton buttonFuncionarios = new JButton("Funcionários");
        JButton buttonFiadores = new JButton("Fiadores");
        JButton buttonTransacoes = new JButton("Transações");
        JButton buttonSair = new JButton("Sair");

        buttonImoveis.addActionListener(e -> imovelView.exibir());
        buttonClientes.addActionListener(e -> clienteView.exibir());
        buttonFuncionarios.addActionListener(e -> funcionarioView.exibir());
        buttonFiadores.addActionListener(e -> fiadorView.exibir());
        buttonTransacoes.addActionListener(e -> transacaoView.exibir(null));
        buttonSair.addActionListener(e -> System.exit(0));

        JPanel painel = new JPanel(new GridLayout(0, 1, 10, 10));

        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painel.add(titulo);
        painel.add(buttonImoveis);
        painel.add(buttonClientes);
        painel.add(buttonFuncionarios);
        painel.add(buttonFiadores);
        painel.add(buttonTransacoes);
        painel.add(buttonSair);

        janela.add(painel);

        janela.setVisible(true);
    }
}
