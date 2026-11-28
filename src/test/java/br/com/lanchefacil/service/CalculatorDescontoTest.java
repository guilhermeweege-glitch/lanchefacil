package br.com.lanchefacil.service;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorDescontoTest {


    @Test
    void manterValorSemDesconto() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal resultado = calculadora.calcularValorFinal(new BigDecimal("80.00"));
        assertEquals(new BigDecimal("80.00"), resultado);
    }
    @Test
    void aplicarDescontoDezPorcento(){
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal resultado = calculadora.calcularValorFinal(new BigDecimal("200.00"));
        assertEquals(new BigDecimal("180.00"), resultado);
    }
    @Test
    void aplicarDescontoQuinzePorcento(){
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal resultado = calculadora.calcularValorFinal(new BigDecimal("300.00"));
        assertEquals(new BigDecimal("255.00"), resultado);
    }
    @ParameterizedTest
    @CsvSource({
            "50.00, 50.00",
            "100.00, 100.00",
            "100.01, 90.01",
            "150.00, 135.00",
            "200.00, 180.00",
            "200.01, 170.01",
            "300.00, 255.00"
    })
    void calcularValorFinalComDesconto(String valorTotal, String valorEsperado) {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal total = new BigDecimal(valorTotal);
        BigDecimal esperado = new BigDecimal(valorEsperado);
        BigDecimal resultado = calculadora.calcularValorFinal(total);
        assertEquals(0, resultado.compareTo(esperado));
    }
    @Test
    void adicionarDescontoNegativo() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal valorPedido = new BigDecimal("100.00");
        BigDecimal descontoNegativo = new BigDecimal("-100.00");
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcularValorFinal(descontoNegativo));
    }
    @Test
    void aplicarPercentualMaiorQueUm() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal valorPedido = new BigDecimal("100.00");
        BigDecimal percentualMaiorQueUm = new BigDecimal("1.5");
        assertThrows(IllegalArgumentException.class, () -> calculadora.aplicarDesconto(valorPedido, percentualMaiorQueUm));
    }
}
