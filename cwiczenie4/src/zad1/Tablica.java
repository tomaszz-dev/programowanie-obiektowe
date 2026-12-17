package zad1;

public class Tablica {
    public static void main(String[] args){

        int[] tablica = new int[10];

        for(int i = 0; i<10; i++){
            tablica[i] = i+1;
        }
        for(int i = 9; i>=0; i--){
            System.out.println(tablica[i]);
        }

    }
}
