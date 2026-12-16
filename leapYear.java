package sample;
import java.util.*;
public class leapYear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	
		int year=sc.nextInt();
		if (year%4==0) {
			System.out.println(year+"it is leap year");
			
			
		}else {
			System.out.println(year +"it is not a leap year");
		}

	}

}
