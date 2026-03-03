package br.edu.ifsp.list02;

import java.util.Scanner;

/*
    Faça um programa que leia um valor inteiro N. Após isso, leia dois vetores A e B de tamanho N. Em seguida, o programa
    deve criar um vetor C com os elementos de A e B intercalados.

    Exemplos de entrada e saída:

    | Entrada                 | Saída                         |
    | -------                 | ------                        |
    | 6                       | 5 10 6 20 3 30 8 40 2 50 0 60 |
    | 5 6 3 8 2 0             |                               |
    | 10 20 30 40 50 60       |                               |
      ---
    | 3                       | 1 1 2 1 3 1                   |
    | 1 2 3                   |                               |
    | 1 1 1                   |                               |

    => Exercício gentilmente cedido pelos profs. Jorge Cutigi e Adenilso Simão (ICMC/USP)
 */
public class Ex06 {
    public static void main(String[] args) {
        //Leia o input
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        int[] arrayA = new int[N];
        int[] arrayB = new int[N];

        for (int i = 0; i < N; i++) {
            arrayA[i] = scanner.nextInt();
        }

        for (int i = 0; i < N; i++) {
            arrayB[i] = scanner.nextInt();
        }

        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        Ex06 ex06 = new Ex06();

        //Escreva o resultado da chamada do método compute() aqui
        System.out.println(ex06.compute(arrayA, arrayB));

    }

    String compute(int[] arrayA, int[] arrayB) {
        int N = arrayA.length;
        int[] arrayC = new int[2 * N];

        int pos = 0;

        for (int i = 0; i < N; i++) {
            arrayC[pos] = arrayA[i];
            pos++;

            arrayC[pos] = arrayB[i];
            pos++;
        }

        String resultado = "";

        for (int i = 0; i < arrayC.length; i++) {
            resultado += arrayC[i];

            if (i < arrayC.length - 1) {
                resultado += " ";
            }
        }

        return resultado;
    }
}
