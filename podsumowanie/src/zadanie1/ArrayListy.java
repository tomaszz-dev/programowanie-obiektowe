package zadanie1;

import java.util.ArrayList;

public class ArrayListy {

    public static ArrayList<Integer> copyArray(ArrayList<Integer> original) {
        // Zabezpieczenie na wypadek przekazania wartości null
        if (original == null) {
            return null;
        }

        // Tworzymy nową, pustą listę tablicową
        ArrayList<Integer> copy = new ArrayList<>();

        // Ręcznie przepisujemy każdy element z listy oryginalnej do kopii
        for (int element : original) {
            copy.add(element);
        }

        return copy;
    }

    public static void main(String[] args) {
        // Tworzymy oryginalną listę i dodajemy do niej przykładowe liczby
        ArrayList<Integer> oryginalna = new ArrayList<>();
        oryginalna.add(10);
        oryginalna.add(20);
        oryginalna.add(30);

        // Wywołujemy metodę kopiującą
        ArrayList<Integer> skopiowana = copyArray(oryginalna);

        // Weryfikacja: modyfikujemy oryginał, aby upewnić się, że kopia jest niezależna
        oryginalna.add(999);

        System.out.println("Oryginalna lista po zmianie: " + oryginalna);
        System.out.println("Skopiowana lista:            " + skopiowana);
    }
}
