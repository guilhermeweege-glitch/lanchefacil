package br.com.lanchefacil.service;
import br.com.lanchefacil.model.Pedido;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraDescontoTest {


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
}