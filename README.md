<div align="center">

# 🏠 Sistema da Imobiliária

**Gestão de imóveis, clientes, funcionários, fiadores, vendas e locações**

![Java](https://img.shields.io/badge/Java-25%2B-orange?logo=openjdk&logoColor=white)
![Interface](https://img.shields.io/badge/Interface-Swing-blue)
![Dados](https://img.shields.io/badge/Dados-em%20mem%C3%B3ria-lightgrey)
![Arquitetura](https://img.shields.io/badge/Arquitetura-View%20%E2%86%92%20Controller%20%E2%86%92%20DAO%20%E2%86%92%20Model-6f42c1)

Projeto de **Programação II (SI-2026)** · Sistemas de Informação · UNIFESSPA

</div>

---

## 📑 Sumário

1. [Sobre o projeto](#-sobre-o-projeto)
2. [Funcionalidades](#-funcionalidades)
3. [Como executar](#-como-executar)
4. [Roteiro de uso (primeiros passos)](#-roteiro-de-uso-primeiros-passos)
5. [Arquitetura](#-arquitetura)
6. [Regras de negócio](#-regras-de-negócio)
7. [Alterações realizadas e motivo](#-alterações-realizadas-e-motivo)
8. [Suposições e limitações conhecidas (S1 a S79)](#-suposições-e-limitações-conhecidas)
9. [Resumo das limitações e melhorias possíveis](#-resumo-das-limitações-e-melhorias-possíveis)
10. [Documentação](#-documentação)

---

## 📌 Sobre o projeto

Sistema em **Java**, com interface gráfica em **Swing**, para gerenciar uma imobiliária: cadastro de imóveis, clientes, funcionários e fiadores, e registro de vendas e locações, com cálculo da taxa da imobiliária, da comissão do funcionário e do salário mensal.

Os dados ficam **somente em memória**: tudo é perdido ao fechar o programa. O sistema foi modelado a partir do diagrama de classes da disciplina e, como o enunciado não detalha todas as situações possíveis, este documento registra **todas as suposições** feitas durante a modelagem e a implementação, para que cada decisão possa ser justificada e, se necessário, evoluída.

---

## ✨ Funcionalidades

| Menu | O que permite |
|---|---|
| 🏘️ **Imóveis** | cadastrar (casa, apartamento, sala comercial e terreno, com um ou mais proprietários), buscar por código, filtrar (finalidade, situação, categoria e bairro), buscar por proprietário, alterar finalidade, encerrar locação e listar |
| 👤 **Clientes** | cadastrar (proprietário ou usuário), atualizar endereço e telefones, listar |
| 🧑‍💼 **Funcionários** | cadastrar, buscar por CPF, calcular salário do mês (salário base + comissões) e listar |
| 🤝 **Fiadores** | cadastrar, buscar por CPF e listar |
| 💰 **Transações** | registrar venda ou locação, listar e ver detalhes por número de contrato |

---

## ▶️ Como executar

Requer **JDK 25 ou superior** (o projeto foi feito com o JDK 26 no IntelliJ IDEA).

**Pelo IntelliJ:** abra a pasta do projeto e execute uma das classes do pacote `main`:

| Classe | O que faz |
|---|---|
| `PrincipalComLogin` | abre a tela de login. Já existe um usuário administrador: **usuário** `admin` · **senha** `1234` |
| `Principal` | abre o menu principal direto, sem login |

**Pelo terminal**, na pasta do projeto:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out main.PrincipalComLogin
```

---

## 🧭 Roteiro de uso (primeiros passos)

Como os cadastros dependem uns dos outros, esta ordem evita mensagens de "não encontrado":

1. **Funcionário** (já existe o `admin` no `PrincipalComLogin`; no `Principal`, cadastre um pelo menu Funcionários).
2. **Cliente proprietário**: quem é dono do imóvel.
3. **Cliente usuário**: quem vai comprar ou alugar.
4. **Imóvel**: informe o CPF do proprietário já cadastrado.
5. **Fiador** (apenas para locação).
6. **Transação**: informe o código do imóvel, o CPF do cliente usuário e o CPF do funcionário responsável. Na locação, a tela pede ainda o CPF do fiador e duas indicações.

---

## 🏗️ Arquitetura

O projeto segue camadas, com **injeção de dependências pelo construtor**: cada camada só conhece a de baixo.

```mermaid
flowchart LR
    V["🖥️ View<br/>(Swing)"] --> C["⚙️ Controller<br/>(regras de fluxo)"]
    C --> D["🗄️ DAO<br/>(listas em memória)"]
    D --> M["📦 Model<br/>(domínio)"]
    C --> M
```

| Pacote | Conteúdo |
|---|---|
| `model` | classes do domínio (`model.enums` e `model.exception`) |
| `dao` | armazenamento em memória (`ArrayList`) |
| `controller` | operações do sistema |
| `view` | telas e menus |
| `main` | classes com o `main` |

**Hierarquia do domínio**

```mermaid
classDiagram
    Imovel <|-- ImovelResidencial
    Imovel <|-- SalaComercial
    Imovel <|-- Terreno
    ImovelResidencial <|-- Casa
    ImovelResidencial <|-- Apartamento
    Pessoa <|-- Cliente
    Pessoa <|-- Funcionario
    Pessoa <|-- Fiador
    Cliente <|-- ClienteUsuario
    Cliente <|-- ClienteProprietario
    Transacao <|-- ContratoVenda
    Transacao <|-- ContratoLocacao
```

---

## 📏 Regras de negócio

- **Taxa da imobiliária:** 6% sobre vendas e 10% sobre locações.
- **Comissão do funcionário:** é o percentual dele aplicado sobre o valor fechado, e sai da taxa da imobiliária (veja o cálculo na seção S57 a S61).
- **Valor da locação:** o valor fechado é o **aluguel mensal**; a taxa e a comissão incidem uma vez sobre ele.
- Só imóveis **disponíveis** podem ser vendidos ou locados, e a transação deve respeitar a finalidade do anúncio (venda ou locação).
- A locação exige **pelo menos 1 fiador e 2 indicações**, e não aceita financiamento.
- O **proprietário** de um imóvel não pode ser o cliente da mesma transação.
- Um imóvel só muda de finalidade enquanto está **disponível**.
- Todo imóvel precisa de **área maior que zero**; casas exigem pelo menos 1 quarto; o terreno precisa que a área bata com largura × comprimento (tolerância de 0,01 m²).
- O **CPF** é guardado e comparado exatamente como foi digitado, então use sempre o mesmo formato (por exemplo, `333.333.333-45`).

---

## 🔧 Alterações realizadas e motivo

Foram feitos dois ajustes na versão analisada, para que o cadastro reflita exatamente o que a pessoa escolhe ou digita na tela:

1. **Tipo de cliente no cadastro (`ClienteView`).**
   A tela oferece os tipos "Usuário" e "Proprietário", mas a comparação era feita com o texto antigo "Cliente Usuário". Com isso, o cliente era sempre criado como proprietário e não havia como cadastrar um usuário, que é quem compra ou aluga.
   **O que mudou:** o combo e a comparação passaram a usar as mesmas constantes (`TIPO_USUARIO` e `TIPO_PROPRIETARIO`). O tipo escolhido é o tipo criado, e o texto só precisa ser alterado em um lugar.

2. **Validação da área do terreno (`Terreno`).**
   A regra do sistema é que a área informada coincida com largura × comprimento (tolerância de 0,01 m²), mas a condição estava escrita ao contrário e aceitava justamente os terrenos com medidas diferentes da área.
   **O que mudou:** a comparação foi corrigida para aceitar os terrenos cujas medidas batem com a área informada. Exemplo: área 100 com 10 × 10 é aceita; área 200 com 10 × 10 é recusada.

---

## 📋 Suposições e limitações conhecidas

O sistema foi modelado a partir do diagrama de classes e do código. Cada item abaixo tem um código (**S1 a S79**) e uma marca de origem:

| Marca | Significado |
|:---:|---|
| **[C]** | implementada no **código** |
| **[D]** | vem do **diagrama** de classes |
| **[L]** | **limitação**: o sistema assume algo sem tratar, e pode ser melhorada em versões futuras |

> As limitações **[L]** são decisões de escopo, adequadas a um sistema acadêmico, em memória e de uso local. Cada uma indica a melhoria possível.

### 1️⃣ Escopo e contexto

O sistema atende uma única imobiliária, em uso local, por uma pessoa de cada vez, sem persistência.

- **S1** [C] **Uma só imobiliária, com nome fixo ("Imobiliária FACSI").** A classe `Imobiliaria` guarda apenas o nome e as taxas. Não há CNPJ, endereço, filiais nem várias imobiliárias no mesmo sistema.
- **S2** [C] **Uso local e mono-usuário.** A interface é Swing com `JOptionPane`. Não há rede, acesso simultâneo nem API.
- **S3** [C] **Persistência somente em memória.** Tudo se perde ao fechar o programa, porque os DAOs são listas `ArrayList`. Gravar em arquivo ou banco seria a evolução natural.
- **S4** [C] **Moeda em reais, com ponto ou vírgula na digitação.** Os valores são `double`/`Double`, sem `BigDecimal` e sem regra de arredondamento. Para um sistema financeiro real, `BigDecimal` seria mais indicado.
- **S5** [C] **Contexto brasileiro.** Usa CPF, CEP, estado civil e bairro. Não há internacionalização nem estrangeiros sem CPF.
- **S6** [C] **Datas no formato ISO (AAAA-MM-DD).** É o formato aceito pelo `LocalDate.parse`, e uma data fora desse formato gera a mensagem "Data inválida".
- **S7** [C] **JDK 25 ou superior.** O construtor de `Funcionario` valida os dados antes de chamar o `super(...)`, o que só compila a partir dessa versão.

### 2️⃣ Acesso e autenticação

Todo funcionário logado tem acesso total ao sistema.

- **S8** [C] **Dois pontos de entrada.** `Principal` abre o menu direto (sem login, `funcionarioLogado = null`) e `PrincipalComLogin` exige autenticação.
- **S9** [C] **Administrador fixo no código.** Usuário `admin`, senha `1234`, criado ao iniciar o `PrincipalComLogin`.
- **S10** [C] **Sem perfis nem permissões.** Qualquer funcionário logado cadastra funcionários e calcula o salário de outros. O cargo é texto livre, sem efeito lógico.
- **S11** [C][L] **Senha protegida por cifra de César (+3 por caractere).** Foi escolhida por ser didática e não depender de bibliotecas externas. Ela é reversível; em um sistema real o ideal é usar hash com sal.
- **S12** [C][D] **Login com maiúsculas e minúsculas diferentes e imutável.** Não há `setUsuarioLogin`. Também não existem troca de senha, bloqueio por tentativas, expiração de senha nem logout formal (a opção é fechar o programa).
- **S13** [C] **Login único e CPF de funcionário único.** O controller recusa o cadastro de um login ou CPF já existente.
- **S14** [C] **Quem registra a transação é o funcionário responsável.** O CPF vem pré-preenchido com o do funcionário logado, mas pode ser trocado por outro CPF.

### 3️⃣ Pessoas e cadastros

O CPF é a chave de identidade de todas as pessoas.

- **S15** [D] **`Pessoa` é a base de `Cliente`, `Funcionario` e `Fiador`.** Todos têm nome, CPF e endereço.
- **S16** [C][L] **Cliente é proprietário ou usuário, nunca os dois.** São subclasses diferentes e o CPF não pode se repetir, então quem é proprietário não pode se cadastrar também como comprador ou inquilino. Permitir os dois papéis seria uma melhoria possível.
- **S17** [C] **O CPF identifica cliente, fiador e funcionário.** As buscas são feitas por CPF.
- **S18** [C][L] **CPF sem validação de dígitos e comparado como foi digitado.** `333.333.333-45` e `33333333345` são tratados como pessoas diferentes. Recomenda-se usar sempre o mesmo formato; validar e normalizar o CPF é uma melhoria possível.
- **S19** [C] **Dados obrigatórios do cliente.** Nome, CPF, endereço, ao menos 1 telefone, e-mail, sexo, estado civil e profissão. O e-mail não é validado nem precisa ser único.
- **S20** [C] **Um cliente nunca fica sem telefone.** A remoção do último telefone é bloqueada.
- **S21** [C][L] **Só endereço e telefones do cliente podem ser atualizados.** Não há edição de nome, e-mail, estado civil etc., nem exclusão de cliente.
- **S22** [C][L] **Fiador com validação em dois níveis.** O cadastro exige nome e CPF no controller, e a verificação completa (telefone e endereço) está em `validarDados()`, que a tela já usa antes de cadastrar. Chamá-la também no controller é uma melhoria possível.
- **S23** [L] **Fiador e cliente podem ter o mesmo CPF.** O fiador pode ser o próprio locatário ou o proprietário, pois não há essa checagem.
- **S24** [C] **Dados do funcionário.** São 3 telefones (telefone, contato e celular), sem validação, salário base maior que zero e comissão entre 0 e 1 (0% a 100%).
- **S25** [C] **A `Imobiliaria` não guarda mais a lista de funcionários.** Eles ficam só no `FuncionarioDAO`. O `FuncionarioController` ainda recebe a `Imobiliaria` no construtor, como mostra o diagrama, mas não a utiliza.
- **S26** [L] **Sem demissão, inativação nem edição de funcionário.** O funcionário cadastrado permanece no sistema.
- **S27** [D] **Sexo tem 3 valores e estado civil tem 4.** Sexo: feminino, masculino e prefiro não informar. Estado civil: casado, solteiro, divorciado e viúvo (sem união estável).
- **S75** [C] **Tipo de cliente respeitado no cadastro.** A tela oferece "Usuário" e "Proprietário", e o tipo escolhido é o tipo criado (veja [Alterações realizadas](#-alterações-realizadas-e-motivo)).

### 4️⃣ Imóveis

Cada imóvel tem uma finalidade e uma situação por vez, e `VENDIDO` é um estado final.

- **S28** [D] **Quatro categorias fixas.** Casa, apartamento, sala comercial e terreno.
- **S29** [C] **Código sequencial automático.** Um contador estático começa em 1, reinicia a cada execução e não é pensado para uso simultâneo por várias pessoas.
- **S30** [C][D] **Todo imóvel tem 1 ou mais proprietários, sem percentual de cota.** Os proprietários são informados por CPFs separados por vírgula e precisam já estar cadastrados como proprietários.
- **S31** [C] **Valor e área obrigatórios.** O valor sugerido deve ser maior que zero. Todas as categorias exigem área positiva (no apartamento, de ao menos 1 m²).
- **S32** [C] **Uma finalidade por vez.** O imóvel é de venda ou de locação, nunca as duas ao mesmo tempo.
- **S33** [C] **Transições de situação restritas.**

  | De | Para | Condição |
    |---|---|---|
  | `DISPONIVEL` | `VENDIDO` | só se a finalidade for venda |
  | `DISPONIVEL` | `LOCADO` | só se a finalidade for locação |
  | `LOCADO` | `DISPONIVEL` | só se a finalidade for locação |
  | `VENDIDO` | qualquer | não permitido (estado final, sem revenda) |

- **S34** [C] **A finalidade só muda com o imóvel disponível.** A mudança reinicia a data do anúncio para hoje, e a nova finalidade não pode ser nula.
- **S35** [C][L] **Encerrar a locação volta o imóvel para disponível.** Não existe prazo, vencimento nem renovação de contrato.
- **S36** [C][L] **Validação adequada a cada tipo de imóvel.**

  | Tipo | O que exige |
    |---|---|
  | Casa | área > 0, quartos ≥ 1, suítes ≥ 0, vagas ≥ 0 |
  | Apartamento | área ≥ 1, suítes ≥ 0, vagas ≥ 0, andar ≥ 0, condomínio ≥ 0 |
  | Sala comercial | área > 0, ≥ 1 cômodo, ≥ 1 banheiro |
  | Terreno | largura > 0, comprimento > 0 e área coerente com as medidas |

  Padronizar as regras entre os tipos (por exemplo, exigir quartos também no apartamento) é uma melhoria possível.
- **S37** [C][L] **O terreno é sempre criado disponível e com data de construção nula.** A data do anúncio vem do formulário.
- **S38** [C][L] **Só imóvel disponível pode ser cadastrado.** O formulário ainda mostra o campo "Situação"; escolher outra opção que não seja disponível resulta em mensagem de erro.
- **S39** [C] **Fonte única de imóveis.** Os imóveis ficam só no `ImovelDAO`.
- **S40** [L] **Sem edição de valor, exclusão, histórico de preços nem fotos.** Imóveis com o mesmo endereço são aceitos.
- **S41** [C] **Filtros combináveis.** O filtro de bairro ignora maiúsculas, mas diferencia acentos. Vazio ou "Todos" significa sem filtro.
- **S42** [L] **Datas sem validação cruzada.** A data de construção pode ser futura e a data do anúncio pode ser anterior à construção.
- **S76** [C] **Área do terreno coerente com as medidas.** A área informada deve coincidir com largura × comprimento (tolerância de 0,01 m²), como descrito em [Alterações realizadas](#-alterações-realizadas-e-motivo).

### 5️⃣ Transações (venda e locação)

Cada transação é um evento único, com 1 imóvel, 1 cliente usuário e 1 funcionário, sem ciclo de vida posterior.

- **S43** [D][C] **Composição fixa.** Exatamente 1 imóvel, 1 cliente usuário e 1 funcionário por transação. Não há co-compradores nem vários vendedores.
- **S44** [C] **Só imóvel disponível pode ser negociado**, e a transação deve casar com a finalidade anunciada: um imóvel anunciado para locação não pode ser vendido, e vice-versa.
- **S45** [C] **O proprietário não pode ser o cliente da mesma transação.** A comparação é feita por CPF.
- **S46** [C] **Só cliente usuário pode comprar ou alugar.** Um cliente proprietário informado como comprador é recusado.
- **S47** [C] **Valor real maior que zero.** O valor fechado pode diferir do valor sugerido, sem piso nem teto.
- **S48** [L] **Data da transação livre.** Pode ser passada ou futura e não precisa ser posterior ao anúncio.
- **S49** [C] **Formas de pagamento.** À vista, financiamento, PIX, boleto e cartão de crédito. A venda aceita todas; a locação não aceita financiamento.
- **S50** [C][L] **Garantias da locação.** Exige 1 ou mais fiadores e 2 ou mais indicações, sem validar nem eliminar repetições (o mesmo fiador poderia entrar duas vezes). Na tela, é informado um fiador por CPF e duas indicações.
- **S51** [C] **Número do contrato sequencial global.** Um contador estático atribui o número só quando a transação é registrada com sucesso, começando em 1.
- **S52** [C] **Efeito no imóvel.** A venda marca o imóvel como vendido (registro da escritura); a locação marca como locado.
- **S53** [L] **Sem pagamento mensal de aluguel, parcelas, cancelamento, estorno nem rescisão.** A transação é registrada uma única vez.
- **S54** [C][L] **Métodos de alteração em `Transacao`.** Os setters seguem a convenção JavaBeans e não são usados no fluxo do sistema depois do registro. Torná-los privados ou removê-los é uma melhoria possível.
- **S55** [C][L] **Exceção de garantias da locação.** A falta de garantias é sinalizada com `IllegalArgumentException`, uma exceção de validação padrão do Java, tratada pela tela. O diagrama indica `TransacaoInvalidaException`, e alinhar os dois é uma melhoria possível.
- **S56** [C] **Validação em duas camadas.** O contrato é validado no construtor e no controller, o que repete algumas regras por segurança.

### 6️⃣ Cálculo financeiro

A comissão do funcionário é descontada da taxa da imobiliária, e o repasse ao proprietário não é calculado.

```text
comissão          = valorReal × percentualDoFuncionário
valorImobiliária  = valorReal × taxa − comissão
```

**Exemplo (venda de R$ 100.000,00, funcionário com 5%):** taxa de 6% = R$ 6.000,00; comissão = R$ 5.000,00; valor da imobiliária = R$ 6.000,00 − R$ 5.000,00 = **R$ 1.000,00**.

- **S57** [D][C] **Taxas fixas no código.** Venda 6% e locação 10%, iguais para toda a imobiliária, na classe `Imobiliaria`.
- **S58** [C] **Comissão = valor real × percentual do funcionário.**
- **S59** [C] **Valor da imobiliária = valor real × taxa − comissão.** Presume-se que a comissão sai da taxa da imobiliária.
- **S60** [C][L] **Percentual de comissão menor ou igual à taxa.** O sistema presume que o percentual do funcionário não ultrapassa a taxa da imobiliária (por exemplo, 5% contra 6% na venda). Validar essa relação e recusar a transação é uma melhoria possível.
- **S61** [C][L] **Valor da locação = aluguel mensal.** Na locação, o valor real é o valor-base do aluguel mensal, e a taxa e a comissão incidem uma única vez sobre ele.
- **S62** [L] **Repasse ao proprietário não calculado.** Só se calculam a parte da imobiliária e a do funcionário.
- **S63** [C] **Comissão integral ao funcionário da transação.** Não há divisão entre corretores.
- **S64** [C] **Salário mensal = salário base + soma das comissões do mês/ano.** Não há descontos, encargos nem bônus, e vale a data da transação, não a do recebimento.
- **S65** [C] **Salário calculado sob demanda.** Ele não é gravado: não há folha de pagamento nem histórico.

### 7️⃣ Arquitetura e relação com o diagrama

- **S66** [D] **Arquitetura em camadas** (View, Controller, DAO, Model), com injeção de dependências pelo construtor.
- **S67** [D][C] **Dois tipos de exceção.** As exceções de domínio herdam de `ImobiliariaException` (checked). Os erros de validação de cliente e de endereço usam `IllegalArgumentException` (unchecked).
- **S68** [D][C] **O diagrama simplifica o código.** Por exemplo, `double` no diagrama contra `Double` no código para valor, área e taxas.
- **S69** [D][C] **Classes abstratas.** `Imovel`, `ImovelResidencial`, `Transacao`, `Pessoa` e `Cliente` não podem ser instanciadas diretamente. A `Imobiliaria` só guarda nome e taxas, sem comportamento.
- **S70** [C] **Igualdade de clientes.** `Cliente.equals` e `hashCode` usam a classe e o CPF, e `ImovelDAO.buscarPorProprietario` depende disso.
- **S71** [C] **`alterarFinalidade` existe só no `ImovelController`.**
- **S72** [C][L] **`formatarComodosResidenciais()` vazio.** O método de `ImovelResidencial` retorna texto vazio e fica como ponto de extensão para uma versão futura.
- **S73** [C][L] **Campos numéricos presumidos preenchidos.** As validações dos imóveis presumem que os campos numéricos têm valor, o que o formulário garante. Checar valores nulos nas próprias classes é uma melhoria possível.
- **S74** [C] **Sem testes automatizados.** Existe só a classe `ZonaTestes`, de uso manual, que cobre `Endereco` e `Cliente`.
- **S77** [D][C] **Exceções no diagrama.** Na página de exceções, o `ContratoLocacao` aparece lançando `TransacaoInvalidaException`, como no código, e a `Imobiliaria` não lança exceções.
- **S78** [D][C] **Construtor do `ImovelController`.** É `(imovelDAO)` tanto no diagrama quanto no código, já que a `Imobiliaria` guarda só nome e taxas.
- **S79** [D][C] **Terreno e constantes da tela de clientes.** A assinatura de `ImovelView.criarTerreno`, com o parâmetro `dataAnuncio`, e as constantes `TIPO_USUARIO` e `TIPO_PROPRIETARIO` da `ClienteView` estão iguais no diagrama e no código.

### 8️⃣ Fora do escopo

Presume-se que não façam parte do sistema, por não aparecerem no diagrama nem no código:

- relatórios financeiros;
- agenda de visitas;
- geração de contratos e documentos em PDF;
- notificações;
- histórico e auditoria;
- exclusão de registros;
- integração com cartório, banco ou financiamento.

---

## 🔭 Resumo das limitações e melhorias possíveis

| Tema | Limitação atual | Melhoria possível | Itens |
|---|---|---|---|
| Segurança | senha com cifra de César; sem perfis | hash com sal; perfis de acesso | S10, S11, S12 |
| CPF | sem validação de dígitos; formato livre | validar e guardar só os 11 dígitos | S18 |
| Cadastros | só endereço e telefone são editáveis; sem exclusão | edição completa e inativação | S21, S26, S40 |
| Papéis | cliente é proprietário ou usuário | permitir os dois papéis | S16 |
| Imóveis | validações diferentes por tipo; datas sem checagem | padronizar regras; validar datas | S36, S42 |
| Transações | sem ciclo de vida (cancelamento, rescisão, parcelas) | acompanhar o contrato após o registro | S35, S48, S53 |
| Cálculos | comissão presumida ≤ taxa; sem repasse ao proprietário | validar a relação; calcular o repasse | S60, S62 |
| Persistência | dados só em memória | arquivo ou banco de dados | S3 |
| Qualidade | sem testes automatizados | testes unitários | S74 |

---

## 📚 Documentação

Diagramas de classes (um por página): [docs/Diagrama_Imobiliaria.pdf](docs/Diagrama_Imobiliaria.pdf)

1. Classes (modelo)
2. DAO e Controller
3. Classes e Enums
4. Classes e Exceções
5. Views