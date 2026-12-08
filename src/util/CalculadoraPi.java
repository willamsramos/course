package util;

// Classe utilitária com cálculos de circunferência e volume usando PI
public class CalculadoraPi {

  // ===== ATRIBUTOS =====

  // Valor de PI usado nos cálculos
  public static final double PI = 3.14159;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Calcula a circunferência a partir do raio
  public static double circunferencia(double raio) {
    return 2.0 * PI * raio;
  }

  // Calcula o volume de uma esfera a partir do raio
  public static double volume(double raio) {
    return 4.0 * PI * raio * raio * raio / 3.0;

  }
}
