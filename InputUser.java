package arrays;
import java.util.*;
public class InputUser {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter 5 elements:");
		for(int i=0; i<a.length; i++) {
			a[i]=sc.nextInt();
			System.out.println(a[i]);
		}

	}

}
