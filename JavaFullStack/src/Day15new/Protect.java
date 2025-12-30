package Day15new;

public class Protect {
 public static void main(String[]args) {
	 Army a = new Army();
	 System.out.println("<<<<<<<<<<<<<<Army>>>>>>>>>>>>");
		a.job();
		a.useTank();
		a.protect();
		System.out.println();
		
		Navy b = new Navy();
		System.out.println("<<<<<<<<<<<<Navy>>>>>>>>>>>");
		b.job();
		b.useShip();
		b.protect();
		System.out.println();
		
		Airforce c = new Airforce();
		System.out.println("<<<<<<<<<<AirForce>>>>>>>>>");
		c.job();
		c.fighterJet();
		c.protect();
	 
	 
 }
} class SecurityForce{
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
		 System.out.println("protect land...");
	 }
 } 
  class Navy extends SecurityForce{
	   void useShip() {
		   System.out.println(" Navy uses distroyers to protect...");
	   }
	   void protect() {
		   System.out.println("protect water...");
	   }
  }
    class Airforce extends SecurityForce{
    	void fighterJet() {
    		System.out.println(" AirForce uses Fighterjet to protect...");
    	} 
  	void protect() {    	
  		System.out.println("protect air..");    	}
    }