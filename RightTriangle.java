package Loops;

public class RightTriangle {

	public static void main(String[] args) {
		 int n = 4;
	        int num = 1;

	        int[][] arr = new int[n][];

	        for (int i = n - 1; i >= 0; i--) {
	            arr[i] = new int[n - i];

	            for (int j = 0; j < arr[i].length; j++) {
	                arr[i][j] = num++;
	            }
	        }

	        for (int i = 0; i < n; i++) {

	            if (i % 2 == 0) {
	                for (int j = arr[i].length - 1; j >= 0; j--) {
	                    System.out.print(arr[i][j] + " ");
	                }
	            } else {
	                for (int j = 0; j < arr[i].length; j++) {
	                    System.out.print(arr[i][j] + " ");
	                }
	            }

	            System.out.println();
	        }
	}

}
