package arrays;

public class LeastFrequenct {

	public static void main(String[] args) {
		int[] arr = {2, 3, 2, 5, 3, 2, 4};

        int minCount = arr.length + 1;
        int element = 0;

        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count < minCount) {
                minCount = count;
                element = arr[i];
            }
        }

        System.out.println("Least Frequent Element: " + element);
        System.out.println("Frequency: " + minCount);
    }

	}


