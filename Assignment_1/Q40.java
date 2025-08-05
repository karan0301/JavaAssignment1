package Assignment_1;

public class Q40 {
    static void greet() {
        System.out.println("Hello from static method!");
    }

    void display() {
        System.out.println("Hello from non-static method!");
    }

    public static void main(String[] args) {
        greet();

        Q40 obj = new Q40();
        obj.display();
    }
}
