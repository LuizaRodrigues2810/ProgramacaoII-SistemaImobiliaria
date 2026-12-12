package view;

import controller.TransacaoController;
import dao.ClienteDAO;
import dao.FiadorDAO;
import dao.FuncionarioDAO;
import dao.ImovelDAO;
import dao.TransacaoDAO;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.Cliente;
import model.ClienteUsuario;
import model.ContratoLocacao;
import model.ContratoVenda;
import model.Fiador;
import model.Funcionario;
import model.Imovel;
import model.Indicacao;
import model.Transacao;
import model.enums.FormaPagamento;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;
import model.exception.TransacaoInvalidaException;

public class TransacaoView {
    private final TransacaoController transacaoController;
    private final TransacaoDAO transacaoDAO;
    private final ImovelDAO imovelDAO;
    private final ClienteDAO clienteDAO;
    private final FuncionarioDAO funcionarioDAO;
    private final FiadorDAO fiadorDAO;
    private Funcionario funcionarioLogado;

    public TransacaoView(TransacaoController transacaoController, TransacaoDAO transacaoDAO,
                         ImovelDAO imovelDAO, ClienteDAO clienteDAO,
                         FuncionarioDAO funcionarioDAO, FiadorDAO fiadorDAO) {
        this.transacaoController = transacaoController;
        this.transacaoDAO = transacaoDAO;
        this.imovelDAO = imovelDAO;
        this.clienteDAO = clienteDAO;
        this.funcionarioDAO = funcionarioDAO;
        this.fiadorDAO = fiadorDAO;
    }

    public void exibir(Funcionario funcionarioLogado) {
        this.funcionarioLogado = funcionarioLogado;

        JFrame janela = new JFrame("Transações");
        janela.setSize(400, 260);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painelTransacao = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton buttonNovaTransacao = new JButton("Registrar Transação");
        JButton buttonListar = new JButton("Listar Transações");
        JButton buttonDetalhes = new JButton("Ver Detalhes por Nº Contrato");
        JButton buttonVoltar = new JButton("Voltar");

        buttonNovaTransacao.addActionListener(e -> registrarTransacao());
        buttonListar.addActionListener(e -> listarTransacoes());
        buttonDetalhes.addActionListener(e -> verDetalhesPorContrato());
        buttonVoltar.addActionListener(e -> janela.dispose());

        painelTransacao.add(buttonNovaTransacao);
        painelTransacao.add(buttonListar);
        painelTransacao.add(buttonDetalhes);
        painelTransacao.add(buttonVoltar);

        janela.add(painelTransacao);
        janela.setVisible(true);
    }

