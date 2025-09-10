package java_application;
import java.util.Scanner;
public class Grade {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the grade:");
	    char Grade=sc.next().charAt(0);
		if(Grade=='A') {
			System.out.println("Excellant");
		}
		else if(Grade=='B') {
			System.out.println("Good job");
		}	
		else if(Grade=='C') {
			System.out.println("keep the effort");
		}	
		else if(Grade=='D'||Grade=='E') {
			System.out.println("better luck next time");
		}	
		else {
			System.out.println("No comments"); 
		}	
	}
}
