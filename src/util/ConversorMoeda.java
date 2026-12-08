package util;

// Classe utilitária que converte um valor em dólares para reais, com IOF
public class ConversorMoeda {

  // ===== ATRIBUTOS =====

  // Alíquota do IOF aplicada na conversão
  public static final double IFO = 0.06;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Converte dólares para reais usando a cotação e o IOF
  public static double converteReal(double contacao, double dolares) {
    return dolares * contacao * (1 + IFO);
  }
}
