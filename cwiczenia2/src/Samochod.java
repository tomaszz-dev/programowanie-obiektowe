public class Samochod {
    public String nazwa;
    public int liczbaDrzwi;
    public static int jazdyWszystkichAut = 0;

    public Samochod(){
        this.nazwa = "NieZnamCie";
        this.liczbaDrzwi = 0;

    }
    public Samochod(String nazwa, int liczbaDrzwi){
        this.nazwa = nazwa;
        this.liczbaDrzwi = liczbaDrzwi;
    }


    public void jedz(){
        System.out.println("Samochod marki " + nazwa + " o liczbie drzwi " + liczbaDrzwi + " jedzie");
        System.out.println("Liczba jazd wszystkich aut: " + ++jazdyWszystkichAut);
    }


    public static int zwrocLiczbeJazd(){
        return jazdyWszystkichAut;
    }

}
