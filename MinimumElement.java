package arrays;
import java.util.*;
public class MinimumElement {

	public static void main(String[] args) {
        int[] arr = {10, 5, 20, 3, 15};

        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Minimum element: " + min);
    }


}
