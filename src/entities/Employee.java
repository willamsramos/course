package entities;

// Classe que representa um funcionário com nome, salário bruto e imposto
public class Employee {

  // ===== ATRIBUTOS =====

  // Nome do funcionário
  public String name;
  // Salário bruto
  public double grossSalary;
  // Imposto descontado do salário
  public double tax;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Calcula o salário líquido (bruto − imposto)
  public double netSalary() {
    return grossSalary - tax;
  }

  // Aumenta o salário bruto de acordo com a porcentagem informada
  public void increaseSalary(double percentage) {
    grossSalary += grossSalary * percentage / 100.0;
  }

  // ===== METODO toString =====

  // Retorna o nome e o salário líquido formatado
  public String toString() {
    return name + ", $ " + String.format("%.2f", netSalary());
  }
}
