
// É um arquivo temporário para testar as classes que estão sendo refatoradas
// Testadas: ENDEREÇO , CLIENTE


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Cliente;
import model.ClienteProprietario;
import model.ClienteUsuario;
import model.Endereco;
import model.enums.EstadoCivil;
import model.enums.Sexo;


public static void main(String[] args) {

    IO.println("\n---------------TESTES COM CLIENTE---------------\n");
    testarCriacaoValida();
    testarCamposObrigatorios();
    testarTelefones();
    testarSetters();
    testarEqualsEHashCode();
    System.out.println("\n===== RESULTADO CLIENTE: " + passou + " passaram, " + falhou + " falharam =====");
}

private static void testarInvalido(String cenario, String logradouro, String numero,
                                   String complemento, String bairro, String cidade,
                                   String estado, String cep) {
    try {
        Endereco endereco = new Endereco(logradouro, numero, complemento, bairro, cidade, estado, cep);
        System.out.println("FALHOU [" + cenario + "]: aceitou endereço inválido -> " + endereco);
    } catch (IllegalArgumentException e) {
        System.out.println("PASSOU [" + cenario + "]: bloqueou (" + e.getMessage() + ")");
    }
}

private static int passou = 0;
private static int falhou = 0;

// ---------- dados de apoio ----------

private static Endereco enderecoValido() {
    return new Endereco("Rua das Flores", "120", null,
            "Centro", "Marabá", "PA", "68500-000");
}

private static List<String> telefones() {
    return new ArrayList<>(List.of("94 99999-0000"));
}

private static ClienteProprietario proprietario(String nome, String cpf) {
    return new ClienteProprietario(nome, cpf, enderecoValido(), telefones(),
            "maria@email.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Professora");
}

// ---------- cenários ----------

private static void testarCriacaoValida() {
    System.out.println("--- Casos válidos ---");

    Cliente c = proprietario("  Maria Silva  ", "111.111.111-11");
    verificar("Nome é guardado sem espaços nas pontas", "Maria Silva".equals(c.getNome()));
    verificar("CPF é guardado", "111.111.111-11".equals(c.getCpf()));
    verificar("E-mail é guardado", "maria@email.com".equals(c.getEmail()));
    verificar("Sexo é guardado", c.getSexo() == Sexo.FEMININO);
    verificar("Estado civil é guardado", c.getEstadoCivil() == EstadoCivil.SOLTEIRO);
    verificar("Profissão é guardada", "Professora".equals(c.getProfissao()));
    verificar("Começa com 1 telefone", c.getTelefones().size() == 1);

    // ClienteUsuario recebe (cpf, nome, ...): a ordem é diferente do proprietário
    ClienteUsuario u = new ClienteUsuario("222.222.222-22", "João Souza", enderecoValido(), telefones(),
            "joao@email.com", Sexo.MASCULINO, EstadoCivil.CASADO, "Engenheiro");
    verificar("ClienteUsuario: nome e CPF nos campos certos",
            "João Souza".equals(u.getNome()) && "222.222.222-22".equals(u.getCpf()));
}

