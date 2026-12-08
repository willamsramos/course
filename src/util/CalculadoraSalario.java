package util;

// Classe utilitária que calcula o salário líquido descontando o INSS
public class CalculadoraSalario {

  // ===== ATRIBUTOS =====

  // Alíquota do INSS
  public static final double INSS = 0.11;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Retorna o salário líquido a partir do salário bruto
  public static double calcularSalario(double bruto) {
    return bruto * (1 - INSS);

  }
}
