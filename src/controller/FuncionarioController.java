package controller;

import dao.FuncionarioDAO;
import dao.TransacaoDAO;

import java.util.List;

import model.Funcionario;
import model.Imobiliaria;
import model.Transacao;
import model.exception.AutenticacaoException;
import model.exception.FuncionarioDuplicadoException;
import model.exception.FuncionarioInvalidoException;

public class FuncionarioController {
    private final FuncionarioDAO funcionarioDAO;
    private final TransacaoDAO transacaoDAO;
    private final Imobiliaria imobiliaria;

    public FuncionarioController(FuncionarioDAO funcionarioDAO, TransacaoDAO transacaoDAO, Imobiliaria imobiliaria) {
        this.funcionarioDAO = funcionarioDAO;
        this.transacaoDAO = transacaoDAO;
        this.imobiliaria = imobiliaria;
    }

    public void cadastrarFuncionario(Funcionario funcionario) throws FuncionarioDuplicadoException, FuncionarioInvalidoException {
        if (funcionario == null){
            throw new FuncionarioInvalidoException("Informe os dados do funcionário!");
        }
        if (funcionario.getNome() == null || funcionario.getNome().isBlank()){
            throw new FuncionarioInvalidoException("Informe o nome do funcionário!");
        }
        if (funcionario.getCpf() == null || funcionario.getCpf().isBlank()){
            throw new FuncionarioInvalidoException("Informe o CPF do funcionário!");
        }
        if (funcionario.getUsuarioLogin() == null||funcionario.getUsuarioLogin().isBlank()) {
            throw new FuncionarioInvalidoException("Informe um usuário para login!");
        }
        if (funcionario.getSalarioBase() <= 0) {
            throw new FuncionarioInvalidoException("O salário base deve ser maior que zero!");
        }
        if (funcionario.getPercentualComissao()< 0.0 || funcionario.getPercentualComissao() > 1.0) {
            throw new FuncionarioInvalidoException("O percentual de comissão informado é inválido!");
        }

        if (this.funcionarioDAO.buscarPorCpf(funcionario.getCpf()) != null){
            throw new FuncionarioDuplicadoException("Já existe um funcionário cadastrado com este CPF!");
        }
        if (this.funcionarioDAO.buscarPorLogin(funcionario.getUsuarioLogin()) != null) {
            throw new FuncionarioDuplicadoException("Este usuário de login já está em uso!");
        }
        this.funcionarioDAO.salvar(funcionario);
    }

    public Funcionario autenticarFuncionario(String login, String senhaPlana) throws AutenticacaoException {
        if (login == null|| login.isBlank()){
            throw new AutenticacaoException("Informe seu usuário para entrar!");
        }
        Funcionario funcionario = this.funcionarioDAO.buscarPorLogin(login);
        if (funcionario == null){
            throw new AutenticacaoException("Usuário não encontrado!");
        }
        funcionario.autenticar(senhaPlana);
        return funcionario;
    }

    public double calcularSalarioFuncionario(Funcionario funcionario, int mes, int ano) {
        if (funcionario == null){
            return 0.0;
        }
        List<Transacao> transacoesDoMes = this.transacaoDAO.buscarPorFuncionarioNoPeriodo(funcionario, mes, ano);
        double somaComissoes = 0.0;
        for (Transacao t : transacoesDoMes) {
            somaComissoes += t.getComissaoFuncionario();
        }
        return funcionario.calcularSalarioTotal(somaComissoes);
    }

    public Funcionario buscarFuncionarioPorCpf(String cpf) {
        return this.funcionarioDAO.buscarPorCpf(cpf);
    }
}
