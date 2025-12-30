package day15.ineritance;

public class ConstructorBehave {
    public static void main(String[] args) {
        Beta b = new Beta(30, 40);
        System.out.println(b.a + " " + b.c);
    }
}

class Parent {
    int a;
    int c;

    public Parent(int a, int c) {
        this.a = a;
        this.c = c;
    }
}

class Beta extends Parent {

    // Default constructor
    public Beta() {
        super(10, 20); // calling Parent constructor
        a = 30;
        c = 40;
    }

    // Parameterized constructor
    public Beta(int a, int c) {
        super(a, c); // pass values to Parent constructor
    }
}
