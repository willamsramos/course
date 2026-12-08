package application;

import util.ConversorMoeda;

import java.util.Locale;
import java.util.Scanner;

// Programa que converte dólares em reais, incluindo o IOF
public class ProgramMoeda {
  static void main(String[] args) {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    // Lê a cotação do dólar e a quantidade a comprar
    System.out.println("Qual é o preço em dólares? ");
    double cotacao = sc.nextDouble();

    System.out.println("Quantos dólares serão comprados?");
    double dolares = sc.nextDouble();

    // Converte usando o método estático da classe utilitária
    double total = ConversorMoeda.converteReal(cotacao, dolares);

    System.out.printf("Valor a ser pago em reais = %.2f%n", total);

    sc.close();
  }
}
