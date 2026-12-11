package view;

import controller.FiadorController;
import dao.FiadorDAO;
import model.Endereco;
import model.Fiador;
import model.exception.FiadorDuplicadoException;
import model.exception.FiadorInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FiadorView {
    private final FiadorController fiadorController;
    private final FiadorDAO fiadorDAO;

    public FiadorView(FiadorController fiadorController) {
        this.fiadorController = fiadorController;
        this.fiadorDAO = null;
    }

    public void exibir() {
        JFrame janela = new JFrame("Fiadores");
        janela.setSize(400, 260);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painelFiadores = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton buttonCadastrar = new JButton("Cadastrar Fiador");
        JButton buttonBuscar = new JButton("Buscar por CPF");
        JButton buttonListar = new JButton("Listar Fiadores");
        JButton buttonVoltar = new JButton("Voltar");

        buttonCadastrar.addActionListener(e -> cadastrar());
        buttonBuscar.addActionListener(e -> buscarPorCpf());
        buttonListar.addActionListener(e -> listar());
        buttonVoltar.addActionListener(e -> janela.dispose());

        painelFiadores.add(buttonCadastrar);
        painelFiadores.add(buttonBuscar);
        painelFiadores.add(buttonListar);
        painelFiadores.add(buttonVoltar);

        janela.add(painelFiadores);
        janela.setVisible(true);
    }

    private void cadastrar() {
        JTextField campoNome = new JTextField();
        JTextField campoCpf = new JTextField();
        JTextField campoTelefone = new JTextField();

        JTextField campoLogradouro = new JTextField();
        JTextField campoNumero = new JTextField();
        JTextField campoComplemento = new JTextField();
        JTextField campoBairro = new JTextField();
        JTextField campoCidade = new JTextField();
        JTextField campoEstado = new JTextField();
        JTextField campoCep = new JTextField();

        JPanel form = new JPanel(new GridLayout(10, 2, 5, 5));
        form.add(new JLabel("Nome:"));
        form.add(campoNome);
        form.add(new JLabel("CPF:"));
        form.add(campoCpf);
        form.add(new JLabel("Telefone:"));
        form.add(campoTelefone);
        form.add(new JLabel("Logradouro:"));
        form.add(campoLogradouro);
        form.add(new JLabel("Número:"));
        form.add(campoNumero);
        form.add(new JLabel("Complemento (opcional):"));
        form.add(campoComplemento);
        form.add(new JLabel("Bairro:"));
        form.add(campoBairro);
        form.add(new JLabel("Cidade:"));
        form.add(campoCidade);
        form.add(new JLabel("Estado (UF):"));
        form.add(campoEstado);
        form.add(new JLabel("CEP:"));
        form.add(campoCep);

        int resposta = JOptionPane.showConfirmDialog(
                null,
                form,
                "Cadastrar Fiador",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (resposta == JOptionPane.OK_OPTION) {
            try {
                Endereco endereco = new Endereco(
                        campoLogradouro.getText(),
                        campoNumero.getText(),
                        campoComplemento.getText(),
                        campoBairro.getText(),
                        campoCidade.getText(),
                        campoEstado.getText(),
                        campoCep.getText()
                );

                Fiador fiador = new Fiador(
                        campoNome.getText(),
                        campoCpf.getText(),
                        campoTelefone.getText().trim(),
                        endereco
                );

                if (!fiador.validarDados()) {
                    JOptionPane.showMessageDialog(null, "Preencha nome, CPF, telefone e endereço válidos!");
                } else {
                    fiadorController.cadastrarFiador(fiador);
                    JOptionPane.showMessageDialog(null, "Fiador cadastrado com sucesso!");
                }
            } catch (FiadorInvalidoException | FiadorDuplicadoException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }

    private void buscarPorCpf() {
        String cpf = JOptionPane.showInputDialog(null, "Digite o CPF do fiador:");

        if (cpf != null) {
            String cpfLimpo = cpf.trim();
            if (cpfLimpo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "CPF inválido!");
            } else {
                Fiador encontrado = fiadorController.buscarFiadorPorCpf(cpfLimpo);
                if (encontrado == null) {
                    JOptionPane.showMessageDialog(null, "Fiador não encontrado.");
                } else {
                    String info = "Nome: " + encontrado.getNome()
                            + "\nCPF: " + encontrado.getCpf()
                            + "\nTelefone: " + encontrado.getTelefone();
                    JOptionPane.showMessageDialog(null, info);
                }
            }
        }
    }

    private void listar() {
        if (this.fiadorDAO == null) {
            JOptionPane.showMessageDialog(null, "Informe o FiadorDAO no construtor para listar todos.");
        } else {
            List<Fiador> lista = this.fiadorDAO.listarTodos();
            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nenhum fiador cadastrado.");
            } else {
                StringBuilder texto = new StringBuilder();
                for (Fiador f : lista) {
                    texto.append("- ")
                            .append(f.getNome())
                            .append(" | CPF: ").append(f.getCpf())
                            .append(" | Telefone: ").append(f.getTelefone())
                            .append("\n");
                }
                JOptionPane.showMessageDialog(null, texto.toString());
            }
        }
    }
}