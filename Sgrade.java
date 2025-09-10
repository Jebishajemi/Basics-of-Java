package java_application;

import java.util.Scanner;
public class Sgrade {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the grade:");
		char Sgrade = sc.next().charAt(0);
		switch(Sgrade) {
		case 'A':
			System.out.println("excellent");
			break;
        case 'B':
		    System.out.println("good job");
		    break;
        case 'C':
			System.out.println("keep the work");
			break;
        case 'D'|'E':
			System.out.println("better luck next time");
			break;
		}
	}
				
				
                                            
	}


