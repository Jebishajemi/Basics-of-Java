package training;

public class Duck_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1203;
		String s=String.valueOf(n);
		if(s.charAt(0) !='0' && s.contains("0")) {
			System.out.println("Yes");
		}
		else {
			System.out.println("No");
		}

	}

}
