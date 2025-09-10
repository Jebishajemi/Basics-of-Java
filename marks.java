package java_application;
import java.util.*;
public class marks {
	public static void main(String[]args) {
		int marks=85;
		if(marks>=90) {
			System.out.println("A");
		}
		else if(marks>=80 && marks<=90) {
			System.out.println("B");
		}
		else if(marks>=70 && marks<=80) {
			System.out.println("C");
		}
		else if(marks>=60 && marks<=70) {
			System.out.println("D");
		}
		else {
			System.out.println("Fail");
		}
	}

}
