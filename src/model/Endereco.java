package model;


public class Endereco {
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    public Endereco(String logradouro, String numero, String complemento, String bairro, String cidade, String estado, String cep) {
        this.logradouro = validarObrigatorio(logradouro, "Logradouro");
        this.numero = validarObrigatorio(numero, "Número");
        this.complemento = normalizarOpcional(complemento);
        this.bairro = validarObrigatorio(bairro, "Bairro");
        this.cidade = validarObrigatorio(cidade, "Cidade");
        this.estado = validarObrigatorio(estado, "Estado");
        this.cep = validarObrigatorio(cep, "CEP");
    }


    private static String validarObrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " é obrigatório.");
        }
        return valor.trim();
    }


    private static String normalizarOpcional(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return valor.trim();
    }


    public String getEnderecoCompleto() {
        StringBuilder sb = new StringBuilder();
        sb.append(logradouro).append(", ").append(numero);
        if (complemento != null) {
            sb.append(", ").append(complemento);
        }
        sb.append(" - ").append(bairro)
                .append(", ").append(cidade).append("/").append(estado)
                .append(" - CEP ").append(cep);
        return sb.toString();
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getCep() {
        return cep;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = validarObrigatorio(logradouro, "Logradouro");
    }

    public void setNumero(String numero) {
        this.numero = validarObrigatorio(numero, "Número");
    }

    public void setComplemento(String complemento) {
        this.complemento = normalizarOpcional(complemento);
    }

    public void setBairro(String bairro) {
        this.bairro = validarObrigatorio(bairro, "Bairro");
    }

    public void setCidade(String cidade) {
        this.cidade = validarObrigatorio(cidade, "Cidade");
    }

    public void setEstado(String estado) {
        this.estado = validarObrigatorio(estado, "Estado");
    }

    public void setCep(String cep) {
        this.cep = validarObrigatorio(cep, "CEP");
    }

    @Override
    public String toString(){
        return getEnderecoCompleto();
    }
}
