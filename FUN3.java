package h;
import java.util.Scanner;
public class FUN3 {
	public static int power(int b,int p) {
		if(p==0) {
			return 1;
		}
		else {
			return b*power(b,p-1);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int b=sc.nextInt();
		int p=sc.nextInt();
		System.out.println(power(b,p));

	}

}
