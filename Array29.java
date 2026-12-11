//find the pair of numbers whose sum is closest 50

public class Array29 {

    public static void main(String[] args) {

        int[] arr = {10, 18, 22, 35, 40, 5};

        int minDiff = Integer.MAX_VALUE;
        int sum = 0;
        int num1 = 0;
        int num2 = 0;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                sum = arr[i] + arr[j];

                int diff = Math.abs(sum - 50);

                if (diff < minDiff) {
                    minDiff = diff;
                    num1 = arr[i];
                    num2 = arr[j];
                }
            }
        }

        System.out.println("Pair: " + num1 + " and " + num2);
        System.out.println("Sum: " + (num1 + num2));
    }
}