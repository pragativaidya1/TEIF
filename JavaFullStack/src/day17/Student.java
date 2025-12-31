package day17;

	public class Student {
		public static void main(String[] args) {
			Student1 s1 = new Student1();
			Bike b=new Bike("Bullet",100000,"Black");
			
			s1.hasA(b);
			System.out.println("===============");
			System.out.println(s1.h.getJob() );
			System.out.println(s1.h.getWeight());
			
		}
		
	}

	class Student1{
		Heart h=new Heart("Pumping", 69);
		void hasA(Bike b){
			System.out.println(b.getBrand());
			System.out.println(b.getPrice());
			System.out.println(b.getColor());
		}
	}

	class Heart{
		String job;
		double weight;
		public Heart(String job, double weight) {
			super();
			this.job = job;
			this.weight = weight;
		}
		public String getJob() {
			return job;
		}
		public void setJob(String job) {
			this.job = job;
		}
		public double getWeight() {
			return weight;
		}
		public void setWeight(double weight) {
			this.weight = weight;
		}
		
	}

	class Bike{
		String brand;
		int price;
		String color;
		public Bike(String brand, int price, String color) {
			super();
			this.brand = brand;
			this.price = price;
			this.color = color;
		}
		public String getBrand() {
			return brand;
		}
		public void setBrand(String brand) {
			this.brand = brand;
		}
		public int getPrice() {
			return price;
		}
		public void setPrice(int price) {
			this.price = price;
		}
		public String getColor() {
			return color;
		}
		public void setColor(String color) {
			this.color = color;
		}
	}
	