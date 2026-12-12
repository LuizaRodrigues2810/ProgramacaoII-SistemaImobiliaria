package main;

import controller.ClienteController;
import controller.FiadorController;
import controller.FuncionarioController;
import controller.ImovelController;
import controller.TransacaoController;
import dao.ClienteDAO;
import dao.FiadorDAO;
import dao.FuncionarioDAO;
import dao.ImovelDAO;
import dao.TransacaoDAO;
import java.time.LocalDate;
import model.Endereco;
import model.Funcionario;
import model.Imobiliaria;
import view.ClienteView;
import view.FiadorView;
import view.FuncionarioView;
import view.ImovelView;
import view.LoginView;
import view.MenuPrincipalView;
import view.TransacaoView;

public class PrincipalComLogin {
    public static void main(String[] args) {
        Imobiliaria imobiliaria = new Imobiliaria("Imobiliária FACSI");

        ClienteDAO clienteDAO = new ClienteDAO();
        FiadorDAO fiadorDAO = new FiadorDAO();
        FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
        ImovelDAO imovelDAO = new ImovelDAO();
        TransacaoDAO transacaoDAO = new TransacaoDAO();

        ClienteController clienteController = new ClienteController(clienteDAO);
        FiadorController fiadorController = new FiadorController(fiadorDAO);
        FuncionarioController funcionarioController = new FuncionarioController(funcionarioDAO, transacaoDAO, imobiliaria);
        ImovelController imovelController = new ImovelController(imovelDAO, imobiliaria);
        TransacaoController transacaoController = new TransacaoController(transacaoDAO);

        ClienteView clienteView = new ClienteView(clienteController);
        FiadorView fiadorView = new FiadorView(fiadorController);
        FuncionarioView funcionarioView = new FuncionarioView(funcionarioController, funcionarioDAO);
        ImovelView imovelView = new ImovelView(imovelController, imovelDAO, clienteDAO);
        TransacaoView transacaoView = new TransacaoView(
                transacaoController,
                transacaoDAO,
                imovelDAO,
                clienteDAO,
                funcionarioDAO,
                fiadorDAO
        );

        MenuPrincipalView menuPrincipalView = new MenuPrincipalView(
                null,
                imovelView,
                clienteView,
                funcionarioView,
                fiadorView,
                transacaoView
        );

        LoginView loginView = new LoginView(funcionarioController, menuPrincipalView);

        try {
            Endereco endAdmin = new Endereco("Rua Principal", "100", "", "Centro", "Marabá", "PA", "68500-000");
            Funcionario admin = new Funcionario(
                    "Administrador",
                    "11111111111",
                    endAdmin,
                    "94999999999",
                    "94999999999",
                    "94999999999",
                    LocalDate.now(),
                    "Gerente",
                    3500.0,
                    0.05,
                    "admin",
                    "1234"
            );
            funcionarioController.cadastrarFuncionario(admin);
        } catch (Exception e) {
            System.out.println("Erro ao preparar usuário de login: " + e.getMessage());
        }

        loginView.exibir();
    }
}