package application;

import java.util.Locale;
import java.util.Scanner;

// Programa que lê alturas e calcula a média
public class ProgramVetor {
  public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    // Lê a quantidade e preenche o vetor de alturas
    int n = sc.nextInt();
    double[] vect = new double[n];

    for (int i = 0; i < n; i++) {
      vect[i] = sc.nextDouble();
    }

    // Soma os valores e divide pela quantidade
    double sum = 0.0;
    for (int i = 0; i < n; i++) {
      sum += vect[i];
    }
    double avg = sum / n;
    System.out.printf("AVEREGE HEIGHT: %.2f%n", avg);

    sc.close();

  }

}
