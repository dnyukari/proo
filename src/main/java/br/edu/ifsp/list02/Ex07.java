package br.edu.ifsp.list02;

import java.util.Scanner;

/*
    Clara está organizando as fotos da sua última viagem num álbum de fotos. Como ela tem muitas fotos, para economizar
    páginas do álbum ela quer colar duas fotos por página do álbum.

    Como as fotos são retangulares, as fotos podem ser coladas giradas (mas sempre com lados paralelos aos da página do
    álbum, para preservar o equilíbrio estético do álbum), mas elas devem sempre ficar inteiramente contidas no interior
    da página, e não devem se sobrepor.

    Em geral, das muitas formas de posicionar as fotos do álbum só algumas (ou nenhuma) satisfazem estas restrições,
    então pode ser difícil decidir se é possível colar as duas fotos em uma mesma página do álbum e, por isso, Clara
    pediu a sua ajuda para escrever um programa que, dadas as dimensões da página e das fotos, decide se é possível
    colar as fotos na página.

    Por exemplo, cada página pode ser 5×7, e duas fotos são 3×4. Nesse caso, é possível colar as duas fotos:
    https://olimpiada.ic.unicamp.br/static/img/task_images/2012f2p2_album.png

    Faça um programa que receba como entrada na primeira linha dois inteiros X e Y, indicando a largura e a altura
    da página do álbum. Cada uma das duas linhas seguintes contém dois inteiros L e H, indicando a largura e a altura
    das fotos.

    Seu programa deve imprimir uma única linha, contendo um único caractere: "S", se é possível colar as duas fotos na
    página do álbum, e "N", caso contrário.

    Exemplos de entrada e saída:

    | Entrada            | Saída  |
    | -------            | ------ |
    | 7 5                | S      |
    | 3 4                |        |
    | 3 4                |        |
    | -------            | ------ |
    | 10 10              | N      |
    | 6 6                |        |
    | 6 6                |        |


    Fonte: Adaptado de Olimpíada Brasileira de Informática (OBI)
    => Exercício gentilmente cedido pelos profs. Jorge Cutigi e Adenilso Simão (ICMC/USP)
 */
public class Ex07 {
    public static void main(String[] args) {
        //Leia o input
        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        int l1 = scanner.nextInt();
        int h1 = scanner.nextInt();

        int l2 = scanner.nextInt();
        int h2 = scanner.nextInt();

        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        Ex07 ex07 = new Ex07();

        //Escreva o resultado da chamada do método compute() aqui
        System.out.println(ex07.compute(x, y, l1, h1, l2, h2));
    }

    String compute(int x, int y, int l1, int h1, int l2, int h2) {
        int[][] foto1 = {
                {l1, h1},
                {h1, l1}
        };

        int[][] foto2 = {
                {l2, h2},
                {h2, l2}
        };

        for (int[] f1 : foto1) {
            for (int[] f2 : foto2) {

                int w1 = f1[0], h1r = f1[1];
                int w2 = f2[0], h2r = f2[1];

                if (w1 + w2 <= x && Math.max(h1r, h2r) <= y) {
                    return "S";
                }

                if (h1r + h2r <= y && Math.max(w1, w2) <= x) {
                    return "S";
                }
            }
        }

        return "N";
    }
}
