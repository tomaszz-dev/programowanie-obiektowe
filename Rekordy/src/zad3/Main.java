package zad3;

public record Main() {
    static void main() {
        PointC pc = new PointC(1,2);
        PointR fromClass = pc.toRecord();


        PointR pr = new PointR(43,21);
        PointC fromRecord = pr.toClass();

        System.out.println("Klasa -> Rekord: " + pc + " -> " + fromClass);
        System.out.println("Rekord -> Klasa: " + pr + " -> " + fromRecord);
    }


}
