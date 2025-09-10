package h;
import java.util.Scanner;
public class FOR2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
       // for(int i=5;i<=n;i++) {
        //	System.out.println(i);
       // }
        for(int i=1;i<=n;i++) {
        	//if(i%2==0) {
        	if(i%2!=0) {
        		count=count+1;
        		System.out.println(i);
        	 
        	}
       
        }
        System.out.println("count:"+count);
	}
}
	


