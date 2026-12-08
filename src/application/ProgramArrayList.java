package application;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Programa que demonstra inserção, remoção, busca e filtro em uma lista
public class ProgramArrayList {
  static void main() {
    List<String> list = new ArrayList<String>();

    // Adiciona nomes; "Marcos" entra na posição 2
    list.add("Maria");
    list.add("Alex");
    list.add("Bob");
    list.add("Ana");
    list.add(2, "Marcos");

    System.out.println(list.size());

    for (String nomes : list) {
      System.out.println(nomes);
    }
    System.out.println("------------------------------");
    // Remove os nomes que começam com M
    list.removeIf(nomes -> nomes.charAt(0) == 'M');
    for (String nomes : list) {
      System.out.println(nomes);
    }
    System.out.println("------------------------------");
    // indexOf devolve a posição, ou -1 se o nome não existir
    System.out.println("Index do Bob: " + list.indexOf("Bob"));
    System.out.println("Index do Marco: " + list.indexOf("Marco"));
    System.out.println("------------------------------");
    // Filtra os nomes que começam com A
    List<String> resultado = list.stream().filter(nomes -> nomes.charAt(0) == 'A').toList();
    for (String nomes : resultado) {
      System.out.println(nomes);
    }
    System.out.println("------------------------------");
    // Pega o primeiro nome que começa com A, ou null se não houver
    String nome = list.stream().filter(nomes -> nomes.charAt(0) == 'A').findFirst().orElse(null);
    System.out.println(nome);
  }
}
