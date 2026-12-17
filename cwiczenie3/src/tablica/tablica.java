package tablica;

import java.util.ArrayList;
import java.util.Arrays;

public class tablica {
    public static void main(String[] args){

        Integer[] tab = {3,2,1};

        ArrayList<Integer> listint = new ArrayList<>(Arrays.asList(tab));

        for(int i = 1; i<=10; i++){
            listint.add(i);

        }
        for(int j : listint){
            System.out.println(j);
        }

        System.out.println("Pierwsza wynosi " + listint.getFirst());





    }
}