    private void registrarTransacao() {
        String[] tiposContrato = { "Venda", "Locação" };
        JComboBox<String> comboTipo = new JComboBox<String>(tiposContrato);
        JComboBox<FormaPagamento> comboPagamento = new JComboBox<FormaPagamento>(FormaPagamento.values());

        JTextField campoData = new JTextField(LocalDate.now().toString());
        JTextField campoValorReal = new JTextField();
        JTextField campoCodigoImovel = new JTextField();
        JTextField campoCpfCliente = new JTextField();

        String cpfFuncPadrao = "";
        if (this.funcionarioLogado != null && this.funcionarioLogado.getCpf() != null) {
            cpfFuncPadrao = this.funcionarioLogado.getCpf();
        }
        JTextField campoCpfFuncionario = new JTextField(cpfFuncPadrao);

        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        form.add(new JLabel("Tipo de Contrato:"));
        form.add(comboTipo);
        form.add(new JLabel("Data (AAAA-MM-DD):"));
        form.add(campoData);
        form.add(new JLabel("Valor Fechado (R$):"));
        form.add(campoValorReal);
        form.add(new JLabel("Forma de Pagamento:"));
        form.add(comboPagamento);
        form.add(new JLabel("Código do Imóvel:"));
        form.add(campoCodigoImovel);
        form.add(new JLabel("CPF Cliente Usuário:"));
        form.add(campoCpfCliente);
        form.add(new JLabel("CPF Funcionário:"));
        form.add(campoCpfFuncionario);

        int resposta = JOptionPane.showConfirmDialog(
                null,
                form,
                "Nova Transação",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (resposta == JOptionPane.OK_OPTION) {
            try {
                LocalDate dataTransacao = LocalDate.parse(campoData.getText().trim());
                double valorReal = Double.parseDouble(campoValorReal.getText().trim().replace(",", "."));
                FormaPagamento formaPagamento = (FormaPagamento) comboPagamento.getSelectedItem();
                int codigoImovel = Integer.parseInt(campoCodigoImovel.getText().trim());

                Imovel imovel = null;
                if (imovelDAO != null) {
                    imovel = imovelDAO.buscarPorCodigo(codigoImovel);
                }

                ClienteUsuario clienteUsuario = buscarClienteUsuario(campoCpfCliente.getText());
                Funcionario funcionario = buscarFuncionario(campoCpfFuncionario.getText());

                String tipoEscolhido = (String) comboTipo.getSelectedItem();
                Transacao transacao = null;

                if ("Venda".equals(tipoEscolhido)) {
                    transacao = new ContratoVenda(
                            dataTransacao,
                            valorReal,
                            formaPagamento,
                            imovel,
                            clienteUsuario,
                            funcionario
                    );
                } else {
                    transacao = criarContratoLocacao(
                            dataTransacao,
                            valorReal,
                            formaPagamento,
                            imovel,
                            clienteUsuario,
                            funcionario
                    );
                }

                if (transacao != null) {
                    transacaoController.registrarTransacao(transacao);
                    String resumo = "Transação registrada com sucesso!"
                            + "\nContrato nº: " + transacao.getNroContrato()
                            + "\nValor imobiliária: R$ " + transacao.getValorImobiliaria()
                            + "\nComissão funcionário: R$ " + transacao.getComissaoFuncionario();
                    JOptionPane.showMessageDialog(null, resumo);
                }
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(null, "Data inválida! Use o formato AAAA-MM-DD.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Informe números válidos para valor ou código!");
            } catch (TransacaoInvalidaException | StatusImovelInvalidoException | ImovelInvalidoException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }

    private ContratoLocacao criarContratoLocacao(LocalDate dataTransacao, double valorReal,
                                                 FormaPagamento formaPagamento, Imovel imovel,
                                                 ClienteUsuario clienteUsuario, Funcionario funcionario)
            throws TransacaoInvalidaException {
        JTextField campoCpfFiador = new JTextField();
        JTextField campoInd1Nome = new JTextField();
        JTextField campoInd1Telefone = new JTextField();
        JTextField campoInd1Obs = new JTextField();
        JTextField campoInd2Nome = new JTextField();
        JTextField campoInd2Telefone = new JTextField();
        JTextField campoInd2Obs = new JTextField();

        JPanel formLocacao = new JPanel(new GridLayout(7, 2, 5, 5));
        formLocacao.add(new JLabel("CPF do Fiador:"));
        formLocacao.add(campoCpfFiador);
        formLocacao.add(new JLabel("Indicação 1 - Nome:"));
        formLocacao.add(campoInd1Nome);
        formLocacao.add(new JLabel("Indicação 1 - Telefone:"));
        formLocacao.add(campoInd1Telefone);
        formLocacao.add(new JLabel("Indicação 1 - Observação:"));
        formLocacao.add(campoInd1Obs);
        formLocacao.add(new JLabel("Indicação 2 - Nome:"));
        formLocacao.add(campoInd2Nome);
        formLocacao.add(new JLabel("Indicação 2 - Telefone:"));
        formLocacao.add(campoInd2Telefone);
        formLocacao.add(new JLabel("Indicação 2 - Observação:"));
        formLocacao.add(campoInd2Obs);

        int res = JOptionPane.showConfirmDialog(
                null,
                formLocacao,
                "Garantias da Locação",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (res != JOptionPane.OK_OPTION) {
            return null;
        }

        List<Fiador> fiadores = new ArrayList<Fiador>();
        if (fiadorDAO != null && !campoCpfFiador.getText().trim().isEmpty()) {
            Fiador fiador = fiadorDAO.buscarPorCpf(campoCpfFiador.getText().trim());
            if (fiador != null) {
                fiadores.add(fiador);
            }
        }

        List<Indicacao> indicacoes = new ArrayList<Indicacao>();
        if (!campoInd1Nome.getText().trim().isEmpty() || !campoInd1Telefone.getText().trim().isEmpty()) {
            indicacoes.add(new Indicacao(
                    campoInd1Nome.getText().trim(),
                    campoInd1Telefone.getText().trim(),
                    campoInd1Obs.getText().trim()
            ));
        }
        if (!campoInd2Nome.getText().trim().isEmpty() || !campoInd2Telefone.getText().trim().isEmpty()) {
            indicacoes.add(new Indicacao(
                    campoInd2Nome.getText().trim(),
                    campoInd2Telefone.getText().trim(),
                    campoInd2Obs.getText().trim()
            ));
        }

        return new ContratoLocacao(
                dataTransacao,
                valorReal,
                formaPagamento,
                imovel,
                clienteUsuario,
                funcionario,
                fiadores,
                indicacoes
        );
    }

    private ClienteUsuario buscarClienteUsuario(String cpf) {
        if (clienteDAO == null || cpf == null || cpf.isBlank()) {
            return null;
        }
        Cliente cliente = clienteDAO.buscarPorCpf(cpf.trim());
        if (cliente instanceof ClienteUsuario) {
            return (ClienteUsuario) cliente;
        } else {
            return null;
        }
    }

    private Funcionario buscarFuncionario(String cpf) {
        if (funcionarioDAO == null || cpf == null || cpf.isBlank()) {
            return null;
        }
        return funcionarioDAO.buscarPorCpf(cpf.trim());
    }

    private void listarTransacoes() {
        if (transacaoDAO == null) {
            JOptionPane.showMessageDialog(null, "TransacaoDAO não informado.");
            return;
        }

        List<Transacao> lista = transacaoDAO.listarTodos();
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma transação registrada.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Transacao t : lista) {
                sb.append("Contrato #").append(t.getNroContrato())
                        .append(" | ").append(t.getClass().getSimpleName())
                        .append(" | Imóvel Cód. ").append(t.getImovel().getCodigo())
                        .append(" | R$ ").append(t.getValorReal())
                        .append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private void verDetalhesPorContrato() {
        if (transacaoDAO == null) {
            JOptionPane.showMessageDialog(null, "TransacaoDAO não informado.");
            return;
        }

        String numeroTexto = JOptionPane.showInputDialog(null, "Digite o número do contrato:");
        if (numeroTexto != null && !numeroTexto.trim().isEmpty()) {
            try {
                int numero = Integer.parseInt(numeroTexto.trim());
                Transacao encontrada = null;

                for (Transacao t : transacaoDAO.listarTodos()) {
                    if (t.getNroContrato() == numero) {
                        encontrada = t;
                        break;
                    }
                }

                if (encontrada == null) {
                    JOptionPane.showMessageDialog(null, "Contrato não encontrado.");
                } else {
                    String info = "Contrato nº: " + encontrada.getNroContrato()
                            + "\nTipo: " + encontrada.getClass().getSimpleName()
                            + "\nData: " + encontrada.getDataTransacao()
                            + "\nValor real: R$ " + encontrada.getValorReal()
                            + "\nPagamento: " + encontrada.getFormaPagamento()
                            + "\nImóvel: Cód. " + encontrada.getImovel().getCodigo()
                            + "\nCliente: " + encontrada.getClienteUsuario().getNome()
                            + "\nFuncionário: " + encontrada.getFuncionario().getNome()
                            + "\nValor imobiliária: R$ " + encontrada.getValorImobiliaria()
                            + "\nComissão funcionário: R$ " + encontrada.getComissaoFuncionario();

                    if (encontrada instanceof ContratoLocacao) {
                        ContratoLocacao loc = (ContratoLocacao) encontrada;
                        info = info + "\nFiadores: " + loc.getFiadores().size()
                                + "\nIndicações: " + loc.getIndicacoes().size();
                        for (Indicacao ind : loc.getIndicacoes()) {
                            info = info + "\n  - " + ind.getResumoIndicacao();
                        }
                    }

                    JOptionPane.showMessageDialog(null, info);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Número de contrato inválido!");
            }
        }
    }
}