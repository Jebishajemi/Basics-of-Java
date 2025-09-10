package training;

public class Pronic_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=20;
		for(int i=1;i<n;i++) {
			if(i*(i+1)==n) {
				System.out.println("Pronic number");
				return;
			}
			else {
				System.out.println("Not Pronic number");
			}
		}

	}

}
