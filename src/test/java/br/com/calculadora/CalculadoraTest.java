package br.com.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    public void setUp() {
        calculadora = new Calculadora();
    }

    @Test
    public void testSomarNumerosPositivos() {
        assertEquals(10.0, calculadora.somar(5.0, 5.0), 0.001);
    }

    @Test
    public void testSomarNumerosNegativos() {
        assertEquals(-10.0, calculadora.somar(-5.0, -5.0), 0.001);
    }

    @Test
    public void testSomarComZero() {
        assertEquals(5.0, calculadora.somar(5.0, 0.0), 0.001);
    }

    @Test
    public void testSubtrairNumerosPositivos() {
        assertEquals(2.0, calculadora.subtrair(5.0, 3.0), 0.001);
    }

    @Test
    public void testSubtrairNumerosNegativos() {
        assertEquals(2.0, calculadora.subtrair(-3.0, -5.0), 0.001);
    }

    @Test
    public void testSubtrairComZero() {
        assertEquals(5.0, calculadora.subtrair(5.0, 0.0), 0.001);
    }

    @Test
    public void testMultiplicarNumerosPositivos() {
        assertEquals(15.0, calculadora.multiplicar(3.0, 5.0), 0.001);
    }

    @Test
    public void testMultiplicarNumerosNegativos() {
        assertEquals(15.0, calculadora.multiplicar(-3.0, -5.0), 0.001);
    }

    @Test
    public void testMultiplicarComZero() {
        assertEquals(0.0, calculadora.multiplicar(5.0, 0.0), 0.001);
    }

    @Test
    public void testDividirNumerosPositivos() {
        assertEquals(2.0, calculadora.dividir(10.0, 5.0), 0.001);
    }

    @Test
    public void testDividirNumerosNegativos() {
        assertEquals(2.0, calculadora.dividir(-10.0, -5.0), 0.001);
    }

    @Test
    public void testDividirPorZeroLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.dividir(10.0, 0.0);
        });
    }
}
