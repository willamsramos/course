package application;

import java.util.Locale;
import java.util.Scanner;

// Programa que lê números inteiros e imprime apenas os negativos
public class ProgramVetorTwo {
  static void main() {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.print("Quantos numeros você vai digitar? ");
    int n = sc.nextInt();

    int[] vet = new int[n];

    for (int i = 0; i < n; i++) {
      System.out.print("Digite um numero: ");
      vet[i] = sc.nextInt();
    }

    // Percorre o vetor e mostra somente os valores menores que zero
    System.out.println("NUMERO NEGATIVOS");
    for (int i = 0; i < n; i++) {
      if (vet[i] < 0) {
        System.out.println(vet[i]);
      }
    }
    sc.close();
  }
}
