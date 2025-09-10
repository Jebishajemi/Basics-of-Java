package training;

public class contains_even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    int n=2446;
	    System.out.println(haseven(n));
	}
public static boolean haseven(int n) {
	while(n>0) {
		if((n%10)%2 !=0) 
			return false;
			n/=10;
		}
		return true;
	}

}

