package model;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import model.enums.EstadoCivil;
import model.enums.Sexo;

public abstract class Cliente extends Pessoa {

    private final List<String> telefones = new ArrayList<>();
    private String email;
    private Sexo sexo;
    private EstadoCivil estadoCivil;
    private String profissao;

    protected Cliente(String nome, String cpf, Endereco endereco, List<String> telefones, String email,
                      Sexo sexo, EstadoCivil estadoCivil, String profissao) {
        // nome, cpf e endereço pertencem à Pessoa; validamos antes de repassar
        super(validarTexto(nome, "Nome"),
                validarTexto(cpf, "CPF"),
                Objects.requireNonNull(endereco, "Endereço é obrigatório."));
        setTelefones(telefones);
        setEmail(email);
        setSexo(sexo);
        setEstadoCivil(estadoCivil);
        setProfissao(profissao);
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " é obrigatório.");
        }
        return valor.trim();
    }

    public void adicionarTelefone(String telefone) {
        telefones.add(validarTexto(telefone, "Telefone"));
    }

    public void removerTelefone(String telefone) {
        if (telefones.size() == 1 && telefones.contains(telefone)) {
            throw new IllegalStateException("O cliente precisa ter pelo menos um telefone.");
        }
        telefones.remove(telefone);
    }

    // Devolve uma cópia que não pode ser alterada (encapsulamento)
    public List<String> getTelefones() {
        return List.copyOf(telefones);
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

    public void setTelefones(List<String> novosTelefones) {
        if (novosTelefones == null || novosTelefones.isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos um telefone.");
        }
        // valida tudo antes de alterar a lista atual
        List<String> validados = new ArrayList<>();
        for (String telefone : novosTelefones) {
            validados.add(validarTexto(telefone, "Telefone"));
        }
        telefones.clear();
        telefones.addAll(validados);
    }

    public void setEmail(String email) {
        this.email = validarTexto(email, "E-mail");
    }

    public void setSexo(Sexo sexo) {
        this.sexo = Objects.requireNonNull(sexo, "Sexo é obrigatório.");
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = Objects.requireNonNull(estadoCivil, "Estado civil é obrigatório.");
    }

    public void setProfissao(String profissao) {
        this.profissao = validarTexto(profissao, "Profissão");
    }

    // Dois clientes são iguais se forem do mesmo tipo e tiverem o mesmo CPF
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return getCpf().equals(((Cliente) obj).getCpf());
    }

    @Override
    public int hashCode() {
        return getCpf().hashCode();
    }
}
