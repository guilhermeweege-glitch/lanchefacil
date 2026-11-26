# LancheFacil — projeto-base para testes unitarios

Aplicacao Java pequena para uma atividade de testes unitarios com **JUnit Jupiter 6.1.3**.

## Requisitos

- JDK 25 instalado e configurado
- Maven 3.9 ou superior
- IntelliJ IDEA (ou outra IDE com suporte a Maven)

## Como abrir

1. Extraia o arquivo ZIP.
2. Abra a pasta `LancheFacil-JUnit6` na IDE.
3. Aguarde a importacao do projeto Maven.
4. Confira se a IDE esta usando o JDK 25 como Project SDK.

## Executar

Na raiz do projeto:

```bash
mvn clean test
```

O projeto vem sem testes implementados intencionalmente. Os alunos devem criar os testes na pasta:

`src/test/java`

## Estrutura

```text
src/
└── main/
    └── java/
        └── br/com/lanchefacil/
            ├── model/
            │   ├── Produto.java
            │   ├── ItemPedido.java
            │   ├── Pedido.java
            │   └── StatusPedido.java
            └── service/
                ├── CalculadoraDesconto.java
                └── ValidadorPedido.java
```

## Regras de negocio implementadas

### Produto
- Nome nao pode ser nulo, vazio ou composto apenas por espacos.
- Preco nao pode ser negativo.
- Um produto pode estar disponivel ou indisponivel.

### ItemPedido
- Deve possuir produto e quantidade maior que zero.
- O subtotal e calculado por `preco * quantidade`.
- A quantidade pode ser alterada, desde que continue maior que zero.

### Pedido
- Comeca com status `ABERTO`.
- Nao permite adicionar produtos indisponiveis.
- Nao permite adicionar quantidade menor ou igual a zero.
- Um mesmo produto nao pode aparecer em duas linhas: ao adiciona-lo novamente, sua quantidade e somada.
- Permite remover um produto pelo proprio objeto `Produto`.
- O total e a soma dos subtotais dos itens.
- A finalizacao valida o pedido e muda o status para `EM_PREPARACAO`.
- Transicoes de status permitidas:
  - `ABERTO` -> `EM_PREPARACAO`
  - `ABERTO` -> `CANCELADO`
  - `EM_PREPARACAO` -> `PRONTO`
  - `EM_PREPARACAO` -> `CANCELADO`
  - `PRONTO` -> `ENTREGUE`
- Status `ENTREGUE` e `CANCELADO` sao finais.

### CalculadoraDesconto
- Pedidos acima de R$ 200,00 recebem 15% de desconto.
- Pedidos acima de R$ 100,00 recebem 10% de desconto.
- Demais pedidos nao recebem desconto.
- O metodo `aplicarDesconto(valor, percentual)` aceita percentuais entre 0 e 1 (inclusive).
- Valores monetarios usam `BigDecimal` e arredondamento para duas casas decimais (`HALF_UP`).

### ValidadorPedido
- Impede a validacao de pedidos vazios.
- Impede a validacao de pedidos que contenham produto que tenha ficado indisponivel depois de ser adicionado.

## Orientacao para a atividade

As classes de producao ja estao implementadas. O objetivo dos alunos e criar testes automatizados em `src/test/java`, sem alterar as classes de producao.

Sugestao: organizar os testes em classes como `ProdutoTest`, `ItemPedidoTest`, `PedidoTest`, `CalculadoraDescontoTest` e `ValidadorPedidoTest`.
