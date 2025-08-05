package Assignment_1;

class Bike2 {
    void run() {
        System.out.println("Bike is running");
    }
}

class Honda extends Bike2 {
    void run() {
        System.out.println("Honda is running safely");
    }
}

public class Q46 {
    public static void main(String[] args) {
        Bike2 b = new Honda();
        b.run();
    }
}
