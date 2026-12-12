package view;

import controller.ImovelController;
import dao.ClienteDAO;
import dao.ImovelDAO;
import model.*;
import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ImovelView {
    private final ImovelController imovelController;
    private final ImovelDAO imovelDAO;
    private final ClienteDAO clienteDAO;

    public ImovelView(ImovelController imovelController, ImovelDAO imovelDAO, ClienteDAO clienteDAO) {
        this.imovelController = imovelController;
        this.imovelDAO = imovelDAO;
        this.clienteDAO = clienteDAO;
    }

    public void exibir() {
        JFrame janela = new JFrame("Imóveis");
        janela.setSize(420, 320);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painelImovel = new JPanel(new GridLayout(6, 1, 8, 8));

        JButton btnCadastrar = new JButton("Cadastrar Imóvel");
        JButton btnBuscarCodigo = new JButton("Buscar por Código");
        JButton btnFiltrar = new JButton("Filtrar Imóveis");
        JButton btnAlterarFinalidade = new JButton("Alterar Finalidade");
        JButton btnListar = new JButton("Listar Imóveis");
        JButton btnVoltar = new JButton("Voltar");

        btnCadastrar.addActionListener(e -> cadastrar());
        btnBuscarCodigo.addActionListener(e -> buscarPorCodigo());
        btnFiltrar.addActionListener(e -> filtrar());
        btnAlterarFinalidade.addActionListener(e -> alterarFinalidade());
        btnListar.addActionListener(e -> listar());
        btnVoltar.addActionListener(e -> janela.dispose());

        painelImovel.add(btnCadastrar);
        painelImovel.add(btnBuscarCodigo);
        painelImovel.add(btnFiltrar);
        painelImovel.add(btnAlterarFinalidade);
        painelImovel.add(btnListar);
        painelImovel.add(btnVoltar);

        janela.add(painelImovel);
        janela.setVisible(true);
    }

    private void cadastrar() {
        String[] tipos = {"Casa", "Apartamento", "Sala Comercial", "Terreno"};
        JComboBox<String> comboTipo = new JComboBox<String>(tipos);
        JComboBox<FinalidadeImovel> comboFinalidade = new JComboBox<FinalidadeImovel>(FinalidadeImovel.values());
        JComboBox<SituacaoImovel> comboSituacao = new JComboBox<SituacaoImovel>(SituacaoImovel.values());

        JTextField campoCpfProprietario = new JTextField();
        JTextField campoArea = new JTextField();
        JTextField campoValorSugerido = new JTextField();
        JTextField campoDataConstrucao = new JTextField("2020-01-01");
        JTextField campoDataAnuncio = new JTextField(LocalDate.now().toString());

        JTextField campoLogradouro = new JTextField();
        JTextField campoNumero = new JTextField();
        JTextField campoComplemento = new JTextField();
        JTextField campoBairro = new JTextField();
        JTextField campoCidade = new JTextField();
        JTextField campoEstado = new JTextField();
        JTextField campoCep = new JTextField();

        JPanel form = new JPanel(new GridLayout(15, 2, 5, 5));
        form.add(new JLabel("Tipo de Imóvel:"));
        form.add(comboTipo);
        form.add(new JLabel("CPF do Proprietário:"));
        form.add(campoCpfProprietario);
        form.add(new JLabel("Finalidade:"));
        form.add(comboFinalidade);
        form.add(new JLabel("Situação:"));
        form.add(comboSituacao);
        form.add(new JLabel("Área (m²):"));
        form.add(campoArea);
        form.add(new JLabel("Valor Sugerido (R$):"));
        form.add(campoValorSugerido);
        form.add(new JLabel("Data Construção (AAAA-MM-DD):"));
        form.add(campoDataConstrucao);
        form.add(new JLabel("Data Anúncio (AAAA-MM-DD):"));
        form.add(campoDataAnuncio);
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
                "Cadastrar Imóvel - Dados Base",
                JOptionPane.OK_CANCEL_OPTION
        );
        if (resposta == JOptionPane.OK_OPTION) {
            try {
                List<ClienteProprietario> proprietarios = buscarProprietarios(campoCpfProprietario.getText());
                if (proprietarios.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Proprietário não encontrado ou CPF não pertence a um ClienteProprietario!");
                    return;
                }

                Endereco endereco = new Endereco(
                        campoLogradouro.getText(),
                        campoNumero.getText(),
                        campoComplemento.getText(),
                        campoBairro.getText(),
                        campoCidade.getText(),
                        campoEstado.getText(),
                        campoCep.getText()
                );

                FinalidadeImovel finalidade = (FinalidadeImovel) comboFinalidade.getSelectedItem();
                SituacaoImovel situacao = (SituacaoImovel) comboSituacao.getSelectedItem();
                Double area = Double.parseDouble(campoArea.getText().trim().replace(",", "."));
                Double valorSugerido = Double.parseDouble(campoValorSugerido.getText().trim().replace(",", "."));
                LocalDate dataConstrucao = LocalDate.parse(campoDataConstrucao.getText().trim());
                LocalDate dataAnuncio = LocalDate.parse(campoDataAnuncio.getText().trim());

                String tipo = (String) comboTipo.getSelectedItem();
                Imovel novoImovel = null;

                if ("Casa".equals(tipo)) {
                    novoImovel = criarCasa(finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
                } else if ("Apartamento".equals(tipo)) {
                    novoImovel = criarApartamento(finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
                } else if ("Sala Comercial".equals(tipo)) {
                    novoImovel = criarSalaComercial(finalidade, situacao, dataConstrucao, dataAnuncio, area, endereco, valorSugerido, proprietarios);
                } else {
                    novoImovel = criarTerreno(finalidade, area, endereco, valorSugerido, proprietarios);
                }

                if (novoImovel != null) {
                    imovelController.cadastrarImovel(novoImovel);
                    JOptionPane.showMessageDialog(null, "Imóvel cadastrado! Código: " + novoImovel.getCodigo());
                }
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(null, "Data inválida! Use o formato AAAA-MM-DD.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Informe números válidos para área, valor ou medidas!");
            } catch (ImovelInvalidoException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }

    }
    private List<ClienteProprietario> buscarProprietarios(String cpfDigitado) {
        List<ClienteProprietario> lista = new ArrayList<ClienteProprietario>();
        if (clienteDAO == null || cpfDigitado == null || cpfDigitado.isBlank()) {
            return lista;
        }
        Cliente cliente = clienteDAO.buscarPorCpf(cpfDigitado.trim());
        if (cliente instanceof ClienteProprietario) {
            lista.add((ClienteProprietario) cliente);
        }
        return lista;
    }

    private Casa criarCasa(FinalidadeImovel finalidade, SituacaoImovel situacao, LocalDate dataConstrucao,
                           LocalDate dataAnuncio, Double area, Endereco endereco, Double valorSugerido,
                           List<ClienteProprietario> proprietarios) {
        JTextField campoQuartos = new JTextField("2");
        JTextField campoSuites = new JTextField("1");
        JTextField campoSalasEstar = new JTextField("1");
        JTextField campoSalasJantar = new JTextField("1");
        JTextField campoVagas = new JTextField("1");
        JCheckBox checkArmario = new JCheckBox("Possui armário embutido");
        JTextField campoDescricao = new JTextField();

        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        form.add(new JLabel("Quartos:"));
        form.add(campoQuartos);
        form.add(new JLabel("Suítes:"));
        form.add(campoSuites);
        form.add(new JLabel("Salas de Estar:"));
        form.add(campoSalasEstar);
        form.add(new JLabel("Salas de Jantar:"));
        form.add(campoSalasJantar);
        form.add(new JLabel("Vagas de Garagem:"));
        form.add(campoVagas);
        form.add(new JLabel("Armários:"));
        form.add(checkArmario);
        form.add(new JLabel("Descrição:"));
        form.add(campoDescricao);

        int res = JOptionPane.showConfirmDialog(null, form, "Dados da Casa", JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) {
            return null;
        }

        return new Casa(
                CategoriaImovel.CASA,
                finalidade,
                situacao,
                dataConstrucao,
                dataAnuncio,
                area,
                endereco,
                valorSugerido,
                proprietarios,
                Integer.parseInt(campoQuartos.getText().trim()),
                Integer.parseInt(campoSuites.getText().trim()),
                Integer.parseInt(campoSalasEstar.getText().trim()),
                Integer.parseInt(campoSalasJantar.getText().trim()),
                Integer.parseInt(campoVagas.getText().trim()),
                checkArmario.isSelected(),
                campoDescricao.getText().trim()
        );
    }

    private Apartamento criarApartamento(FinalidadeImovel finalidade, SituacaoImovel situacao, LocalDate dataConstrucao,
                                         LocalDate dataAnuncio, Double area, Endereco endereco, Double valorSugerido,
                                         List<ClienteProprietario> proprietarios) {
        JTextField campoQuartos = new JTextField("2");
        JTextField campoSuites = new JTextField("1");
        JTextField campoSalasEstar = new JTextField("1");
        JTextField campoSalasJantar = new JTextField("1");
        JTextField campoVagas = new JTextField("1");
        JCheckBox checkArmario = new JCheckBox("Possui armário embutido");
        JTextField campoDescricao = new JTextField();
        JTextField campoAndar = new JTextField("1");
        JTextField campoCondominio = new JTextField("0.0");
        JCheckBox checkPortaria = new JCheckBox("Portaria 24 horas");

        JPanel form = new JPanel(new GridLayout(10, 2, 5, 5));
        form.add(new JLabel("Quartos:"));
        form.add(campoQuartos);
        form.add(new JLabel("Suítes:"));
        form.add(campoSuites);
        form.add(new JLabel("Salas de Estar:"));
        form.add(campoSalasEstar);
        form.add(new JLabel("Salas de Jantar:"));
        form.add(campoSalasJantar);
        form.add(new JLabel("Vagas de Garagem:"));
        form.add(campoVagas);
        form.add(new JLabel("Armários:"));
        form.add(checkArmario);
        form.add(new JLabel("Descrição:"));
        form.add(campoDescricao);
        form.add(new JLabel("Andar:"));
        form.add(campoAndar);
        form.add(new JLabel("Valor Condomínio (R$):"));
        form.add(campoCondominio);
        form.add(new JLabel("Portaria:"));
        form.add(checkPortaria);

        int res = JOptionPane.showConfirmDialog(null, form, "Dados do Apartamento", JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) {
            return null;
        }

        return new Apartamento(
                CategoriaImovel.APARTAMENTO,
                finalidade,
                situacao,
                dataConstrucao,
                dataAnuncio,
                area,
                endereco,
                valorSugerido,
                proprietarios,
                Integer.parseInt(campoQuartos.getText().trim()),
                Integer.parseInt(campoSuites.getText().trim()),
                Integer.parseInt(campoSalasEstar.getText().trim()),
                Integer.parseInt(campoSalasJantar.getText().trim()),
                Integer.parseInt(campoVagas.getText().trim()),
                checkArmario.isSelected(),
                campoDescricao.getText().trim(),
                Integer.parseInt(campoAndar.getText().trim()),
                Double.parseDouble(campoCondominio.getText().trim().replace(",", ".")),
                checkPortaria.isSelected()
        );
    }

    private SalaComercial criarSalaComercial(FinalidadeImovel finalidade, SituacaoImovel situacao, LocalDate dataConstrucao,
                                             LocalDate dataAnuncio, Double area, Endereco endereco, Double valorSugerido,
                                             List<ClienteProprietario> proprietarios) {
        JTextField campoBanheiros = new JTextField("1");
        JTextField campoComodos = new JTextField("1");

        JPanel form = new JPanel(new GridLayout(2, 2, 5, 5));
        form.add(new JLabel("Quantidade de Banheiros:"));
        form.add(campoBanheiros);
        form.add(new JLabel("Quantidade de Cômodos:"));
        form.add(campoComodos);

        int res = JOptionPane.showConfirmDialog(null, form, "Dados da Sala Comercial", JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) {
            return null;
        }

        return new SalaComercial(
                CategoriaImovel.SALA_COMERCIAL,
                finalidade,
                situacao,
                dataConstrucao,
                dataAnuncio,
                area,
                endereco,
                valorSugerido,
                proprietarios,
                Integer.parseInt(campoBanheiros.getText().trim()),
                Integer.parseInt(campoComodos.getText().trim())
        );
    }

    private Terreno criarTerreno(FinalidadeImovel finalidade, Double area, Endereco endereco,
                                 Double valorSugerido, List<ClienteProprietario> proprietarios) {
        JTextField campoLargura = new JTextField();
        JTextField campoComprimento = new JTextField();
        JCheckBox checkAcliveDeclive = new JCheckBox("Possui aclive / declive");

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.add(new JLabel("Largura (m):"));
        form.add(campoLargura);
        form.add(new JLabel("Comprimento (m):"));
        form.add(campoComprimento);
        form.add(new JLabel("Relevo:"));
        form.add(checkAcliveDeclive);

        int res = JOptionPane.showConfirmDialog(null, form, "Dados do Terreno", JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) {
            return null;
        }

        return new Terreno(
                finalidade,
                area,
                endereco,
                valorSugerido,
                proprietarios,
                Double.parseDouble(campoLargura.getText().trim().replace(",", ".")),
                Double.parseDouble(campoComprimento.getText().trim().replace(",", ".")),
                checkAcliveDeclive.isSelected()
        );
    }

    private void buscarPorCodigo() {
        String codigoTexto = JOptionPane.showInputDialog(null, "Digite o código do imóvel:");
        if (codigoTexto != null && !codigoTexto.trim().isEmpty()) {
            try {
                int codigo = Integer.parseInt(codigoTexto.trim());
                Imovel encontrado = imovelController.buscarImovelPorCodigo(codigo);
                if (encontrado == null) {
                    JOptionPane.showMessageDialog(null, "Imóvel não encontrado.");
                } else {
                    JOptionPane.showMessageDialog(null, encontrado.gerarFichaDetalhada());
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Código inválido!");
            }
        }
    }

    private void filtrar() {
        if (imovelDAO == null) {
            JOptionPane.showMessageDialog(null, "ImovelDAO não informado.");
            return;
        }

        JComboBox<FinalidadeImovel> comboFinalidade = new JComboBox<FinalidadeImovel>(FinalidadeImovel.values());
        JComboBox<SituacaoImovel> comboSituacao = new JComboBox<SituacaoImovel>(SituacaoImovel.values());
        JComboBox<CategoriaImovel> comboCategoria = new JComboBox<CategoriaImovel>(CategoriaImovel.values());
        JTextField campoBairro = new JTextField();

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Finalidade:"));
        form.add(comboFinalidade);
        form.add(new JLabel("Situação:"));
        form.add(comboSituacao);
        form.add(new JLabel("Categoria:"));
        form.add(comboCategoria);
        form.add(new JLabel("Bairro (opcional):"));
        form.add(campoBairro);

        int res = JOptionPane.showConfirmDialog(null, form, "Filtrar Imóveis", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            List<Imovel> lista = imovelDAO.filtrar(
                    (FinalidadeImovel) comboFinalidade.getSelectedItem(),
                    (SituacaoImovel) comboSituacao.getSelectedItem(),
                    (CategoriaImovel) comboCategoria.getSelectedItem(),
                    campoBairro.getText().trim()
            );

            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nenhum imóvel encontrado com esse filtro.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (Imovel im : lista) {
                    sb.append("Cód. ").append(im.getCodigo())
                            .append(" | ").append(im.getCategoria())
                            .append(" | R$ ").append(im.getValorSugerido())
                            .append(" | ").append(im.getSituacao())
                            .append("\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        }
    }

    private void alterarFinalidade() {
        String codigoTexto = JOptionPane.showInputDialog(null, "Digite o código do imóvel:");
        if (codigoTexto != null && !codigoTexto.trim().isEmpty()) {
            try {
                int codigo = Integer.parseInt(codigoTexto.trim());
                Imovel imovel = imovelController.buscarImovelPorCodigo(codigo);
                if (imovel == null) {
                    JOptionPane.showMessageDialog(null, "Imóvel não encontrado.");
                } else {
                    JComboBox<FinalidadeImovel> comboFinalidade = new JComboBox<FinalidadeImovel>(FinalidadeImovel.values());
                    int res = JOptionPane.showConfirmDialog(null, comboFinalidade, "Nova Finalidade", JOptionPane.OK_CANCEL_OPTION);
                    if (res == JOptionPane.OK_OPTION) {
                        imovelController.alterarFinalidade(imovel, (FinalidadeImovel) comboFinalidade.getSelectedItem());
                        JOptionPane.showMessageDialog(null, "Finalidade alterada com sucesso!");
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Código inválido!");
            } catch (StatusImovelInvalidoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }

    private void listar() {
        if (imovelDAO == null) {
            JOptionPane.showMessageDialog(null, "ImovelDAO não informado.");
            return;
        }
        List<Imovel> lista = imovelDAO.listarTodos();
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum imóvel cadastrado.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Imovel im : lista) {
                sb.append("Cód. ").append(im.getCodigo())
                        .append(" | ").append(im.getCategoria())
                        .append(" | ").append(im.getFinalidade())
                        .append(" | R$ ").append(im.getValorSugerido())
                        .append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }
}

