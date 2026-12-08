package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Rectangle;

// Programa que lê largura e altura e imprime área, perímetro e diagonal
public class ProgramRectangle {
  public static void main(String[] args) {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    Rectangle ret = new Rectangle();

    // Lê as dimensões do retângulo
    System.out.print("Largura: ");
    ret.width = sc.nextDouble();
    System.out.print("Altura: ");
    ret.height = sc.nextDouble();

    // toString calcula e exibe área, perímetro e diagonal
    System.out.println();
    System.out.println(ret);

    sc.close();
  }
}
