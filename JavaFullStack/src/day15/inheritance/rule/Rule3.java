package day15.inheritance.rule;

public class Rule3 {
	public static void  main(String[]args) {
		Child2 c= new Child2();
		
	}
}
 class Parent2{
	 public Parent2() {
		 System.out.println("this is parent constructor");
	 }
 } class Child2 extends Parent2{
	 public Child2() {
		 System.out.println("this is child constructor");
		 
	 }
	
 }
 
 
 
 
 /* public static void  main(String[]args) {
	Child3 c= new Child3();
	
}
}
class Parent3{
public Parent3() {
	 System.out.println("this is parent constructor");
}
} class Child3 extends Parent3{
//if we do not create object of parent then default constructor call automatically
*/