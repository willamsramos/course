package application;

import java.util.Locale;
import java.util.Scanner;

// Programa que lê nome, idade e altura e calcula média e percentual de menores de 16
public class ProgramAlturaIdade {
  static void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.print("Quantos numeros voce vai digitar? ");
    int n = sc.nextInt();

    // Vetores paralelos: cada índice guarda os dados da mesma pessoa
    String[] nomes = new String[n];
    int[] idades = new int[n];
    double[] alturas = new double[n];

    for (int i = 0; i < n; i++) {
      System.out.println("Dados da " + (i + 1) + "a pessoas");
      System.out.print("Nome:");
      nomes[i] = sc.next();
      System.out.print("Idade:");
      idades[i] = sc.nextInt();
      System.out.print("Altura:");
      alturas[i] = sc.nextDouble();
    }

    // Soma as alturas e divide pela quantidade de pessoas
    double soma = 0.0;
    for (int i = 0; i < n; i++) {
      soma = soma + alturas[i];

    }
    double mediaAlturas = soma / n;

    System.out.println();
    System.out.printf("Altura média: %.2f%n", mediaAlturas);

    // Conta quem tem menos de 16 anos e calcula o percentual
    int cont = 0;
    for (int i = 0; i < n; i++) {
      if (idades[i] < 16) {
        cont = cont + 1;
      }
    }

    double percent = cont * 100.0 / n;

    System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", percent);

    // Lista os nomes das pessoas com menos de 16 anos
    for (int i = 0; i < n; i++) {
      if (idades[i] < 16) {
        System.out.println(nomes[i]);
      }
    }
    sc.close();
  }
}
