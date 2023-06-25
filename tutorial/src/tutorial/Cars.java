package tutorial;

import java.util.Scanner;

public class Cars {
	
	private String name;
	private int price;
	private int hp;
	private String color;
	private int cubism;
	
	//constractors with first letter capital
	public Cars() {
		name = "";
		price = 0;
		hp = 0;
		color = "";
		cubism = 0;
	}
	
	public void read() {
		Scanner in = new Scanner(System.in);
		
		System.out.println("Enter car name: ");
		name = in.nextLine();
		
		System.out.println("Enter car price: ");
		price = in.nextInt();
		
		System.out.println("Enter car hp: ");
		hp = in.nextInt();
		
		System.out.println("Enter car color: ");
		color = in.nextLine();
		
		System.out.println("Enter car cubism: ");
		cubism = in.nextInt();
	}
	
	public boolean better_than(Cars other) {
		if(price>other.price && hp>other.hp && cubism>other.cubism) {
			return true;
		}else if(price>other.price && cubism>other.cubism) {
			return true;
		}else return false;
	}
	
	public void printBestCar() {
		System.out.println("Car name: " + name);
		System.out.println("Car price" + price);
		System.out.println("Car hp" + hp);
		System.out.println("Car cubism" + cubism);
		System.out.println("Car color" + color);
	}
}
