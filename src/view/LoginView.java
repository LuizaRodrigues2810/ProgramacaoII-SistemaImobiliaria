package view;

import javax.swing.*;
import java.awt.GridLayout;
import model.exception.AutenticacaoException;
import controller.FuncionarioController;
import model.Funcionario;


public class LoginView {
    private final FuncionarioController funcionarioController;
    private Funcionario funcionarioLogado;

    public LoginView(FuncionarioController funcionarioController) {
        this.funcionarioController = funcionarioController;
    }

    public Funcionario exibir() {
        funcionarioLogado = null;

        JDialog janela = new JDialog((JFrame) null, "Login", true);

        janela.setSize(350,200);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JLabel labelUsuario = new JLabel("Usuário:");
        JLabel labelSenha = new JLabel("Senha:");

        JTextField campoUsuario = new JTextField();
        JPasswordField campoSenha = new JPasswordField();

        JButton buttonEntrar = new JButton("Entrar");
        JButton buttonCancelar = new JButton("Cancelar");

        buttonEntrar.addActionListener(e -> {
            String login = campoUsuario.getText();
            String senha = new String(campoSenha.getPassword());

            try{
                funcionarioLogado = funcionarioController.autenticarFuncionario(login, senha);

                janela.dispose();
            }catch (AutenticacaoException ex){
               JOptionPane.showMessageDialog(janela, ex.getMessage(), "Erro de login", JOptionPane.ERROR_MESSAGE);
               campoSenha.setText("");
            }
        });

        buttonCancelar.addActionListener(e -> janela.dispose());

        JPanel painel = new JPanel(new GridLayout(0, 2, 10, 10));

        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painel.add(labelUsuario);
        painel.add(campoUsuario);
        painel.add(labelSenha);
        painel.add(campoSenha);
        painel.add(buttonCancelar);
        painel.add(buttonEntrar);

        janela.add(painel);

        janela.setVisible(true);

        return funcionarioLogado;



    }
}
