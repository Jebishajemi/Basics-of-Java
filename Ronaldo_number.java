package training;

public class Ronaldo_number {

	
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			int n=354;
			int digits=String.valueOf(n).length();
			int ld=n%10;
			int fd=n/(int)Math.pow(10,digits-1);
			System.out.println(fd+ld==7 ? "Yes":"No");
		}
	}


