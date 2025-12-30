package day15.inheritance.rule;

// Multilevel inheritance
public class Rule5 {
    public static void main(String[] args) {
        Childd cd = new Childd();
        System.out.println(cd.a); // from GrandParent
        System.out.println(cd.d); // from Parent6
    }
}

class GrandParent {
    int a = 30;
}

class Parent6 extends GrandParent {
    int d = 20;
}

class Childd extends Parent6 {
    
}
