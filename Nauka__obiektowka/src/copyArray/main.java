package copyArray;

import java.util.ArrayList;

public class main {
    static void main() {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(1);
        lista.add(2);
        lista.add(3);

        ArrayList<Integer> copied = copyArrayClass.copyArray(lista);


        System.out.println(lista);
        System.out.println(copied);
    }
}
