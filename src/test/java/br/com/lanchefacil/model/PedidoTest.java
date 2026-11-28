package br.com.lanchefacil.model;

import br.com.lanchefacil.service.CalculadoraDesconto;
import br.com.lanchefacil.service.ValidadorPedido;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void pedidoSemProdutos() {
        Pedido pedido = new Pedido();
        assertTrue(pedido.getItens().isEmpty());
    }

    @Test
    void atualizarProdutosPedidos() {
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        pedido.adicionarItem(produto, 2);
        assertEquals(1, pedido.getItens().size());
        assertEquals(2, pedido.getItens().get(0).getQuantidade());
        assertEquals(BigDecimal.valueOf(20), pedido.calcularTotal());
    }

    @Test
    void removerProdutosPedidos() {
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        pedido.adicionarItem(produto, 1);
        pedido.removerItem(produto);
        assertTrue(pedido.getItens().isEmpty());
    }

    @Test
    void calcularValorTotal() {
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        Produto produto1 = new Produto("Sushi", BigDecimal.valueOf(15), true);
        Produto produto2 = new Produto("Pipoca", BigDecimal.valueOf(20), true);
        pedido.adicionarItem(produto, 2);
        pedido.adicionarItem(produto1, 2);
        pedido.adicionarItem(produto2, 2);
        assertEquals(BigDecimal.valueOf(90), pedido.calcularTotal());
    }

    @Test
    void removerProdutoInexistente() {
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        Produto produto1 = new Produto("Sushi", BigDecimal.valueOf(15), true);
        Produto produto2 = new Produto("Pipoca", BigDecimal.valueOf(20), true);
        pedido.adicionarItem(produto, 2);
        BigDecimal totalAntes = pedido.calcularTotal();
        Produto inexistente = new Produto("Inexistente", BigDecimal.valueOf(0), false);
        assertThrows(Exception.class, () -> pedido.removerItem(inexistente));
        assertEquals(totalAntes, pedido.calcularTotal());
        assertEquals(1, pedido.getQuantidadeItens());
    }

    @Test
    void adicinarProdutoNegativo(){
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        Produto produto1 = new Produto("Sushi", BigDecimal.valueOf(15), true);
        Produto produto2 = new Produto("Pipoca", BigDecimal.valueOf(20), true);
        pedido.adicionarItem(produto, 2);
        BigDecimal totalAntes = pedido.calcularTotal();
        assertThrows(Exception.class, () -> pedido.adicionarItem(produto1, -1));
        assertEquals(totalAntes, pedido.calcularTotal());
        assertEquals(1, pedido.getQuantidadeItens());

    }
    @Test
    void executarPedidoCompletoEmPreparacao(){
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        pedido.adicionarItem(produto, 2);
        CalculadoraDesconto Desconto = new CalculadoraDesconto();
        ValidadorPedido validador = new ValidadorPedido();
        assertDoesNotThrow(() -> validador.validar(pedido));
        assertEquals(StatusPedido.ABERTO, pedido.getStatus());
        pedido.alterarStatus(StatusPedido.EM_PREPARACAO);
        assertEquals(StatusPedido.EM_PREPARACAO, pedido.getStatus());
        pedido.alterarStatus(StatusPedido.PRONTO);
        assertEquals(StatusPedido.PRONTO, pedido.getStatus());
        pedido.alterarStatus(StatusPedido.ENTREGUE);
        assertEquals(StatusPedido.ENTREGUE, pedido.getStatus());


    }
}