package h;

public class REC {
	public static long fib(int n) {
		if(n==0) {
			return 0;
		}
		if(n==1) {
			return 1;
		}
		return fib(n-1)+fib(n-2);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int a=50;
        long st=System.currentTimeMillis();
        System.out.println(fib(a));
        long et=System.currentTimeMillis();
        System.out.println("Extime"+(et+st));
	}

}
