package zad6;

public record Car(String Brand, String model, double fuelConsumptionPer100km) {
    public double fuelCost(double fuelPrice, double distance){
        //fuelConsumptionPer100km // 6 litor
        //kozt 5 zł i dystans 50km

        double kosztZaKm = (this.fuelConsumptionPer100km/100) * fuelPrice;
        double Kosztdystansu = kosztZaKm * distance;

        return Kosztdystansu;
    }
}
