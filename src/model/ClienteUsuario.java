package model;

import java.util.List;

public class ClienteUsuario extends Cliente{
    public ClienteUsuario(String cpf, String nome, Endereco endereco, List<String> telefones, String email, String sexo, String estadoCivil, String profissao) {
        super(cpf, nome, endereco, telefones, email, sexo, estadoCivil, profissao);
    }
    //herda os atributos da classe Cliente

    public String getResumoUsuario(){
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
