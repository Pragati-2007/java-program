package DigitExtraction;

public class ReverseNumber {

	public static void main(String[] args) {
		int n=1234;
		int rev=0;
		while(n>0) {
			int digit=n%10;//1234%10 digit 4
			rev=rev*10+digit; //0*10+4
			n=n/10;
	    }
		System.out.println(rev);
	}

}
