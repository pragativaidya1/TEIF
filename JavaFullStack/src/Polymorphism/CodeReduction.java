package Polymorphism;

public class CodeReduction {
	public static void main(String[]args) {
	

     duty(new JavaTraniner1());
    
     duty( new  AptiTrainer1());
 
     duty( new TestingTrainer1());

}
	static void duty(Trainer1 t){
		t.teach();
	}
	
}
class Trainer1{
 void teach() {
   System.out.println(" trainer has work to teach ... ");

}
}
class JavaTraniner1 extends Trainer1{
  void teach() {
   System.out.println("javatrainer teachs java...");
}
} 

class AptiTrainer1 extends Trainer1{
  void teach() {
    System.out.println("Aptitrainer teachs  apti.");
}
} class TestingTrainer1 extends Trainer1{
  void teach() {
    System.out.println("tester teach testing..");

}
}


