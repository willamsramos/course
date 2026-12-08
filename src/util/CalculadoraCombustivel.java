package util;

// Classe utilitária que calcula o custo de uma viagem com base no consumo do veículo
public class CalculadoraCombustivel {

  // ===== ATRIBUTOS =====

  // Consumo médio do veículo, em km por litro
  public static final double COMBUSTIVEL = 12.0;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Calcula o custo da viagem a partir do preço do litro e da distância
  public static double calcularCusto(double precoLitro, double distancia) {
    double litroNescessarios = distancia / COMBUSTIVEL;
    return litroNescessarios * precoLitro;
  }
}
