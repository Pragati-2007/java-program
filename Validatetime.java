package sample;
import java.util.*;
public class Validatetime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        String time = sc.next();

        String[] t = time.split(":");

        int h = Integer.parseInt(t[0]);
        int m = Integer.parseInt(t[1]);

        if (h >= 0 && h <= 23 && m >= 0 && m <= 59) {
            System.out.println("Valid Time");
        } else {
            System.out.println("Invalid Time");

        }
	}

}
