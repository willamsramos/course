package entities;

// Classe que representa uma conta bancária com número, titular e saldo
public class Account {

  // ===== ATRIBUTOS =====

  // Número da conta (não pode ser alterado depois de criado)
  private final int numero;
  // Nome do titular da conta
  private String titular;
  // Saldo atual da conta
  private double saldo;

  // ===== CONSTRUTORES =====

  // Construtor que inicializa número e titular, com saldo zerado
  public Account(int numero, String titular) {
    this.numero = numero;
    this.titular = titular;
  }

  // Construtor que inicializa número, titular e um depósito inicial
  public Account(int numero, String titular, double depositoInicial) {
    this.numero = numero;
    this.titular = titular;
    deposito(depositoInicial);
  }

  // ===== GETTERS E SETTERS =====

  // Getter: retorna o número da conta
  public int getNumero() {
    return numero;
  }

  // Getter: retorna o nome do titular
  public String getTitular() {
    return titular;
  }

  // Setter: define o nome do titular
  public void setTitular(String titular) {
    this.titular = titular;
  }

  // Getter: retorna o saldo da conta
  public double getSaldo() {
    return saldo;
  }

  // ===== MÉTODOS UTILITÁRIOS =====

  // Adiciona uma quantia ao saldo
  public void deposito(double quantia) {
    saldo += quantia;
  }

  // Retira uma quantia do saldo e cobra uma taxa de 5.0
  public void whithdraw(double quantia) {
    saldo -= quantia + 5.0;
  }

  // ===== METODO toString =====

  // Retorna número, titular e saldo formatado
  public String toString() {
    return "Conta "
            + numero
            + ", titular: "
            + titular
            + ", Saldo: R$ "
            + String.format("%.2f", saldo);
  }

}
