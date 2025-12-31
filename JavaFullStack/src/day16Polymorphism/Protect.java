package day16Polymorphism;
 // downcasting with polymorphism
public class Protect {
	 public static void main(String[]args) {
		System.out.println( " ");
		
	     Security(new Army());
	    
	     Security( new  Navy());
	 
	     Security( new Airforce());

	}
		static void Security(SecurityForce t){
			t.job();
			t.protect();
			
		}
			 
	 }
	 class SecurityForce{
		void job() {
			System.out.println("this is my job...");
		}
		 void protect() {
			 System.out.println("to provide security and protect Nation..");
		 }
	}    
	 class Army extends SecurityForce{
		 void useTank() {
			 System.out.println(" Army uses Tank to protect...");
			 
		 } void protect() {
			 System.out.println(" Army protect land...");
		 }
	 } 
	  class Navy extends SecurityForce{
		   void useShip() {
			   System.out.println(" Navy uses distroyers to protect...");
		   }
		   void protect() {
			   System.out.println(" Navy protect water...");
		   }
	  }
	    class Airforce extends SecurityForce{
	    	void fighterJet() {
	    		System.out.println(" AirForce uses Fighterjet to protect...");
	    	} 
	  	void protect() {    	
	  		System.out.println(" AirForce protect air..");  
	  		}
	    }


