package zad6;

import java.util.ArrayList;

public class zad6 {
    public static void main(String[] args){

        ArrayList<Integer> tablica = new ArrayList<>();

        for(int i = 0; i < 10; i++){
            tablica.add(i + 1);
        }

        for(int i = 9; i >= 0; i--){
            System.out.println(tablica.get(i));
        }

    }
}
