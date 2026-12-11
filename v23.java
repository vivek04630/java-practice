public class v23 {

    public static void main(String[] args) {

        int[] arr = {3, 4, 5, 4, 4, 6};

        int same = 0;

         arr[3] = 7; // update the value;

         
        for (int i = 0; i < arr.length; i++) {

            int repeated = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    repeated++;
                }
            }

            if (repeated > 1) {

                // Check if this repeated number was already printed
                boolean alreadyPrinted = false;

                for (int k = 0; k < i; k++) {

                    if (arr[k] == arr[i]) {
                        alreadyPrinted = true;
                        break;
                    }
                }

             

                if (!alreadyPrinted) {
                    System.out.println("Repeated number = " + arr[i]);
                    System.out.println(arr[i] + " appears = " + repeated + " times");
                    same++;
                }
            }
        }
       
        System.out.println("How many numbers are same = " + same);
    }
}