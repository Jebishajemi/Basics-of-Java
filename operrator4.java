package h;
import java.util.Scanner;
public class operrator4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int mark1=sc.nextInt();
		int mark2=sc.nextInt();
		int mark3=sc.nextInt();
		int n=sc.nextInt();
		int totalMarks=mark1+mark2+mark3;
		int avg=totalMarks/n; 
		System.out.println("totalMarks:"+totalMarks);
		System.out.printf("avg : %.2f", (float)avg);
		
	}

}
