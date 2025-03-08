package Grades;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner s1 = new Scanner(System.in);
		
		System.out.print("insert Number of students:");
		int numberOfStudetns = s1.nextInt();
		
		int totalScore  = 0;
		
		for(int i = 1; i<=numberOfStudetns; i++) {
			System.out.print("Give grade for subject no. "+ i +":");
			int grade = s1.	nextInt();
			 totalScore += grade; 
	}
		double averageGrade = (double) totalScore/numberOfStudetns;
		
		System.out.print("The average Grade of the class is: "+ averageGrade +".");

}
}
