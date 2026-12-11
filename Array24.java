//find the mutiple most appear value  in the array

public class Array24 {

    public static void main(String[] args) {

        int[] arr = {5, 2, 5, 3, 2, 5, 4, 2};

        int maxcount = 0;

        // Find maximum count
        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > maxcount) {
                maxcount = count;
            }
        }

        System.out.println("Maximum count = " + maxcount);

        // Print all values having maximum count
        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (count == maxcount && !alreadyPrinted) {
                System.out.println("Most appearing value = " + arr[i]);
            }
        }
    }
}