package sample;
import java.util.*;

public class Alaphabet {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 char ch=sc.next().charAt(0);
		 if((ch>='A'&& ch<='z')||(ch>='a'&& ch<='z')) {
			 System.out.println("Alphabet");
		 }else {
			 System.out.println("Not Alphabet");
		 }
	

	}

}
