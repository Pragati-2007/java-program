package DigitExtraction;

public class SumoddDigit {

	public static void main(String[] args) {
		int n=1234;
		int sum=0;
		while(n>0) {
			int digit=n%10;// 1234% 10 digit=4
			sum=sum+digit;//0+4 sum is 4
			n=n/10;
		}
		System.out.println(sum);
	}

}
