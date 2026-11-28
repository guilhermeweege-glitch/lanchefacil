package br.com.lanchefacil.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ItemPedidoTest {

    @Test
    void calcularSubtotal() {
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        ItemPedido itemPedido = new ItemPedido(produto, 3);
        assertEquals(BigDecimal.valueOf(30), itemPedido.calcularSubtotal());
    }

    @Test
    void alterarValorMaior() {
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        ItemPedido itemPedido = new ItemPedido(produto, 3);
        itemPedido.setQuantidade(5);
        assertEquals(5, itemPedido.getQuantidade());
    }

    @Test
    void alterarValorMenor() {
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        ItemPedido itemPedido = new ItemPedido(produto, 3);
        assertThrows(IllegalArgumentException.class, () -> {
            itemPedido.setQuantidade(0);
        });
    }
}

