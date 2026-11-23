package model;

import java.time.LocalDate;


public class Funcionario {
    private String nome;
    private String cpf;
    private Endereco endereco;
    private String telefone;
    private String telefoneContato;
    private String telefoneCelular;
    private LocalDate dataIngresso;
    private String cargo;
    private Double salarioBase;
    private Double percentualComissao;
    private String usuarioLogin;
    private String senhaCriptografada;

    public Funcionario(String nome, String cpf, Endereco endereco,
                       String telefone, String telefoneContato,
                       String telefoneCelular, LocalDate dataIngresso,
                       String cargo, Double salarioBase,
                       Double percentualComissao, String usuarioLogin,
                       String senhaCriptografada) {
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
        this.senhaCriptografada = senhaCriptografada;
    }
    //criar o construtor, getters e setters

    public Double calcularSalarioTotal(Double comissoesPeriodo){
        Double salariofinal = salarioBase +(comissoesPeriodo * percentualComissao/100);
        return salariofinal;
    }
    public String criptografarSenha(){}
    public void autenticar(){}

}
