package day17has_a;

public class ParentApp {

	public static void main(String[] args) {
		Child c = new Child();
		c.disp();

	}

} class Parent{
	int x=10;
	void disp() {
		System.out.println("this is parent method");
	}
}
 class Child extends Parent{
	 int  x = 20;
	 void disp() {
		 super.disp();
		 System.out.println("this is child method");
	 }
 }