package view;

import controller.FuncionarioController;
import model.Funcionario;
import model.exception.AutenticacaoException;

import javax.swing.*;
import java.awt.*;

public class LoginView {
    private final FuncionarioController funcionarioController;
    private final MenuPrincipalView menuPrincipalView;

    public LoginView(FuncionarioController funcionarioController, MenuPrincipalView menuPrincipalView) {
        this.funcionarioController = funcionarioController;
        this.menuPrincipalView = menuPrincipalView;
    }

    public void exibir() {
        JFrame janela = new JFrame("Login - Imobiliária");
        janela.setSize(380, 200);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painelLogin = new JPanel(new GridLayout(3, 2, 8, 8));

        JTextField campoLogin = new JTextField();
        JPasswordField campoSenha = new JPasswordField();
        JButton btnEntrar = new JButton("Entrar");
        JButton btnSair = new JButton("Sair");

        painelLogin.add(new JLabel("Usuário:"));
        painelLogin.add(campoLogin);
        painelLogin.add(new JLabel("Senha:"));
        painelLogin.add(campoSenha);
        painelLogin.add(btnEntrar);
        painelLogin.add(btnSair);

        btnEntrar.addActionListener(e -> {
            String login = campoLogin.getText().trim();
            String senha = new String(campoSenha.getPassword());

            try {
                Funcionario funcionarioLogado = funcionarioController.autenticarFuncionario(login, senha);
                JOptionPane.showMessageDialog(null, "Bem-vindo(a), " + funcionarioLogado.getNome() + "!");
                janela.dispose();

                if (this.menuPrincipalView != null) {
                    this.menuPrincipalView.exibir(funcionarioLogado);
                }
            } catch (AutenticacaoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        btnSair.addActionListener(e -> System.exit(0));

        janela.add(painelLogin);
        janela.setVisible(true);
    }
}