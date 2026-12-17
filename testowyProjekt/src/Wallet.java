import java.util.ArrayList;
import java.util.Objects;

public class Wallet {

    private String ownerName;
    private String ownerSurname;

    private ArrayList<Double> coins = new ArrayList<>();

    public Wallet(String ownerName, String ownerSurname) {
        this.ownerName = ownerName;
        this.ownerSurname = ownerSurname;
    }

    //gettery
    public String getOwnerName() {
        return ownerName;
    }

    public String getOwnerSurname() {
        return ownerSurname;
    }

    //settery


    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setOwnerSurname(String ownerSurname) {
        this.ownerSurname = ownerSurname;
    }



    //metody
    public void addCoin(double coin){
        this.coins.add(coin);
    }

    public void removeCoin(int index){
        this.coins.remove(index);
    }

    public double totalAmount(){
        double suma = 0;
        for (double coin : this.coins){
            suma+=coin;
        }
        return suma;
    }

    @Override
    public String toString() {
        return "Wallet of " + ownerName + " " + ownerSurname + ": Total Amount = " + totalAmount() +", Coins: " + coins + ".";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Wallet wallet = (Wallet) o;
        return Objects.equals(ownerName, wallet.ownerName) && Objects.equals(ownerSurname, wallet.ownerSurname) && Objects.equals(coins, wallet.coins);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ownerName, ownerSurname, coins);
    }


}

