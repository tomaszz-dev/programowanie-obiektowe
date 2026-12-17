package zadanie2;

import java.util.ArrayList;

public class ArrayListy2 {

    public static ArrayList<Integer> copyArrayWithIndex(ArrayList<Integer> source, int startIndex, int endIndex) {


        ArrayList<Integer> result = new ArrayList<>();

        for (int i = startIndex; i <= endIndex; i++) {
            result.add(source.get(i));
        }

        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> originalList = new ArrayList<>();
        for(int i = 1; i <= 5; i++){ // [1,2,3,4,5]
            originalList.add(i);
        }

        int start = 1;
        int end = 3;

        ArrayList<Integer> copiedList = copyArrayWithIndex(originalList, start, end);

        System.out.println("Oryginalna lista: " + originalList);
        System.out.println("Skopiowana lista: " + copiedList);
    }
}
