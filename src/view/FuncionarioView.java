package view;

import controller.FuncionarioController;
import dao.FuncionarioDAO;
import model.Endereco;
import model.Funcionario;
import model.exception.FuncionarioDuplicadoException;
import model.exception.FuncionarioInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class FuncionarioView {
    private final FuncionarioController funcionarioController;
    private final FuncionarioDAO funcionarioDAO;

    public FuncionarioView(FuncionarioController funcionarioController, FuncionarioDAO funcionarioDAO) {
        this.funcionarioController = funcionarioController;
        this.funcionarioDAO = funcionarioDAO;
    }

    public void exibir() {
        JFrame janela = new JFrame("Funcionários");
        janela.setSize(400, 280);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painelFuncionario = new JPanel(new GridLayout(5, 1, 8, 8));

        JButton buttonCadastrar = new JButton("Cadastrar Funcionário");
        JButton buttonBuscar = new JButton("Buscar por CPF");
        JButton buttonSalario = new JButton("Calcular Salário Mensal");
        JButton buttonListar = new JButton("Listar Funcionários");
        JButton buttonVoltar = new JButton("Voltar");

        buttonCadastrar.addActionListener(e -> cadastrar());
        buttonBuscar.addActionListener(e -> buscarPorCpf());
        buttonSalario.addActionListener(e -> calcularSalario());
        buttonListar.addActionListener(e -> listar());
        buttonVoltar.addActionListener(e -> janela.dispose());

        painelFuncionario.add(buttonCadastrar);
        painelFuncionario.add(buttonBuscar);
        painelFuncionario.add(buttonSalario);
        painelFuncionario.add(buttonListar);
        painelFuncionario.add(buttonVoltar);

        janela.add(painelFuncionario);
        janela.setVisible(true);
    }

    private void cadastrar() {
        JTextField campoNome = new JTextField();
        JTextField campoCpf = new JTextField();
        JTextField campoTelefone = new JTextField();
        JTextField campoTelefoneContato = new JTextField();
        JTextField campoTelefoneCelular = new JTextField();
        JTextField campoDataIngresso = new JTextField("2026-12-11");
        JTextField campoCargo = new JTextField();
        JTextField campoSalarioBase = new JTextField();
        JTextField campoPercentualComissao = new JTextField("0.0");
        JTextField campoUsuarioLogin = new JTextField();
        JPasswordField campoSenha = new JPasswordField();

        JTextField campoLogradouro = new JTextField();
        JTextField campoNumero = new JTextField();
        JTextField campoComplemento = new JTextField();
        JTextField campoBairro = new JTextField();
        JTextField campoCidade = new JTextField();
        JTextField campoEstado = new JTextField();
        JTextField campoCep = new JTextField();

        JPanel form = new JPanel(new GridLayout(18, 2, 5, 5));
        form.add(new JLabel("Nome:"));
        form.add(campoNome);
        form.add(new JLabel("CPF:"));
        form.add(campoCpf);
        form.add(new JLabel("Telefone:"));
        form.add(campoTelefone);
        form.add(new JLabel("Telefone Contato:"));
        form.add(campoTelefoneContato);
        form.add(new JLabel("Telefone Celular:"));
        form.add(campoTelefoneCelular);
        form.add(new JLabel("Data Ingresso (AAAA-MM-DD):"));
        form.add(campoDataIngresso);
        form.add(new JLabel("Cargo:"));
        form.add(campoCargo);
        form.add(new JLabel("Salário Base:"));
        form.add(campoSalarioBase);
        form.add(new JLabel("Percentual Comissão (0 a 1):"));
        form.add(campoPercentualComissao);
        form.add(new JLabel("Usuário Login:"));
        form.add(campoUsuarioLogin);
        form.add(new JLabel("Senha:"));
        form.add(campoSenha);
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
                "Cadastrar Funcionário",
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

                LocalDate dataIngresso = LocalDate.parse(campoDataIngresso.getText().trim());
                double salarioBase = Double.parseDouble(campoSalarioBase.getText().trim().replace(",", "."));
                double percentualComissao = Double.parseDouble(campoPercentualComissao.getText().trim().replace(",", "."));
                String senhaPlana = new String(campoSenha.getPassword());

                Funcionario funcionario = new Funcionario(
                        campoNome.getText(),
                        campoCpf.getText(),
                        endereco,
                        campoTelefone.getText().trim(),
                        campoTelefoneContato.getText().trim(),
                        campoTelefoneCelular.getText().trim(),
                        dataIngresso,
                        campoCargo.getText().trim(),
                        salarioBase,
                        percentualComissao,
                        campoUsuarioLogin.getText(),
                        senhaPlana
                );

                funcionarioController.cadastrarFuncionario(funcionario);
                JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(null, "Data inválida! Use AAAA-MM-DD.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Salário ou percentual inválido!");
            } catch (FuncionarioInvalidoException | FuncionarioDuplicadoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }

    private void buscarPorCpf() {
        String cpf = JOptionPane.showInputDialog(null, "Digite o CPF do funcionário:");

        if (cpf != null) {
            String cpfLimpo = cpf.trim();
            if (cpfLimpo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "CPF inválido!");
            } else {
                Funcionario encontrado = funcionarioController.buscarFuncionarioPorCpf(cpfLimpo);
                if (encontrado == null) {
                    JOptionPane.showMessageDialog(null, "Funcionário não encontrado.");
                } else {
                    String info = "Nome: " + encontrado.getNome()
                            + "\nCPF: " + encontrado.getCpf()
                            + "\nCargo: " + encontrado.getCargo()
                            + "\nLogin: " + encontrado.getUsuarioLogin()
                            + "\nSalário Base: " + encontrado.getSalarioBase();
                    JOptionPane.showMessageDialog(null, info);
                }
            }
        }
    }

    private void calcularSalario() {
        String cpf = JOptionPane.showInputDialog(null, "Digite o CPF do funcionário:");

        if (cpf != null) {
            String cpfLimpo = cpf.trim();
            if (cpfLimpo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "CPF inválido!");
            } else {
                Funcionario funcionario = funcionarioController.buscarFuncionarioPorCpf(cpfLimpo);
                if (funcionario == null) {
                    JOptionPane.showMessageDialog(null, "Funcionário não encontrado.");
                } else {
                    String mesTexto = JOptionPane.showInputDialog(null, "Digite o mês (1 a 12):");
                    String anoTexto = JOptionPane.showInputDialog(null, "Digite o ano (ex: 2026):");

                    if (mesTexto != null && anoTexto != null) {
                        try {
                            int mes = Integer.parseInt(mesTexto.trim());
                            int ano = Integer.parseInt(anoTexto.trim());
                            double total = funcionarioController.calcularSalarioFuncionario(funcionario, mes, ano);
                            JOptionPane.showMessageDialog(null, "Salário total calculado: R$ " + total);
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(null, "Mês ou ano inválido!");
                        }
                    }
                }
            }
        }
    }
    private void listar() {
        if (this.funcionarioDAO == null) {
            JOptionPane.showMessageDialog(null, "Informe o FuncionarioDAO no construtor para listar todos.");
        } else {
            List<Funcionario> lista = this.funcionarioDAO.listarTodos();
            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nenhum funcionário cadastrado.");
            } else {
                StringBuilder texto = new StringBuilder();
                for (Funcionario f : lista) {
                    texto.append("- ")
                            .append(f.getNome())
                            .append(" | CPF: ").append(f.getCpf())
                            .append(" | Cargo: ").append(f.getCargo())
                            .append("\n");
                }
                JOptionPane.showMessageDialog(null, texto.toString());
            }
        }
    }

}
