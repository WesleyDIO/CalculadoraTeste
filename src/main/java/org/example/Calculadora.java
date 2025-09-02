package org.example;

public class Calculadora {

    public int soma(int a, int b){
        return a + b;
    }

    public int subtracao(int a, int b){
        return a - b;
    }

    public int multiplicacao(int a, int b){
        return a * b;
    }

    public int divisao(int a, int b){
        return a / b;
    }

    public static void main(String[] args){

        Calculadora calculadora = new Calculadora();
        System.out.println("Multiplicação 3 x 4 = " + calculadora.multiplicacao(3,4));
        System.out.println("Divisão 10 / 2 = " + calculadora.divisao(10, 2));
    }

}
