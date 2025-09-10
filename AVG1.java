package java_application;
import java.util.Scanner;
public class AVG1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int s1=sc.nextInt();
		int s2=sc.nextInt();
		int s3=sc.nextInt();
		int s4=sc.nextInt();
		int s5=sc.nextInt();
		int total_marks	=s1+s2+s3+s4+s5;
		int avg=total_marks/5;
			{
				if(avg<35) {
					System.out.println("additional class is required");
				}
				else {
					System.out.println("you are good to go");
				}
			}

	}
    
}
