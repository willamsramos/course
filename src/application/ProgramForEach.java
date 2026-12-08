package application;

// Programa que percorre um vetor de nomes com for tradicional e for-each
public class ProgramForEach {
  static void main() {
    String[] vect = new String[]{"Maria", "Bob", "Alex"};

    // Percorre o vetor pelo índice
    for (int i = 0; i < vect.length; i++) {
      System.out.println(vect[i]);

    }
    System.out.println("-------------------------------------");
    // Para cada nome contido no vetor, imprime o elemento
    for (String obj : vect) {
      System.out.println(obj);
    }
  }
}
