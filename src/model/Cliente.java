package model;

import java.util.List;
import model.enums.Sexo;
import model.enums.EstadoCivil;

public abstract class Cliente extends Pessoa{
    private List<String> telefones;
    private String email;
    private Sexo sexo;
    private EstadoCivil estadoCivil;
    private String profissao;

    protected Cliente(String nome, String cpf, Endereco endereco, List<String> telefones, String email,
                      Sexo sexo, EstadoCivil estadoCivil, String profissao) {
        super(nome, cpf, endereco);
        this.telefones = telefones;
        this.email = email;
        this.sexo = sexo;
        this.estadoCivil = estadoCivil;
        this.profissao = profissao;
    }

    public void adicionarTelefone(String telefone) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<String> getTelefones() {
        return telefones;
    }

    public String getEmail() {
        return email;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setTelefones(List<String> telefones) {
        this.telefones = telefones;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
}
