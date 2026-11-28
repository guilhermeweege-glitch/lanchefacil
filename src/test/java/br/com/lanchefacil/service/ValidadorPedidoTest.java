package br.com.lanchefacil.service;

import br.com.lanchefacil.model.ItemPedido;
import br.com.lanchefacil.model.Pedido;
import br.com.lanchefacil.model.Produto;
import br.com.lanchefacil.model.StatusPedido;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ValidadorPedidoTest {
    @Test
    void pedidosemproduto() {
      Pedido pedido = new Pedido();
        ValidadorPedido validador = new ValidadorPedido();
        assertThrows(IllegalStateException.class, () -> validador.validar(pedido));

        }
    @Test
    void pedidoDisponivel() {
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), true);
        pedido.adicionarItem(produto, 2);
        ValidadorPedido validador = new ValidadorPedido();
        assertDoesNotThrow(() -> validador.validar(pedido));
    }
    @Test
    void produtoIndisponivel() {
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Tamagochi", BigDecimal.valueOf(10), false);
        ValidadorPedido validador = new ValidadorPedido();
        assertThrows(IllegalStateException.class, () -> validador.validar(pedido));
    }
    @Test
    void permitirTransicaoEmPreparacao(){
        Pedido pedido = new Pedido();
        pedido.alterarStatus(StatusPedido.EM_PREPARACAO);
        ValidadorPedido validador = new ValidadorPedido();
        assertEquals(StatusPedido.EM_PREPARACAO, pedido.getStatus());
    }
    @Test
    void permitirTransicaoParaCancelado(){
        Pedido pedido = new Pedido();
        pedido.alterarStatus(StatusPedido.CANCELADO);
        ValidadorPedido validador = new ValidadorPedido();
        assertEquals(StatusPedido.CANCELADO, pedido.getStatus());
    }

    @Test
    void devePermitirTransicoesDeEmPreparacaoParaProntoECancelado() {

        Pedido pedidoPronto = new Pedido();
        pedidoPronto.alterarStatus(StatusPedido.EM_PREPARACAO);
        pedidoPronto.alterarStatus(StatusPedido.PRONTO);
        assertEquals(StatusPedido.PRONTO, pedidoPronto.getStatus());
        Pedido pedidoCancelado = new Pedido();
        pedidoCancelado.alterarStatus(StatusPedido.EM_PREPARACAO);
        pedidoCancelado.alterarStatus(StatusPedido.CANCELADO);
        assertEquals(StatusPedido.CANCELADO, pedidoCancelado.getStatus());
    }

}






