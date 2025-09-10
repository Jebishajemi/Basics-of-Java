package training;

public class Automorphic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		int sq=n*n;
		//logic 1
		//boolean ans=String.valueOf(sq).endsWith(String.valueOf(n));
		//logic 2
		int cd=String.valueOf(n).length();
		int ans=sq%(int)Math.pow(10,cd);
		System.out.println(ans==n?"auto":"No");
		

	}

}
