public class Mainwallet {
    public static void main() {
        Wallet nowyportfel = new Wallet("Tomasz","Zawacki");
        nowyportfel.addCoin(5);

        System.out.println(nowyportfel.toString());

    }
}
