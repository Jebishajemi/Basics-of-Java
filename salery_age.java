package h;
import java.util.Scanner;
public class salery_age {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int salary=sc.nextInt();
		int age=sc.nextInt();
		if((salary>=2000)||(age>=25)){
			System.out.println("eligible for loan");
		    int loan=sc.nextInt();
		    if(loan<50000) {
		    	System.out.println("eligible");
		    }
		    else if(loan>50000) {
		    	System.out.println("max loan amount is 50000");
		    }
	}

}
}