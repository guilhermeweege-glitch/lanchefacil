package br.com.lanchefacil.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void criaProduto() {
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        assertEquals("Tamagochi", produto.getNome());
        assertEquals(BigDecimal.valueOf(10), produto.getPreco());
        assertTrue(produto.isDisponivel());
    }

    @Test
    void naoAceitarPrecoNegativo() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Produto("Tamagochi", BigDecimal.valueOf(-10), true);
        });
    }

    @Test
    void produtoIndisponivel() {
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), false);
        Pedido pedido = new Pedido();
        assertThrows(IllegalArgumentException.class, () -> {
            pedido.adicionarItem(produto, 2);
        });
    }
}