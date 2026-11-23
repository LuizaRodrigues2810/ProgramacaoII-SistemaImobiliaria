package model;

import java.util.List;

public class ClienteProprietario extends Cliente{

    public ClienteProprietario(String cpf, String nome, Endereco endereco, List<String> telefones, String email, String sexo, String estadoCivil, String profissao) {
        super(cpf, nome, endereco, telefones, email, sexo, estadoCivil, profissao);
    }

    //herda os atributos da classe Cliente
    //criar o construtor, getters e setters
    //ele herda os getters e setters de cliente
    public String getResumoProrpietario(){
        return  "Nome: " + getNome() +
                "\nCPF: " + getCpf() +
                "\nEmail: " + getEmail() +
                "\nEndereço: " + getEndereco() +
                "\nTelefones: " + getTelefones() +
                "\nSexo: " + getSexo() +
                "\nEstado civil: " + getEstadoCivil() +
                "\nProfissão: " + getProfissao();
    }
}
