package movie;

import demo.Person;

import java.util.Objects;

public class MovieRating {
    public String movieTitle;
    public String directorName;
    public int ratings[];

    public MovieRating(String brand, String model, int yearOfProduction){

        if(brand.isEmpty() || brand == ""){
            this.brand = "";
        }
        else{
            this.brand = brand;
        }

        if(model.isEmpty() || model == ""){
            this.model = model;
        }
        else{
            this.model = model;
        }

        if(yearOfProduction > 2026){
            this.yearOfProduction = 2026;
        }
        else{
            this.yearOfProduction = yearOfProduction;
        }
    }

    @Override
    public String toString() {
        return "Vehicle: " +
                "" + brand +
                " " + model +
                ", Year: " + yearOfProduction;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return yearOfProduction == vehicle.yearOfProduction && Objects.equals(brand, vehicle.brand) && Objects.equals(model, vehicle.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, yearOfProduction);
    }

    public static void main(String[] args){
        Vehicle samochod1 = new Vehicle("opel", "astra", 1999);
        Vehicle samochod2 = new Vehicle("opel", "astra", 1999);

        System.out.println(samochod1);

        System.out.println(samochod1.equals(samochod2));

    }
}
