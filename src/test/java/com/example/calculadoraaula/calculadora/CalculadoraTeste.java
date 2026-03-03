package com.example.calculadoraaula.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;


public class CalculadoraTeste {
   private static Calculadora calculadora = new Calculadora();
    
   @BeforeAll
   private static void setupAll(){
    calculadora = new Calculadora();
    }
    @BeforeEach
    private void setup(){
        System.out.println("Iniciando teste...");
    }
      @AfterEach
      private void tearDown(){
          System.out.println("Teste finalizado.");
      }
  
      @AfterAll
      private static void tearDownAll(){
          calculadora = null;
      }
    @Test
     public void testeSomaNumerosPositivos(){
      //Arrange - definir o cenario de teste
      
       int numero1 = 2;
       int numero2 = 3;
       int resultadoEsperado = 5;

      //Act - executar a acao a ser testada
      int resultadoObtido = calculadora.somar(numero1, numero2);

      //Assert - verificar se o resultado obtido e o esperado
        assertEquals(resultadoEsperado, resultadoObtido);
     }


     @Test
     public void testeSubtrairNumerosPositivos(){
      //Arrange - definir o cenario de teste
     
       int numero1 = 3;
       int numero2 = 2;
       int resultadoEsperado = 1;

      //Act - executar a acao a ser testada
      int resultadoObtido = calculadora.subtrair(numero1, numero2);
      
      //Assert - verificar se o resultado obtido e o esperado
       assertEquals(resultadoEsperado, resultadoObtido);
     }
      @Test
     public void testeMultiplicarNumerosPositivos(){
      //Arrange - definir o cenario de teste
     
       int numero1 = 3;
       int numero2 = 2;
       int resultadoEsperado = 6;

      //Act - executar a acao a ser testada
      int resultadoObtido = calculadora.multiplicar(numero1, numero2);
      
      //Assert - verificar se o resultado obtido e o esperado
        assertEquals(resultadoEsperado, resultadoObtido);
     }

      @Test
     public void testeDividirNumerosPositivos() {
      //Arrange - definir o cenario de teste
     
       int numero1 = 5;
       int numero2 = 2;
       int resultadoEsperado = 2; 

      //Act - executar a acao a ser testada    //Assert - verificar se o resultado obtido e o esperado
      int resultadoObtido = calculadora.dividir(numero1, numero2);
       assertEquals(resultadoEsperado, resultadoObtido);
      

     }
      @Test
     public void testeDividirPorZero(){
      //Arrange - definir o cenario de teste
     
       int numero1 = 3;
       int numero2 = 0;
       String mensagemEsperada = "Erro: divisão por zero não é permitida!.";
      //Act - executar a acao a ser testada    //Assert - verificar se o resultado obtido e o esperado
      Throwable e = assertThrows(ArithmeticException.class, () -> calculadora.dividir(numero1, numero2));
      
       assertEquals(mensagemEsperada, e.getMessage());
     }
}