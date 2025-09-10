package training;

public class ATM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int n=0000;
       String s=String.valueOf(n);
       int fh=0,sh=0;
       for(int i=0;i<s.length();i++) {
    	   if(i<s.length()/2) {
    		   fh+=Character.getNumericValue(s.charAt(i));
    	   }
    	   else {
    		   sh+=Character.getNumericValue(s.charAt(i));
    	   }
    	   System.out.println(fh==sh ? "Valid":"Invalid");
       }
       
     
       

	}

}
