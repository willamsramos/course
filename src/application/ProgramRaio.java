package application;

import java.util.Locale;
import java.util.Scanner;

import util.CalculadoraPi;

// Programa que calcula circunferência e volume a partir do raio
public class ProgramRaio {

  public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o raio: ");
    double raio = sc.nextDouble();

    // Usa os métodos estáticos e a constante PI da classe utilitária
    double c = CalculadoraPi.circunferencia(raio);

    double v = CalculadoraPi.volume(raio);

    System.out.printf("Circunferência: %.2f%n", c);
    System.out.printf("Volume: %.2f%n", v);
    System.out.printf("PI valor: %.2f%n", CalculadoraPi.PI);

    sc.close();
  }

}
