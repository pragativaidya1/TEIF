package day17has_a;

public class StudentApp {
    public static void main(String[] args) {

        Student1 s1 = new Student1();

        Bike b = new Bike("Bullet", 100000, "Black");
        s1.hasA(b);

        System.out.println("===============");
        System.out.println(s1.getHeart().getJob());
        System.out.println(s1.getHeart().getWeight());

        Book k = new Book("Novel", 500);
        s1.hasA(k);
    }
}

class Student1 {

    Heart h = new Heart("Pumping", 69);
     Brain r = new Brain("Sensing", 55);

   
    public Heart getHeart() {
        return h;
    }

    public void setHeart(Heart h) {
        this.h = h;
    }

    public Brain getBrain() {
        return r;
    }

    public void setBrain(Brain r) {
        this.r = r;
    }

    void hasA(Bike b) {
        System.out.println("Bike Details:");
        System.out.println(b.getBrand());
        System.out.println(b.getPrice());
        System.out.println(b.getColor());
    }

    void hasA(Book k) {
        System.out.println("Book Details:");
        System.out.println(k.getType());
        System.out.println(k.getPrice());
    }
}

class Heart {
     String job;
    double weight;

    public Heart(String job, double weight) {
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

class Brain {
     String sense;
     double weight;

    public Brain(String sense, double weight) {
        this.sense = sense;
        this.weight = weight;
    }

    public String getSense() {
        return sense;
    }

    public void setSense(String sense) {
        this.sense = sense;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}

class Book {
     String type;
     double price;

    public Book(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

class Bike {
     String brand;
     int price;
     String color;

    public Bike(String brand, int price, String color) {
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
