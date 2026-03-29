class Hillstations {
    void famousfood() {
        System.out.println("Different hill stations have different foods.");
    }

    void famousfor() {
        System.out.println("Hill stations are famous for scenic beauty.");
    }
}

class Manali extends Hillstations {
    void famousfood() {
        System.out.println("Manali is famous for Siddu.");
    }

    void famousfor() {
        System.out.println("Manali is famous for snow and adventure sports.");
    }
}

class Mussoorie extends Hillstations {
    void famousfood() {
        System.out.println("Mussoorie is famous for Momos.");
    }

    void famousfor() {
        System.out.println("Mussoorie is famous for its hills and waterfalls.");
    }
}

class Gulmarg extends Hillstations {
    void famousfood() {
        System.out.println("Gulmarg is famous for Kashmiri dishes.");
    }

    void famousfor() {
        System.out.println("Gulmarg is famous for skiing.");
    }
}

public class TestHillstations {
    public static void main(String[] args) {
        Hillstations h;

        h = new Manali();
        h.famousfood();
        h.famousfor();

        h = new Mussoorie();
        h.famousfood();
        h.famousfor();

        h = new Gulmarg();
        h.famousfood();
        h.famousfor();
    }
}