package com.iekdelta.javaclass.cars;

public class Combation extends car{
	private int hp;
	private int power;
	private int emissions;
	
	public Combation(String brand, String model, int year, String color, int hp, int power, int emissions) {
		super(brand, model, year, color);
		this.hp = hp;
		this.power = power;
		this.emissions = emissions;
	}

	public int getHp() {
		return hp;
	}

	public void setHp(int hp) {
		this.hp = hp;
	}

	public int getPower() {
		return power;
	}

	public void setPower(int power) {
		this.power = power;
	}

	public int getEmissions() {
		return emissions;
	}

	public void setEmissions(int emissions) {
		this.emissions = emissions;
	}
	
	@Override
	public void display() {
		super.display();
		System.out.println(this.hp);
		System.out.println(this.power);
		System.out.println(this.emissions);
	}

	

}
