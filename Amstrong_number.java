package training;

public class Amstrong_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1634;
		int og=n;
		int countofdigits=String.valueOf(n).length();
		int sum=0;
		while(n>0) {
			int rem=n%10;
			sum+=Math.pow(rem, countofdigits);
			n/=10;
		}
System.out.println(og==sum ? "arm":"not");
	}
}
