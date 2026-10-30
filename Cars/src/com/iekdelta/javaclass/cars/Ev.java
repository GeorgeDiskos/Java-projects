package com.iekdelta.javaclass.cars;

public class Ev extends car{
	
	private double kW;
	private double autonomia;
	
	public Ev(String brand, String model, int year, String color, double kW, double autonomia) {
		super(brand, model, year, color);
		this.kW = kW;
		this.autonomia = autonomia;
		// TODO Auto-generated constructor stub
	}

	public double getkW() {
		return kW;
	}

	public void setkW(double kW) {
		this.kW = kW;
	}

	public double getAutonomia() {
		return autonomia;
	}

	public void setAutonomia(double autonomia) {
		this.autonomia = autonomia;
	}
	
	@Override
	public void display() {
		super.display();
		System.out.println(this.kW);
		System.out.println(this.autonomia);
		
	}

	

}
