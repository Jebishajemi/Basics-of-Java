package h;
import java.util.Scanner;
public class traffic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String color=sc.nextLine();
		if(color.equals("red")) {
			System.out.println("stop");
		}
		else if(color.equals("yellow")){
			System.out.println("ready");
		}
		else if(color.equals("green")) {
			System.out.println("start");
		}
		
	}

}
