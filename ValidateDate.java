package sample;
import java.util.*;
public class ValidateDate {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        String date = sc.next();

	        String[] d = date.split("/");

	        int day = Integer.parseInt(d[0]);
	        int month = Integer.parseInt(d[1]);
	        int year = Integer.parseInt(d[2]);

	        if (month >= 1 && month <= 12 &&
	            day >= 1 && day <= 31 &&
	            year > 0) {
	            System.out.println("Valid Date");
	        } else {
	            System.out.println("Invalid Date");
	        }
	}

}
