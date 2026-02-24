package com.example.calculadoraaula.calculadora;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;



public class CalculadoraTeste {
    @Test
     public void testeSomaNumerosPositivos(){
      //Arrange - definir o cenario de teste
       Calculadora calculadora = new Calculadora();
       int numero1 = 2;
       int numero2 = 3;
       int resultadoEsperado = 5;

      //Act - executar a acao a ser testada
      int resultadoObtido = calculadora.somar(numero1, numero2);

      //Assert - verificar se o resultado obtido e o esperado
        Assertions.assertEquals(resultadoEsperado, resultadoObtido);
     }


     @Test
     public void testeSubtrairNumerosPositivos(){
      //Arrange - definir o cenario de teste
       Calculadora calculadora = new Calculadora();
       int numero1 = 3;
       int numero2 = 2;
       int resultadoEsperado = 1;

      //Act - executar a acao a ser testada
      int resultadoObtido = calculadora.subtrair(numero1, numero2);
      
      //Assert - verificar se o resultado obtido e o esperado
        Assertions.assertEquals(resultadoEsperado, resultadoObtido);
     }
}