private static void testarCamposObrigatorios() {
    System.out.println("\n--- Campos obrigatórios inválidos (1 por vez) ---");

    esperarErro("Nome em branco", IllegalArgumentException.class, () ->
            new ClienteProprietario("   ", "111", enderecoValido(), telefones(),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("Nome null", IllegalArgumentException.class, () ->
            new ClienteProprietario(null, "111", enderecoValido(), telefones(),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("CPF em branco", IllegalArgumentException.class, () ->
            new ClienteProprietario("Ana", "", enderecoValido(), telefones(),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("CPF null", IllegalArgumentException.class, () ->
            new ClienteProprietario("Ana", null, enderecoValido(), telefones(),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("Endereço null", NullPointerException.class, () ->
            new ClienteProprietario("Ana", "111", null, telefones(),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("E-mail em branco", IllegalArgumentException.class, () ->
            new ClienteProprietario("Ana", "111", enderecoValido(), telefones(),
                    " ", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("Sexo null", NullPointerException.class, () ->
            new ClienteProprietario("Ana", "111", enderecoValido(), telefones(),
                    "a@a.com", null, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("Estado civil null", NullPointerException.class, () ->
            new ClienteProprietario("Ana", "111", enderecoValido(), telefones(),
                    "a@a.com", Sexo.FEMININO, null, "Dev"));
    esperarErro("Profissão em branco", IllegalArgumentException.class, () ->
            new ClienteProprietario("Ana", "111", enderecoValido(), telefones(),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, ""));
}

private static void testarTelefones() {
    System.out.println("\n--- Telefones ---");

    esperarErro("Lista de telefones null", IllegalArgumentException.class, () ->
            new ClienteProprietario("Ana", "111", enderecoValido(), null,
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("Lista de telefones vazia", IllegalArgumentException.class, () ->
            new ClienteProprietario("Ana", "111", enderecoValido(), new ArrayList<>(),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));
    esperarErro("Telefone em branco dentro da lista", IllegalArgumentException.class, () ->
            new ClienteProprietario("Ana", "111", enderecoValido(), Arrays.asList("94 99999-0000", " "),
                    "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev"));

    // O construtor deve copiar a lista recebida
    List<String> original = telefones();
    Cliente c = new ClienteProprietario("Ana", "111", enderecoValido(), original,
            "a@a.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev");
    original.add("94 98888-1111");
    verificar("Alterar a lista original não muda o cliente", c.getTelefones().size() == 1);

    // getTelefones devolve cópia que não pode ser alterada
    esperarErro("getTelefones() não pode ser alterada por fora",
            UnsupportedOperationException.class, () -> c.getTelefones().add("123"));

    c.adicionarTelefone("94 98888-1111");
    verificar("adicionarTelefone adiciona", c.getTelefones().size() == 2);
    esperarErro("adicionarTelefone em branco", IllegalArgumentException.class,
            () -> c.adicionarTelefone("  "));
    esperarErro("adicionarTelefone null", IllegalArgumentException.class,
            () -> c.adicionarTelefone(null));

    c.removerTelefone("94 98888-1111");
    verificar("removerTelefone remove (sobra 1)", c.getTelefones().size() == 1);
    esperarErro("Não remove o último telefone", IllegalStateException.class,
            () -> c.removerTelefone("94 99999-0000"));

    // setTelefones inválido não pode apagar a lista atual
    esperarErro("setTelefones com lista vazia", IllegalArgumentException.class,
            () -> c.setTelefones(new ArrayList<>()));
    esperarErro("setTelefones com item em branco", IllegalArgumentException.class,
            () -> c.setTelefones(Arrays.asList("94 97777-2222", "")));
    verificar("Lista antiga preservada após setTelefones inválido",
            c.getTelefones().size() == 1 && "94 99999-0000".equals(c.getTelefones().get(0)));

    c.setTelefones(Arrays.asList("94 97777-2222", "94 96666-3333"));
    verificar("setTelefones válido substitui a lista", c.getTelefones().size() == 2);
}

private static void testarSetters() {
    System.out.println("\n--- Setters ---");

    Cliente c = proprietario("Ana", "111");
    c.setEmail("novo@email.com");
    verificar("setEmail válido", "novo@email.com".equals(c.getEmail()));
    c.setProfissao("Médica");
    verificar("setProfissao válido", "Médica".equals(c.getProfissao()));
    c.setSexo(Sexo.MASCULINO);
    verificar("setSexo válido", c.getSexo() == Sexo.MASCULINO);
    c.setEstadoCivil(EstadoCivil.CASADO);
    verificar("setEstadoCivil válido", c.getEstadoCivil() == EstadoCivil.CASADO);

    esperarErro("setEmail em branco", IllegalArgumentException.class, () -> c.setEmail(""));
    esperarErro("setProfissao null", IllegalArgumentException.class, () -> c.setProfissao(null));
    esperarErro("setSexo null", NullPointerException.class, () -> c.setSexo(null));
    esperarErro("setEstadoCivil null", NullPointerException.class, () -> c.setEstadoCivil(null));
    verificar("Valores antigos preservados após setter inválido",
            "novo@email.com".equals(c.getEmail()) && "Médica".equals(c.getProfissao()));
}

private static void testarEqualsEHashCode() {
    System.out.println("\n--- equals e hashCode ---");

    Cliente a = proprietario("Maria", "111");
    Cliente mesmoCpf = proprietario("Maria Outra", "111");
    Cliente outroCpf = proprietario("Maria", "999");
    Cliente usuarioMesmoCpf = new ClienteUsuario("111", "Maria", enderecoValido(), telefones(),
            "m@m.com", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Dev");

    verificar("Mesmo tipo e mesmo CPF são iguais", a.equals(mesmoCpf));
    verificar("hashCode igual para clientes iguais", a.hashCode() == mesmoCpf.hashCode());
    verificar("CPF diferente não é igual", !a.equals(outroCpf));
    verificar("Proprietário e usuário com mesmo CPF são diferentes", !a.equals(usuarioMesmoCpf));
    verificar("Não é igual a null", !a.equals(null));
    verificar("É igual a si mesmo", a.equals(a));

    List<Cliente> lista = new ArrayList<>();
    lista.add(a);
    verificar("list.contains detecta cliente duplicado", lista.contains(mesmoCpf));
}

// ---------- utilitários ----------

private static void verificar(String cenario, boolean condicao) {
    if (condicao) {
        passou++;
        System.out.println("PASSOU [" + cenario + "]");
    } else {
        falhou++;
        System.out.println("FALHOU [" + cenario + "]");
    }
}

private static void esperarErro(String cenario, Class<? extends RuntimeException> esperado, Runnable acao) {
    try {
        acao.run();
        falhou++;
        System.out.println("FALHOU [" + cenario + "]: não lançou " + esperado.getSimpleName());
    } catch (RuntimeException e) {
        if (esperado.isInstance(e)) {
            passou++;
            System.out.println("PASSOU [" + cenario + "]: bloqueou (" + e.getMessage() + ")");
        } else {
            falhou++;
            System.out.println("FALHOU [" + cenario + "]: lançou " + e.getClass().getSimpleName()
                    + " em vez de " + esperado.getSimpleName());
        }
    }
}