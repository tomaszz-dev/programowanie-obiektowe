package zad3;

import java.util.Random;

public class Tab {
    public static void main(String[] args){
        int tablica[] = new int[15];

        Random losowa = new Random();
        for(int i = 0; i<15; i++){
            tablica[i] = losowa.nextInt(100);
        }

        int max = tablica[0];
        int min = tablica[0];

        for(int i = 0; i<15; i++){
            if (tablica[i] > max){
                max = tablica[i];
            }
            if (tablica[i] < min){
                min = tablica[i];
            }
            System.out.println(tablica[i]);
        }
        System.out.println("max = " + max + ", min = " + min);
    }
}
