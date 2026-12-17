package zad9;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("Jan", 25);
        Person p2 = new Person("Anna", -5);

        System.out.println(p1); // wynik: Person[imie=Jan, wiek=25]
        System.out.println(p2); // wynik: Person[imie=Anna, wiek=0]
    }
}