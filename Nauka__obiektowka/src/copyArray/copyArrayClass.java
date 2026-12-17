package copyArray;

import java.util.ArrayList;

public class copyArrayClass {
    public static ArrayList<Integer> copyArray(ArrayList<Integer> list){
        ArrayList<Integer> copy = new ArrayList<>();

        for(int i = 0; i < list.size(); i++){
            copy.add(list.get(i));
        }
        return copy;

    }
}
