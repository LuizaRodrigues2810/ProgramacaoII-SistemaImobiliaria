package model;

import dao.ImovelDAO;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;

import java.util.List;

public class Imobiliaria {
    public static final Double TAXA_IMOBILIARIA_VENDA = 0.06;
    public static final Double TAXA_IMOBILIARIA_LOCACAO = 0.10;
    private String nome;

    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;
    private List<Fiador> fiadores;
    private List<Transacao> transacoes;
    private final ImovelDAO imovelDAO = new ImovelDAO();

    public Imobiliaria(String nome, List<Imovel> imoveis,List<Cliente> clientes,List<Funcionario> funcionarios
            ,List<Fiador> fiadores,List<Transacao> transacoes){
        this.nome = nome;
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
        return imovelDAO.listarTodos();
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
        imovelDAO.cadastrarImovel(imovel);
    }
    public List<Imovel> filtrarImoveis(){

    }
    public List<Imovel> buscarImoveisPorPropietarios(ClienteProprietario proprietario ){
        return imovelDAO.buscarPorProprietario(proprietario);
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

    public void alterarFinalidade(Imovel imovel, FinalidadeImovel novaFinalidade) throws StatusImovelInvalidoException {
        imovel.alterarFinalidade(novaFinalidade);
    }
}
