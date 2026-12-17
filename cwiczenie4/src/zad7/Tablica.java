package zad7;

import java.util.ArrayList;
import java.util.Random;

public class Tablica {
    public static void main(String[] args){

        ArrayList<Integer> tablica = new ArrayList<>();
        Random losowa = new Random();

        double suma = 0;
        for (int i = 0; i < 10; i++) {
            tablica.add(losowa.nextInt(100) + 1);

        }
        for(int i = 0; i < 10; i++){
            suma += tablica.get(i);
            System.out.println(tablica.get(i));
        }

        System.out.println(suma);


    }
}
