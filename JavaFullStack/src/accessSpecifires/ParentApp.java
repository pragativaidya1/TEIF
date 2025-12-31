package accessSpecifires;

  public class ParentApp {
	
		public static void main(String[]args) {
			Child c = new Child();
			c.disp();
		}
	}
	 class Parent{
		//public
		 void disp() {
			 System.out.println("this is parent method");
		 }
	 }  class Child extends Parent{
		 public void disp(){
			 
		//rule 1  // protected void disp() {
		  // if we write here int then  return type is incompatible with this method 
	//rule 2	  // int disp() {
			 
			  System.out.println("this is child method");
		  }
	 }



 