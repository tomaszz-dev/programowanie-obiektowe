package zad4;

public class Zera {

    public static int countZeros(int[] tab){
        int zeros = 0;

        for(int i = 0; i<tab.length; i++){
            if (tab[i] == 0){
                zeros+=1;
            }
        }
        return zeros;
    }
    public static void main(String[] args){
        int[] tab = {0, 1, 2, 0, 3, 0, 4, 0};
        System.out.println("ilość zer: " + Zera.countZeros(tab));
    }
}
