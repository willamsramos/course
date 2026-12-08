package entities;

// Classe que representa um aluno com nome e três notas
public class Student {

  // ===== ATRIBUTOS =====

  // Nome do aluno
  public String name;
  // Primeira nota
  public double n1;
  // Segunda nota
  public double n2;
  // Terceira nota
  public double n3;

  // ===== MÉTODOS UTILITÁRIOS =====

  // Soma as três notas e retorna a nota final
  public double finalGrade() {
    return n1 + n2 + n3;
  }

  // Retorna quantos pontos faltam para atingir 60; zero se o aluno já passou
  public double missingPoints() {
    if (finalGrade() < 60.0) {
      return 60.0 - finalGrade();
    } else {
      return 0.0;
    }
  }

}
