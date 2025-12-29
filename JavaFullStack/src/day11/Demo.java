package day11;

import java.util.Objects;

class Test{
	private int age;
	private String name;
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @param age
	 * @param name
	 */
	public Test(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Test other = (Test) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
	
}
public class Demo {
	public static void main(String[] args) {
		System.out.println("Hello Pragati..!!");
		System.out.println("Now say my name: Ayush");
	}
}
