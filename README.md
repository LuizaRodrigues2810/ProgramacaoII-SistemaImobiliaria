# Sistema da Imobiliária

Projeto de Programação II (SI-2026), UNIFESSPA.

Sistema em Java, com interface gráfica (Swing), para gerenciar uma imobiliária: cadastro de imóveis, clientes, funcionários e fiadores, e registro de vendas e locações. Os dados ficam em memória e são perdidos ao fechar o programa.

## Funcionalidades

| Menu | O que permite |
|---|---|
| Imóveis | cadastrar (casa, apartamento, sala comercial e terreno, com um ou mais proprietários), buscar por código, filtrar, buscar por proprietário, alterar finalidade, encerrar locação e listar |
| Clientes | cadastrar (proprietário ou usuário), atualizar endereço e telefones, listar |
| Funcionários | cadastrar, buscar por CPF, calcular salário do mês (salário base + comissões) e listar |
| Fiadores | cadastrar, buscar por CPF e listar |
| Transações | registrar venda ou locação, listar e ver detalhes por número de contrato |

## Regras de negócio

- Taxa da imobiliária: 6% sobre vendas e 10% sobre locações.
- A comissão do funcionário é o percentual dele aplicado sobre o valor fechado.
- Só imóveis disponíveis podem ser vendidos ou locados, e a transação deve respeitar a finalidade do anúncio (venda ou locação).
- A locação exige pelo menos 1 fiador e 2 indicações, e não aceita financiamento.
- O proprietário de um imóvel não pode ser o cliente da mesma transação.
- Um imóvel só muda de finalidade enquanto está disponível.
- O CPF é guardado e comparado exatamente como foi digitado, então use sempre o mesmo formato (por exemplo, `333.333.333-45`).

## Estrutura

| Pacote | Conteúdo |
|---|---|
| `model` | classes do domínio (`model.enums` e `model.exception`) |
| `dao` | armazenamento em memória |
| `controller` | operações do sistema |
| `view` | telas e menus |
| `main` | classes com o `main` |

## Como executar

Requer JDK 25 ou superior (o projeto foi feito com o JDK 26 no IntelliJ IDEA).

Pelo IntelliJ, abra a pasta do projeto e execute uma das classes do pacote `main`:

- `PrincipalComLogin`: abre a tela de login. Já existe um usuário administrador:
    - usuário: `admin`
    - senha: `1234`
- `Principal`: abre o menu principal direto, sem login.

Pelo terminal, na pasta do projeto:

```
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out main.PrincipalComLogin
```

## Documentação

Diagramas de classes (um por página): [docs/Diagrama_Imobiliaria.pdf](docs/Diagrama_Imobiliaria.pdf)

1. Classes (modelo)
2. DAO e Controller
3. Classes e Enums
4. Classes e Exceções
5. Views