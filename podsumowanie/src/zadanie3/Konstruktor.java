package zadanie3;

public class Konstruktor {
    private int x;
    private int y;
    private int z;

    public Konstruktor(int x, int y, int z) {
        setX(x);
        setY(y);
        setZ(z);
    }

    public void setX(int x) {
        if (x < -100) {
            this.x = -100;
        } else if (x > 100) {
            this.x = 100;
        } else {
            this.x = x;
        }
    }

    public void setY(int y) {
        if (y < -100) {
            this.y = -100;
        } else if (y > 100) {
            this.y = 100;
        } else {
            this.y = y;
        }
    }

    public void setZ(int z) {
        if (z < -100) {
            this.z = -100;
        } else if (z > 100) {
            this.z = 100;
        } else {
            this.z = z;
        }
    }

    @Override
    public String toString() {
        return "Konstruktor{" +
                "x=" + x +
                ", y=" + y +
                ", z=" + z +
                '}';
    }

    public static void main(String[] args) {
        Konstruktor p = new Konstruktor(-150, 260, 40);
        System.out.println(p);
    }
}

// KOLO= klawasa zawiera metody konstruktory settery gettery może dziedziczenie, porownywanie obiektow rowniez