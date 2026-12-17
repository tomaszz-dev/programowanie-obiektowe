public class Car {
    public String brand;
    public String model;
    public int speed;

    public Car(String brand, String model, int speed){
        this.brand = brand;
        this.model = model;
        this.speed = speed;

    }
    public void accelerate(int value){
        speed = speed + value;
        System.out.println("Samochod " + brand + " " + model + " przyspieszył o " + value + " km/h i jedzie " + speed + " km/h");
    }

    public void decelerate(int value){
        speed = speed + value;
        System.out.println("Samochod " + brand + " " + model + " zwolnił o " + value + " km/h i jedzie " + speed + " km/h");
    }
}
