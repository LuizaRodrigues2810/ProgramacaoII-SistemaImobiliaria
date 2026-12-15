package view;

import controller.ClienteController;
import model.Cliente;
import model.ClienteProprietario;
import model.ClienteUsuario;
import model.Endereco;
import model.enums.EstadoCivil;
import model.enums.Sexo;
import model.exception.ClienteDuplicadoException;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class ClienteView {
    private static final String TIPO_USUARIO = "Usuário";
    private static final String TIPO_PROPRIETARIO = "Proprietário";

    private final ClienteController clienteController;

    public ClienteView(ClienteController clienteController) {
        this.clienteController = clienteController;
    }

    public void exibir() {
        JFrame janela = new JFrame("Clientes");
        janela.setSize(400, 260);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painelClientes = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton buttonCadastrar = new JButton("Cadastrar Cliente");
        JButton buttonAtualizar = new JButton("Atualizar Cliente");
        JButton buttonListar = new JButton("Listar Clientes");
        JButton buttonVoltar = new JButton("Voltar");

        buttonCadastrar.addActionListener(e -> cadastrar());
        buttonAtualizar.addActionListener(e -> atualizar());
        buttonListar.addActionListener(e -> listar());
        buttonVoltar.addActionListener(e -> janela.dispose());

        painelClientes.add(buttonCadastrar);
        painelClientes.add(buttonAtualizar);
        painelClientes.add(buttonListar);
        painelClientes.add(buttonVoltar);

        janela.add(painelClientes);
        janela.setVisible(true);
    }

    private void cadastrar() {
        String[] tiposCliente = { TIPO_USUARIO, TIPO_PROPRIETARIO };
        JComboBox<String> comboTipo = new JComboBox<String>(tiposCliente);
        JComboBox<Sexo> comboSexo = new JComboBox<Sexo>(Sexo.values());
        JComboBox<EstadoCivil> comboEstadoCivil = new JComboBox<EstadoCivil>(EstadoCivil.values());

        JTextField campoNome = new JTextField();
        JTextField campoCpf = new JTextField();
        JTextField campoTelefone = new JTextField();
        JTextField campoEmail = new JTextField();
        JTextField campoProfissao = new JTextField();

        JTextField campoLogradouro = new JTextField();
        JTextField campoNumero = new JTextField();
        JTextField campoComplemento = new JTextField();
        JTextField campoBairro = new JTextField();
        JTextField campoCidade = new JTextField();
        JTextField campoEstado = new JTextField();
        JTextField campoCep = new JTextField();

        JPanel form = new JPanel(new GridLayout(15, 2, 5, 5));
        form.add(new JLabel("Tipo de Cliente:"));
        form.add(comboTipo);
        form.add(new JLabel("Nome:"));
        form.add(campoNome);
        form.add(new JLabel("CPF:"));
        form.add(campoCpf);
        form.add(new JLabel("Telefone:"));
        form.add(campoTelefone);
        form.add(new JLabel("E-mail:"));
        form.add(campoEmail);
        form.add(new JLabel("Sexo:"));
        form.add(comboSexo);
        form.add(new JLabel("Estado Civil:"));
        form.add(comboEstadoCivil);
        form.add(new JLabel("Profissão:"));
        form.add(campoProfissao);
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
                "Cadastrar Cliente",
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

                List<String> telefones = new ArrayList<String>();
                telefones.add(campoTelefone.getText());

                Sexo sexo = (Sexo) comboSexo.getSelectedItem();
                EstadoCivil estadoCivil = (EstadoCivil) comboEstadoCivil.getSelectedItem();
                String tipoEscolhido = (String) comboTipo.getSelectedItem();

                if (TIPO_USUARIO.equals(tipoEscolhido)) {
                    ClienteUsuario usuario = new ClienteUsuario(
                            campoNome.getText(),
                            campoCpf.getText(),
                            endereco,
                            telefones,
                            campoEmail.getText(),
                            sexo,
                            estadoCivil,
                            campoProfissao.getText()
                    );
                    clienteController.cadastrarCliente(usuario);
                    JOptionPane.showMessageDialog(null, "Cadastrado: " + usuario.getResumoUsuario());
                } else {
                    ClienteProprietario proprietario = new ClienteProprietario(
                            campoNome.getText(),
                            campoCpf.getText(),
                            endereco,
                            telefones,
                            campoEmail.getText(),
                            sexo,
                            estadoCivil,
                            campoProfissao.getText()
                    );
                    clienteController.cadastrarCliente(proprietario);
                    JOptionPane.showMessageDialog(null, "Cadastrado: " + proprietario.getResumoProprietario());
                }
            } catch (ClienteDuplicadoException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }

    private void atualizar() {
        String cpf = JOptionPane.showInputDialog(null, "Digite o CPF do cliente:");

        if (cpf != null) {
            String cpfLimpo = cpf.trim();
            if (cpfLimpo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "CPF inválido!");
            } else {
                Cliente encontrado = clienteController.buscarClientesPorCpf(cpfLimpo);
                if (encontrado == null) {
                    JOptionPane.showMessageDialog(null, "Cliente não encontrado.");
                } else {
                    JTextField campoTelefone = new JTextField();
                    JTextField campoLogradouro = new JTextField();
                    JTextField campoNumero = new JTextField();
                    JTextField campoComplemento = new JTextField();
                    JTextField campoBairro = new JTextField();
                    JTextField campoCidade = new JTextField();
                    JTextField campoEstado = new JTextField();
                    JTextField campoCep = new JTextField();

                    JPanel form = new JPanel(new GridLayout(8, 2, 5, 5));
                    form.add(new JLabel("Novo Telefone:"));
                    form.add(campoTelefone);
                    form.add(new JLabel("Novo Logradouro:"));
                    form.add(campoLogradouro);
                    form.add(new JLabel("Novo Número:"));
                    form.add(campoNumero);
                    form.add(new JLabel("Novo Complemento:"));
                    form.add(campoComplemento);
                    form.add(new JLabel("Novo Bairro:"));
                    form.add(campoBairro);
                    form.add(new JLabel("Nova Cidade:"));
                    form.add(campoCidade);
                    form.add(new JLabel("Novo Estado (UF):"));
                    form.add(campoEstado);
                    form.add(new JLabel("Novo CEP:"));
                    form.add(campoCep);

                    int resposta = JOptionPane.showConfirmDialog(
                            null,
                            form,
                            "Atualizar Dados do Cliente",
                            JOptionPane.OK_CANCEL_OPTION
                    );

                    if (resposta == JOptionPane.OK_OPTION) {
                        try {
                            Endereco novoEndereco = new Endereco(
                                    campoLogradouro.getText(),
                                    campoNumero.getText(),
                                    campoComplemento.getText(),
                                    campoBairro.getText(),
                                    campoCidade.getText(),
                                    campoEstado.getText(),
                                    campoCep.getText()
                            );
                            List<String> novosTelefones = new ArrayList<String>();
                            novosTelefones.add(campoTelefone.getText());

                            boolean atualizou = clienteController.atualizarDadosCliente(
                                    cpfLimpo,
                                    novoEndereco,
                                    novosTelefones
                            );

                            if (atualizou) {
                                JOptionPane.showMessageDialog(null, "Dados atualizados com sucesso!");
                            } else {
                                JOptionPane.showMessageDialog(null, "Não foi possível atualizar os dados.");
                            }
                        } catch (IllegalArgumentException ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                    }
                }
            }
        }
    }

    private void listar() {
        List<Cliente> clientes = clienteController.listarClientes();
        if (clientes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum cliente cadastrado.");
        } else {
            StringBuilder texto = new StringBuilder();
            for (Cliente c : clientes) {
                texto.append("- ")
                        .append(c.getNome())
                        .append(" | CPF: ").append(c.getCpf())
                        .append(" | Tipo: ").append(c.getClass().getSimpleName())
                        .append("\n");
            }
            JOptionPane.showMessageDialog(null, texto.toString());
        }
    }
}