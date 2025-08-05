package Assignment_1;

class Parent {
    void message() {
        System.out.println("This is parent method");
    }
}

class Child extends Parent {
    void message() {
        super.message();
        System.out.println("This is child method");
    }
}

public class Q43 {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.message();
    }
}
