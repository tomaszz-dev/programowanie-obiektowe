package Building;

public class Main {
    static void main() {
        House newhouse = new House(4,"red",69);
        Building newbuild = new Building(3,"back");

        System.out.println(newhouse.height + " " + newhouse.color + " " + newhouse.numberOfRooms);
        System.out.println(newbuild.height + " " + newbuild.color);
    }
}
