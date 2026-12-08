package application;

import entities.Product;

import java.util.Locale;
import java.util.Scanner;


// Programa que lê produtos e calcula o preço médio
public class ProgramVetorClasse {
  static void main() {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    // Cria um vetor de produtos e preenche nome e preço
    int n = sc.nextInt();
    Product[] vect = new Product[n];

    for (int i = 0; i < vect.length; i++) {
      sc.nextLine();
      String name = sc.nextLine();
      double price = sc.nextDouble();
      vect[i] = new Product(name, price);
    }

    // Soma os preços e divide pela quantidade de produtos
    double sum = 0.0;
    for (int i = 0; i < vect.length; i++) {
      sum += vect[i].getPrice();
    }
    double avg = sum / vect.length;

    System.out.printf("AVERAGE PRICE = %.2f%n", avg);

    sc.close();
  }
}
