package model;

import enums.SituacaoImovel;
import exception.ImovelInvalidoException;
import exception.StatusImovelException;

import java.util.List;

public class Imobiliaria {
    public static final Double Taxa_Imobiliaria_Venda = 0.06;
    public static final Double Taxa_Imobiliaria_Locacao = 0.10;
    private String nome;
    private List<Imovel> imoveis;
    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;
    private List<Fiador> fiadores;
    private List<Transacao> transacoes;

    public Imobiliaria(String nome, List<Imovel> imoveis,List<Cliente> clientes,List<Funcionario> funcionarios
            ,List<Fiador> fiadores,List<Transacao> transacoes){
        this.nome = nome;
        this.imoveis = imoveis;
        this.clientes = clientes;
        this.funcionarios = funcionarios;
        this.fiadores = fiadores;
        this.transacoes = transacoes;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public String getNome() {
        return nome;
    }

    public List<Fiador> getFiadores() {
        return fiadores;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    public void setFiadores(List<Fiador> fiadores) {
        this.fiadores = fiadores;
    }

    public void setFuncionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public void setImoveis(List<Imovel> imoveis) {
        this.imoveis = imoveis;
    }

    public void setTransacoes(List<Transacao> transacoes) {
        this.transacoes = transacoes;
    }
    //precisa criar o construtor, getters e setters

    public void cadastrarImovel (Imovel imovel) throws ImovelInvalidoException {
        if(imovel == null){
            throw new ImovelInvalidoException("Imovel não informado");
        }
        if(imovel.getSituacao() != SituacaoImovel.DISPONIVEL){
            throw new ImovelInvalidoException("Status do imovel inválido");
        }
        if(imovel.getDataAnuncio() == null){
            throw new ImovelInvalidoException("Data do anúncio inválida");
        }
        if(imovel.getValorSugerido() == null || imovel.getValorSugerido() <=0){
            throw new ImovelInvalidoException("Valor sugerido para o imovel é inválido");
        }
        if(imovel.getProprietarios() == null || imovel.getProprietarios().isEmpty()){
            throw new ImovelInvalidoException("Proprietarios inexistentes");
        }
        if(!imovel.validarCaracteristicas()){
            throw new ImovelInvalidoException("Caracteristicas inseridas inválidas");
        }
        ImovelDAO.cadastrar(imovel);
    }
    public List<Imovel> filtrarImoveis(){

    }
    public List<Imovel> buscarImoveisPorPropietarios(){

    }
    public void registrarTransacao(){

    }
    public Double calcularSalarioFuncionario(){

    }
    public void cadastrarCliente(){

    }
    public Boolean atualizarDadosCliente(){

    }
    public void cadastrarFuncionario(){

    }
    public Funcionario autenticarFuncionario(){

    }
    public Boolean cadastrarFiador(){

    }
    public Fiador buscarFiadorPorCpf(){

    }



}
