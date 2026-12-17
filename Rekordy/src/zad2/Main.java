package zad2;

public class Main {
    static void main() {
        Address address = new Address("sloneczna,","12A", "10-203", "Holsztin");
        Person person = new Person("Jan", "Kowalski", address);

        System.out.println(person);
    }
}
