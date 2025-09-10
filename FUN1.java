package h;
import java.util.Scanner;
public class FUN1 {
   public static int add(int x,int y) {
	   return(x+y);
   }
   public static void main(String[] args) {
		// TODO Auto-generated method stub
	   Scanner sc=new Scanner(System.in);
	   int x=sc.nextInt();
	   int y=sc.nextInt();
	   int res=add(x,y);
	   System.out.println(res);
	   

	}

}
