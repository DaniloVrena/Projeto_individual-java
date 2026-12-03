# Projeto Individual - Loja Nintendo 🎮🍄

Projeto individual de Java que aplica, em um único domínio, os conceitos de **Programação Orientada a
Objetos** vistos em aula: herança, abstração, polimorfismo, encapsulamento, enum, composição/agregação e
tratamento de exceções.

> **Tema:** uma loja de produtos Nintendo que vende consoles, jogos e acessórios. Os nomes e valores usados
> no `Main` são **fictícios** e servem apenas para demonstração.

**Autor:** Danilo Vrena | 1SISA

## Tecnologias 🛠️

* Java 21
* Maven

## Diagrama de classes 📐

![diagrama.png](diagrama.png)

## Conceitos aplicados 📚

| Conceito                      | Onde aparece no projeto                                                                                   |
|-------------------------------|-----------------------------------------------------------------------------------------------------------|
| **POO**                       | Classes `Cliente`, `Pedido`, `Loja`, `Produto` e subclasses, cada uma com atributos e comportamentos.      |
| **Encapsulamento**            | Atributos `private`, acesso por getters e setters, validações dentro dos construtores.                     |
| **Abstração**                 | `Produto` é `abstract` e declara o método abstrato `calcularPrecoFinal(Integer quantidade)`.               |
| **Herança**                   | `Console`, `Jogo` e `Acessorio` estendem `Produto` e reaproveitam nome, preço base e cálculos de desconto. |
| **Polimorfismo**              | `Pedido` chama `produto.calcularPrecoFinal(...)` sem saber o tipo; cada subclasse responde do seu jeito.   |
| **Sobrescrita (`@Override`)** | Cada subclasse implementa `calcularPrecoFinal`.                                                           |
| **Enum**                      | `Genero` (com descrição) e `ClassificacaoIndicativa` (com idade mínima e o método `permiteIdade`).        |
| **Composição / Agregação**    | `Loja` possui uma lista de `Pedido` (composição); `Pedido` se relaciona a `Produto` e `Cliente`.          |
| **Exceções personalizadas**   | Pacote `exception`, com 5 exceções que estendem `RuntimeException`.                                       |
| **Tipos wrapper**             | `Double`, `Integer` e `Boolean` em todos os atributos e métodos.                                          |

## Regras de negócio 📝

### `Produto` (classe abstrata)

* Atributos: `nome` e `precoBase`.
* Lança `ProdutoInvalidoException` se o nome for nulo/vazio ou o preço base for nulo/menor ou igual a 0.
* `calcularPrecoFinal(quantidade)`: **abstrato**, implementado pelas subclasses.
* `calcularDesconto(quantidade)`: desconto de **10%** sobre o preço final quando a quantidade é **maior ou igual a 3**.
* `calcularValorLiquido(quantidade)`: preço final menos o desconto.

### `Console`

* Preço final = `precoBase x quantidade` + **5% de garantia estendida**.

### `Jogo`

* Possui `genero` (`Genero`), `classificacao` (`ClassificacaoIndicativa`) e `digital` (`Boolean`).
* Preço final = `precoBase x quantidade`; se o jogo for **físico**, soma **R$ 20,00 de frete** por pedido.

### `Acessorio`

* Preço final = `precoBase x quantidade`.

### `Cliente`

* Lança `ClienteInvalidoException` se: o nome for nulo/vazio, o CPF não tiver exatamente 11 dígitos ou a data de
  nascimento for nula/futura.
* `calcularIdade()`: retorna a idade em anos.

### Enums

* `Genero`: `AVENTURA`, `PLATAFORMA`, `CORRIDA`, `RPG`, `PUZZLE`, cada um com uma descrição.
* `ClassificacaoIndicativa`: `LIVRE`, `ANOS_10`, `ANOS_12`, `ANOS_14`, `ANOS_16`, `ANOS_18`.
  `permiteIdade(idade)` retorna `true` quando a idade é maior ou igual à idade mínima da classificação.

### `Pedido`

* `adicionarUnidade()`: soma 1 na quantidade.
* `calcularPrecoFinal()`, `calcularDesconto()` e `calcularValorLiquido()`: delegam para o `Produto`.

### `Loja`

* `registrarPedido(Produto, Cliente, Integer)`:
    * `ValorInexistenteException` se produto, cliente ou quantidade forem nulos;
    * `PedidoInvalidoException` se a quantidade for menor ou igual a 0;
    * `ClassificacaoIncompativelException` se o produto for um `Jogo` e a idade do cliente não atender à classificação.
* `buscarPorCpf(String cpf)`: lista os pedidos do CPF (lista vazia se não houver).
* `calcularFaturamentoTotal()`: soma do valor líquido de todos os pedidos.
* `calcularTotalGasto(String cpf)`: soma do valor líquido dos pedidos de um cliente.
* `buscarPedidosDeJogos()`: lista só os pedidos cujo produto é um `Jogo`.

## Estrutura do projeto 📁

```
projeto-individual-nintendo
├── diagrama.png
├── pom.xml
├── README.md
└── src/main/java/school/sptech
    ├── Acessorio.java
    ├── Cliente.java
    ├── ClassificacaoIndicativa.java
    ├── Console.java
    ├── Genero.java
    ├── Jogo.java
    ├── Loja.java
    ├── Main.java
    ├── Pedido.java
    ├── Produto.java
    └── exception
        ├── ClassificacaoIncompativelException.java
        ├── ClienteInvalidoException.java
        ├── PedidoInvalidoException.java
        ├── ProdutoInvalidoException.java
        └── ValorInexistenteException.java
```

## Como executar ▶️

Pela IDE (IntelliJ), abra o projeto e execute a classe `school.sptech.Main`.

Pelo terminal, na raiz do projeto:

```bash
mkdir out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out school.sptech.Main
```

## Saída esperada do `Main` 🖥️

```
Pedido recusado: O jogo Jogo para maiores exige idade mínima de 18 anos

=== Pedidos da loja (polimorfismo em ação) ===
Nintendo Switch OLED x1 | preço final: R$ 2625,00 | desconto: R$ 0,00 | líquido: R$ 2625,00
Mario Kart 8 Deluxe x3 | preço final: R$ 900,00 | desconto: R$ 90,00 | líquido: R$ 810,00
The Legend of Zelda x1 | preço final: R$ 370,00 | desconto: R$ 0,00 | líquido: R$ 370,00
Pro Controller x2 | preço final: R$ 900,00 | desconto: R$ 0,00 | líquido: R$ 900,00

=== Consultas ===
Faturamento total: R$ 4705,00
Total gasto por Ana: R$ 4335,00
Pedidos de jogos: 2

=== Enums ===
AVENTURA -> Exploração de mundos e narrativa
PLATAFORMA -> Saltos, obstáculos e fases
CORRIDA -> Competição em pistas
RPG -> Evolução de personagens e estratégia
PUZZLE -> Quebra-cabeças e raciocínio lógico
Leo (13 anos) pode jogar ANOS_16? false
```
