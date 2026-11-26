package br.com.lanchefacil.model;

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
    void calcularValorTotal(){
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        Produto produto1 = new Produto("Sushi", BigDecimal.valueOf(15), true);
        Produto produto2 = new Produto("Pipoca", BigDecimal.valueOf(20), true);
        pedido.adicionarItem(produto, 2);
        pedido.adicionarItem(produto1, 2);
        pedido.adicionarItem(produto2, 2);
        assertEquals(BigDecimal.valueOf(90), pedido.calcularTotal());
    }
}