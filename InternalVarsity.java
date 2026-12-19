package Loops;

public class InternalVarsity {

	public static void main(String[] args) {
		int rows = 4;
        int cols = 3;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {

                if (i == 1 || i == 4 || j == 1 || j == 3) {
                    System.out.print("3 ");
                }
                else {
                    System.out.print((i - 1) + " ");
                }
            }
            System.out.println();
	}

	}
}