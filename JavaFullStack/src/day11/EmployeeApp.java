package day11;

class Employee extends Object{
	int emp_id;
	String name;
	int salary;
	 
public Employee(int emp_id,String name,int salary) {
	this.emp_id=emp_id;
	this.name=name;
	this.salary=salary;
	
}

public int getEmp_id() {
	return emp_id;
}

public String getName() {
	return name;
}

public int getSalary() {
	return salary;
}

}
public class EmployeeApp extends Object {

	public static void main(String[] args) {
		
		Employee e= new Employee(101, "pragati", 20000);
		System.out.println("Employee ID: " + e.getEmp_id());
        System.out.println("Name: " + e.getName());
        System.out.println("Salary: " + e.getSalary());
		
		
		
		

	}

}
