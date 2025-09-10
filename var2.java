package h;
import java.util.Scanner;
public class var2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		//int a=sc.nextInt();
		//int b=sc.nextInt();
		//int c=sc.nextInt();
		//int d=a*b*c;
		//int e=a+b+c;
		//System.out.println(d/e);
		
		
		String name=sc.nextLine();
		float score=sc.nextFloat();
		sc.nextLine();
		String department=sc.nextLine();
		
		System.out.println(name);
		System.out.println(score/10+"/10l");
		System.out.println(department);

	}

}
