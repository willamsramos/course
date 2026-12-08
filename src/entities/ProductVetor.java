package entities;

// Classe que representa um produto usado em vetores, com nome e preço
public class ProductVetor {

  // ===== ATRIBUTOS =====

  // Nome do produto
  private String name;
  // Preço do produto
  private double price;

  // ===== CONSTRUTORES =====

  // Construtor que inicializa nome e preço
  public ProductVetor(String name, double price) {
    this.name = name;
    this.price = price;
  }

  // ===== GETTERS E SETTERS =====

  // Getter: retorna o nome do produto
  public String getName() {
    return name;
  }

  // Setter: define o nome do produto
  public void setName(String name) {
    this.name = name;
  }

  // Getter: retorna o preço do produto
  public double getPrice() {
    return price;
  }

  // Setter: define o preço do produto
  public void setPrice(double price) {
    this.price = price;
  }
}
