package model;

import java.util.List;
import model.enums.Sexo;
import model.enums.EstadoCivil;

public class ClienteUsuario extends Cliente {

    public ClienteUsuario(String cpf, String nome, Endereco endereco, List<String> telefones, String email, Sexo sexo, EstadoCivil estadoCivil, String profissao) {
        super(nome, cpf, endereco, telefones, email, sexo, estadoCivil, profissao);
    }

    public String getResumoUsuario() {
        throw new UnsupportedOperationException("A implementar");
    }
}
