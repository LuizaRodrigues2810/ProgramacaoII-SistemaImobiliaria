package model;

import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;

import java.util.ArrayList;
import java.util.List;

public class Imobiliaria {
    public static final Double TAXA_IMOBILIARIA_VENDA = 0.06;
    public static final Double TAXA_IMOBILIARIA_LOCACAO = 0.10;

    private String nome;
    private final List<Funcionario> funcionarios;
    private final List<Imovel> imoveis;

    public Imobiliaria(String nome){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("O nome da imobiliária é obrigatório.");
        }
        this.nome = nome;
        this.funcionarios = new ArrayList<>();
        this.imoveis = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da imobiliária é obrigatório.");
        }
        this.nome = nome;
    }
    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }

    public void adicionarFuncionario(Funcionario funcionario) {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário não informado.");
        }
        if (!funcionarios.contains(funcionario)) {
            funcionarios.add(funcionario);
        }
    }

    public void adicionarImovel (Imovel imovel) throws ImovelInvalidoException {
        if(imovel == null){
            throw new ImovelInvalidoException("Imóvel não informado.");
        }
        if(imovel.getSituacao() != SituacaoImovel.DISPONIVEL){
            throw new ImovelInvalidoException("O imóvel precisa estar disponível para ser adicionado.");
        }

        if(imovel.getValorSugerido() == null || imovel.getValorSugerido() <= 0){
            throw new ImovelInvalidoException("O valor sugerido do imóvel deve ser maior que zero.");
        }
        if(imovel.getProprietarios() == null || imovel.getProprietarios().isEmpty()){
            throw new ImovelInvalidoException("O imóvel precisa ter pelo menos um proprietário.");
        }

        if(!imovel.validarCaracteristicas()){
            throw new ImovelInvalidoException("As características do imóvel são inválidas.");
        }
        if(!imoveis.contains(imovel)){
            imoveis.add(imovel);
        }
    }

    public void alterarFinalidade(Imovel imovel, FinalidadeImovel novaFinalidade)
            throws ImovelInvalidoException, StatusImovelInvalidoException {
        if (imovel == null) {
            throw new ImovelInvalidoException("Imóvel não informado.");
        }
        if (novaFinalidade == null) {
            throw new ImovelInvalidoException("A nova finalidade do imóvel é obrigatória.");
        }
        imovel.alterarFinalidade(novaFinalidade);
    }
}
