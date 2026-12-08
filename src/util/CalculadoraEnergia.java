package util;

// Classe utilitária que calcula o valor da conta de energia com ICMS
public class CalculadoraEnergia {

  // ===== ATRIBUTOS =====

  // Alíquota do ICMS
  public static final double ICMS = 0.06;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Calcula o valor da conta a partir do consumo e da tarifa
  public static double calcularContaEnergia(double consumo, double tarifa) {
    return consumo * tarifa * (1 + ICMS);
  }

}
