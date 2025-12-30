package day15.inheritance.rule;

public class Rule2 {


public static void main(String[]args) {
	Child1 c=new Child1();
	System.out.println(c.a);
	System.out.println(c.b);
	
	System.out.println("---------------------------");
	c.disp();
	
}
} class Parent1{
	int a=10;
	int b=20;
	void disp() {
		System.out.println(a);
		System.out.println(b);
	}
} class Child1 extends Parent1{
	
}
