package h;
import java.util.Scanner;
public class size {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int diameter=sc.nextInt();
		//formula
		
		double side = Math.sqrt(3)*diameter;
		double length = side*3;
		double breadth = 4*diameter;
		//float format=(0.00);
	
		System.out.printf("side:%.2f%n",(float)side);
		System.out.printf("length:%.2f%n",(float)length);
		System.out.printf("breadth:%.2f",(float)breadth);

	}

}
