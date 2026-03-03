package br.edu.ifsp.list02;

import java.util.Scanner;
import java.util.StringJoiner;

/*
    Leia um conjunto de cinco números inteiros não repetidos em uma única linha e os armazene em um vetor de 10 posições.
    A partir daí, leia um número por vez. Se o número ainda não estiver no conjunto, faça a inclusão após o último número.
    Caso ele esteja no conjunto, remova o número e libere espaço no array. A cada iteração imprima o vetor. O programa
    acaba quando o array ficar totalmente cheio ou vazio. Veja o exemplo na imagem anexa.

    Qualquer valor fora do domínio de entrada tem como saída esperada a String "Erro".
 */
public class Ex03 {
    public static final int ARRAY_SIZE = 10;
    public static final int INITIAL_SIZE = 5;

    public static void main(String[] args) {
        //Leia o input
        Scanner scanner = new Scanner(System.in);

        int[] firstFive = new int[INITIAL_SIZE];
        int[] otherInts = new int[ARRAY_SIZE];

        for (int i = 0; i < INITIAL_SIZE; i++) {
            firstFive[i] = scanner.nextInt();
        }

        for (int i = 0; i < ARRAY_SIZE; i++) {
            otherInts[i] = scanner.nextInt();
        }

        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        Ex03 ex03 = new Ex03();

        //Escreva o resultado da chamada do método compute() aqui
        System.out.println(ex03.compute(firstFive, otherInts));
    }


    String compute(int[] firstFive, int[] otherInts) {
        //put your logic here

        int[] array = new int[ARRAY_SIZE];
        int size = INITIAL_SIZE;

        for (int i = 0; i < INITIAL_SIZE; i++) {
            array[i] = firstFive[i];
        }

        StringBuilder output = new StringBuilder();

        for (int value : otherInts) {

            int index = indexOf(array, size, value);

            if (index == -1) {
                if (size == ARRAY_SIZE) break;
                array[size] = value;
                size++;
            } else {
                for (int i = index; i < size - 1; i++) {
                    array[i] = array[i + 1];
                }
                size--;
            }
            output.append(arrayToString(array, size)).append("\n");

            if (size == 0) break;
        }
        return output.toString().trim();
    }

    private int indexOf(int[] array, int size, int value) {
        for (int i = 0; i < size; i++) {
            if (array[i] == value) return i;
        }
        return -1;
    }
    private String arrayToString(int[] array, int size) {
        StringJoiner joiner = new StringJoiner(", ");
        for (int i = 0; i < size; i++) {
            joiner.add(String.valueOf(array[i]));
        }
        return joiner.toString();
    }
}
