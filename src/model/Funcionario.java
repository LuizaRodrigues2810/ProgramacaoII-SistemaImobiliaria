package model;

import java.time.LocalDate;
import model.exception.AutenticacaoException;
import model.exception.FuncionarioInvalidoException;

public class Funcionario extends Pessoa {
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
        super(nome, cpf, endereco);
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
        throw new UnsupportedOperationException("A implementar");
    }

    private String criptografarSenha(String senhaPlana) {
        throw new UnsupportedOperationException("A implementar");
    }

    public void definirSenha(String senhaPlana) throws FuncionarioInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public void autenticar(String senhaPlana) throws AutenticacaoException {
        throw new UnsupportedOperationException("A implementar");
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
