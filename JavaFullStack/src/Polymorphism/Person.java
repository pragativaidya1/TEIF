package Polymorphism;
 // day 16

public class Person {
	public static void main(String[]args) {
		 Tendulkar t = new ArjunTendulkar();
		 t.job();
		 t.profession();
		// t.smoke(); we cannot define this method because it not define inside parent  class method and this is not override
		 ((ArjunTendulkar)t).smoke(); //we can call this method using downcasting
	}
      
}
  class Tendulkar{
	  void job() {
		  System.out.println("play cricket");
	  }
	  void profession() {
		  System.out.println("he is a batsman");
	  }
  } class ArjunTendulkar extends Tendulkar{
	   void job() {
		   System.out.println(" play cricket");
	   }
	   void profession() {
		   System.out.println(" he is baller");
		   
	   }
	   void smoke() {
		   System.out.println(" he smoke sometime");
	   }
  }    
