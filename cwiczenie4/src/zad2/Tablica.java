package zad2;

import org.w3c.dom.ls.LSOutput;

import java.util.Random;

public class Tablica {
    public static void main(String[] args){
        System.out.println("test");

        int[] tablica = new int[20];

        Random random = new Random();

        for(int i = 0; i<20; i++){
            tablica[i] = random.nextInt(100);
        }

        for(int i = 0; i<20; i++){
            System.out.println(tablica[i]);
        }

        double srednia = 0;

        for(int i = 0; i<20; i++){
            srednia+=tablica[i];
        }
        srednia = srednia / 20;

        System.out.println("średnia wynosi " + srednia);

    }
}
