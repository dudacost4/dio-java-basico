package edu.costa.exercicios;
public class Operadores {
    public static void main(String[] args) {

        String nome1 = "Eduarda";
        String nome2 = "Eduarda";

        System.out.println(nome1 == nome2);

        int numero1 = 1;
        int numero2 = 2;

        boolean simNao = numero1 == numero2;

        if (numero1 == numero2) {
            System.out.println("A nossa condição é verdadeira");
        }

        System.out.println("número Um igual a número Dois? " + simNao);

        simNao = numero1 != numero2;

        System.out.println("número Um igual a número Dois? " + simNao);

        simNao = numero1 > numero2;

        System.out.println("número Um maior a número Dois? " + simNao);
    }
}
