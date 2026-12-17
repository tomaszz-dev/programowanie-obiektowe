package zad2;

public class Main {
    public static void main(String[] args) {
        // 1. Tworzymy nowy obiekt Ebook (Title, Author, TypPliku)
        Ebook mojEbook = new Ebook("Pan Tadeusz", "Nieznany", 1);

        // 2. Wypisujemy początkowe dane na ekranie (używamy getterów z klasy Book)
        System.out.println("Przed zmianą:");
        System.out.println("Tytuł: " + mojEbook.getTitle());
        System.out.println("Autor: " + mojEbook.getAuthor());

        System.out.println("\n--- Wywołujemy metodę uzycie() ---\n");

        // 3. Włączamy Twoją metodę modyfikującą pola
        mojEbook.uzycie();

        // 4. Sprawdzamy dane po zmianie
        System.out.println("Po zmianie:");
        System.out.println("Tytuł: " + mojEbook.getTitle());
        System.out.println("Autor: " + mojEbook.getAuthor());
    }
}
