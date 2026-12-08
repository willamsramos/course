package application;

import java.util.Scanner;

// Programa que lê uma matriz quadrada, mostra a diagonal principal e conta os negativos
public class ProgramMatriz {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Cria a matriz n x n e preenche com os valores digitados
        int n = sc.nextInt();
        int[][] mat = new int[n][n];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        // Imprime os elementos em que linha e coluna são iguais
        System.out.println("Main diagonal:");
        for (int i = 0; i < mat.length; i++) {
            System.out.print(mat[i][i] + " ");
        }
        System.out.println();

        // Conta quantos números da matriz são negativos
        int count = 0;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] < 0) {
                    count++;
                }
            }
        }
        System.out.println("Negative numbers = " + count);

        sc.close();

    }
}
