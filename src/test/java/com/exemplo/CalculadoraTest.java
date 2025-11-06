package com.exemplo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @Test
    void testarSomaDeDoisNumerosPositivos() {
        // Setup (Preparação)
        Calculadora calc = new Calculadora();
        int a = 5;
        int b = 3;
        int resultadoEsperado = 8;

        // Execute (Execução)
        int resultadoObtido = calc.somar(a, b);

        // Verify (Verificação)
        assertEquals(resultadoEsperado, resultadoObtido);
    }
}

