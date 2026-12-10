package model;

import java.util.List;
import model.enums.Sexo;
import model.enums.EstadoCivil;

public class ClienteProprietario extends Cliente {

    public ClienteProprietario(String cpf, String nome, Endereco endereco, List<String> telefones, String email, Sexo sexo, EstadoCivil estadoCivil, String profissao) {
        super(nome, cpf, endereco, telefones, email, sexo, estadoCivil, profissao);
    }

    public String getResumoProprietario() {
        throw new UnsupportedOperationException("A implementar");
    }
}
