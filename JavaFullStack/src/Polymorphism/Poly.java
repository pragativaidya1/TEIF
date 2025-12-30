package Polymorphism;

public class Poly {
	public static void main(String[]args) {
	   /* JavaTraniner a =new JavaTraniner ();
		 a.teach();
		
		 AptiTrainer b = new  AptiTrainer();
		 b.teach();
		 
		 TestingTrainer c = new TestingTrainer();
		 c.teach(); */ // we can create parent reference like this
		
		Trainer t;
		 
		 t = new JavaTraniner();
		 t.teach();
		 t = new  AptiTrainer();
		 t.teach();
		 t = new TestingTrainer();
		 t.teach();
		
	}
} class Trainer{
	void teach() {
		System.out.println(" trainer has work to teach ... ");
		
	}
} class JavaTraniner extends Trainer{
	 void teach() {
		 System.out.println("javatrainer teachs java...");
	 }
} 
 class AptiTrainer extends Trainer{
	 void teach() {
		 System.out.println("Aptitrainer teachs  apti.");
	 }
 } class TestingTrainer extends Trainer{
	  void teach() {
		  System.out.println("tester teach testing..");
		
	  }
 }