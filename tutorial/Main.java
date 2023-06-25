package tutorial;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
	
		Scanner in = new Scanner(System.in);
		
		Cars bestCar = new Cars();
		
		boolean flag = true;
		
		while(flag) {
			Cars currentCar = new Cars();
			
			currentCar.read();
			
			if(currentCar.better_than(bestCar)) {
				bestCar = currentCar;
			}
		
		System.out.println("Continue?(1=YES,2=NO)");
		int answer = in.nextInt();
		
		if(answer != 1) {
			flag = false;
			in.nextLine();
			
			
		}
		System.out.println("The best acr is: ");
		bestCar.printBestCar();
		}

	}

}
