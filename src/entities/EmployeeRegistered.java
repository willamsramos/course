package entities;

// Classe que representa um funcionário cadastrado, com id, nome e salário
public class EmployeeRegistered {

  // ===== ATRIBUTOS =====

  // Identificador do funcionário
  private Integer id;
  // Nome do funcionário
  private String name;
  // Salário atual
  private Double salary;

  // ===== CONSTRUTORES =====

  // Construtor vazio
  public EmployeeRegistered() {
  }

  // Construtor que inicializa id, nome e salário
  public EmployeeRegistered(Integer id, String name, Double salary) {
    this.id = id;
    this.name = name;
    this.salary = salary;
  }

  // ===== GETTERS E SETTERS =====

  // Getter: retorna o id do funcionário
  public Integer getId() {
    return id;
  }

  // Setter: define o id do funcionário
  public void setId(Integer id) {
    this.id = id;
  }

  // Getter: retorna o nome do funcionário
  public String getName() {
    return name;
  }

  // Setter: define o nome do funcionário
  public void setName(String name) {
    this.name = name;
  }

  // Getter: retorna o salário do funcionário
  public Double getSalary() {
    return salary;
  }

  // Setter: define o salário do funcionário
  public void setSalary(Double salary) {
    this.salary = salary;
  }

  // ===== MÉTODOS UTILITÁRIOS =====

  // Aumenta o salário de acordo com a porcentagem informada
  public void increaseSalary(double percentage) {
    salary += salary * percentage / 100.0;
  }

  // ===== METODO toString =====

  // Retorna id, nome e salário formatado
  @Override
  public String toString() {
    return id + ", " + name + ", " + String.format("%.2f", salary);
  }
}
