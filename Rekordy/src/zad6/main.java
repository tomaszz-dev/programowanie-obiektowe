package zad6;

public class main {
    static void main() {
        Car car = new Car("Fiat", "Seicento", 6.0);

        double cost = car.fuelCost(5.0, 50.0);

        System.out.println(car);
        System.out.println("Koszt przejazdu: " + cost + " zł");
    }
}
