package training;

public class Neon_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=9;
		int sq=n*n;
		int sum=0;
		while(sq>0){
			int rem=sq%10;
			sum+=rem;
			sq/=10;
			
		}
		System.out.println(sum==n ? "Yes":"No");
		

	}

}
