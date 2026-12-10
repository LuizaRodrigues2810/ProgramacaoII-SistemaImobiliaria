package model;

import java.util.List;
import model.enums.Sexo;
import model.enums.EstadoCivil;

public class ClienteProprietario extends Cliente {

    public ClienteProprietario(String nome, String cpf, Endereco endereco, List<String> telefones, String email, Sexo sexo, EstadoCivil estadoCivil, String profissao) {
        super(nome, cpf, endereco, telefones, email, sexo, estadoCivil, profissao);
    }

    public String getResumoProprietario() {
        String nomeExibicao;
        if (getNome() != null && !getNome().isBlank()) {
            nomeExibicao = getNome().trim();
        } else {
            nomeExibicao = "Nome não informado";
        }

        String cpfExibicao;
        if (getCpf() != null && !getCpf().isBlank()) {
            cpfExibicao = getCpf().trim();
        } else {
            cpfExibicao = "CPF não informado";
        }

        return nomeExibicao + " (CPF: " + cpfExibicao + ")";
    }
    @Override
    public String toString(){
        return getResumoProprietario();
    }

}
