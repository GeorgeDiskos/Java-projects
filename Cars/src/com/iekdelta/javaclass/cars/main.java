package com.iekdelta.javaclass.cars;

public class main {

	public main() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Ev evCar1 = new Ev("BMW","asd",2010,"black",1500,2000);
		Combation comCar1 = new Combation("audi","qwe",2015,"green",2000,150,666);
		
		evCar1.display();
		comCar1.display();
	}

}
