package day15.ineritance;

class Player1{
	String name;
	int age;
	String gender;
	
}
 class Football extends Player1{
	 int goals;
	 int assist;
   
	public Football (String name,int age,String gender,int goals,int assist) {
		this.name=name;
		this.age=age;
		this.gender=gender;
		this.goals=goals;
		this.assist=assist;
		
	}
public int getGoals() {
		return goals;
	}
	public int getAssist() {
		return assist;
	}
	public String getName() {
		return name;
		
	}public int getAge() {
		return age;
		
	}
	}
public class Player {
 public static void main(String[]args) {
	 
 }
}
