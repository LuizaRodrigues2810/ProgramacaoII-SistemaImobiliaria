package model;

import java.time.LocalDate;
import model.exception.AutenticacaoException;
import model.exception.FuncionarioInvalidoException;

public class Funcionario {
    private String nome;
    private String cpf;
    private Endereco endereco;
    private String telefone;
    private String telefoneContato;
    private String telefoneCelular;
    private LocalDate dataIngresso;
    private String cargo;
    private double salarioBase;
    private double percentualComissao;
    private String usuarioLogin;
    private String senhaCriptografada;

    public Funcionario(String nome, String cpf, Endereco endereco, String telefone, String telefoneContato, String telefoneCelular, LocalDate dataIngresso, String cargo, double salarioBase, double percentualComissao, String usuarioLogin, String senhaPlana) throws FuncionarioInvalidoException {
        if (nome == null || nome.isBlank()){
            throw new FuncionarioInvalidoException("Informe o nome do funcionário!");
        }
        if (cpf == null || cpf.isBlank()){
            throw new FuncionarioInvalidoException("Informe o CPF do funcionário!");
        }
        if (usuarioLogin == null || usuarioLogin.isBlank()){
            throw new FuncionarioInvalidoException("Informe um usuário para login!");
        }
        if (salarioBase <= 0){
            throw new FuncionarioInvalidoException("O salário base deve ser maior que zero!");
        }
        if (percentualComissao < 0 || percentualComissao > 1){
            throw new FuncionarioInvalidoException("O percentual de comissão informado é inválido!");
        }

        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefone = telefone;
        this.telefoneContato = telefoneContato;
        this.telefoneCelular = telefoneCelular;
        this.dataIngresso = dataIngresso;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.percentualComissao = percentualComissao;
        this.usuarioLogin = usuarioLogin;
        definirSenha(senhaPlana);
    }

    public double calcularSalarioTotal(double comissoesPeriodo) {
        return salarioBase + comissoesPeriodo;
    }

    private String criptografarSenha(String senhaPlana) {
        String senhaCifrada = "";
        for (int i = 0; i < senhaPlana.length(); i++){
            senhaCifrada += (char) (senhaPlana.charAt(i) + 3);
        }
        return senhaCifrada;
    }

    public void definirSenha(String senhaPlana) throws FuncionarioInvalidoException {
        if (senhaPlana == null || senhaPlana.isBlank()){
            throw new FuncionarioInvalidoException("Digite uma senha válida!");
        }
        this.senhaCriptografada = criptografarSenha(senhaPlana);
    }

    public void autenticar(String senhaPlana) throws AutenticacaoException {
        if (senhaPlana == null || senhaPlana.isBlank()){
            throw new AutenticacaoException("Digite sua senha para entrar!");
        }
        if (!this.senhaCriptografada.equals(criptografarSenha(senhaPlana))){
            throw new AutenticacaoException("Senha incorreta!");
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getTelefoneContato() {
        return telefoneContato;
    }

    public String getTelefoneCelular() {
        return telefoneCelular;
    }

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public String getUsuarioLogin() {
        return usuarioLogin;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setTelefoneContato(String telefoneContato) {
        this.telefoneContato = telefoneContato;
    }

    public void setTelefoneCelular(String telefoneCelular) {
        this.telefoneCelular = telefoneCelular;
    }

    public void setDataIngresso(LocalDate dataIngresso) {
        this.dataIngresso = dataIngresso;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }
}
