 package java_application;

public class fibonacci {

	public static void main(String[] args) {
		int n=10;
		int first=0;
		int second=1;
		int fib=0;
		System.out.print("The fibonacci series:" +first+ " " +second);
		for(int i=1;i<n-1;i++) {
			fib=first+second;
			first=second;
			second=fib;
			System.out.print(" " +fib);
		}
	}
}
			