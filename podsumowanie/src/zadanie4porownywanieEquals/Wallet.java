package zadanie4porownywanieEquals;

import java.util.ArrayList;

public class Wallet {
    private String ownerName;
    private String ownerSurname;
    private ArrayList<Double> coins;

    public Wallet(String ownerName,String ownerSurname){
        this.ownerName = ownerName;
        this.ownerSurname = ownerSurname;
        this.coins = new ArrayList<>();

    }


}
