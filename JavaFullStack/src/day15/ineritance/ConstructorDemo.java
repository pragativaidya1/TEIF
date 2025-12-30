package day15.ineritance;

public class ConstructorDemo {
	public static void main(String[] args) {
    Child c1 = new Child(100,99);
    System.out.println(c1.a + " " + c1.b);

  /*  Child c2 = new Child(10, 20);
    System.out.println(c2.a + " " + c2.b); */
}
}
	
class Parrent {
    int a;
    int b;

    // Zero-parameter constructor
    public Parrent() {
        this(99, 99);
        System.out.println("Zero parameterized Parent");
    }

    // Parameterized constructor
    public Parrent(int a, int b) {
        this.a = a;
        this.b = b;
        System.out.println("2 parameterized Parent");
    }
}

class Child extends Parrent {

    // Zero-parameter constructor
    public Child() {
       // super();
        a = 30;
        b = 40;
        System.out.println("Zero parameterized Child");
    }

    // Parameterized constructor
    public Child(int a, int b) {
        this();
        this.a=a;
        this.b=b;
        System.out.println("2 parameterized Child");
    }
}

