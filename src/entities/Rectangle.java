package entities;

// Classe que representa um retângulo com largura e altura
public class Rectangle {

  // ===== ATRIBUTOS =====

  // Largura do retângulo
  public double width;
  // Altura do retângulo
  public double height;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Calcula a área (largura × altura)
  public double area() {
    return width * height;
  }

  // Calcula o perímetro
  public double perimeter() {
    return 2.0 * (width + height);
  }

  // Calcula a diagonal
  public double diagonal() {
    return Math.sqrt(width * width + height * height);
  }

  // ===== METODO toString =====

  // Retorna área, perímetro e diagonal formatados
  @Override
  public String toString() {
    return "Area: " + String.format("%.2f", area())
        + "\nPerimeter: " + String.format("%.2f", perimeter())
        + "\nDiagonal: " + String.format("%.2f", diagonal());
  }
}
