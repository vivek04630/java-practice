public class v25 //ArrayExample
{   
    public static void main(String[] args) {
        // Declare and initialize an array
        int[] arr = {10, 20, 30, 40, 50};

        // Traversal: print all elements
        System.out.println("Array elements:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // Access: get element at index 2
        System.out.println("\nElement at index 2: " + arr[2]);

        // Update: change element at index 3
        arr[3] = 99;
        System.out.println("Updated element at index 3: " + arr[3]);

        // Search: find an element
        int key = 30;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element " + key + " found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Element " + key + " not found.");
        }

        // Insertion: add new element at the end (using a new array)
        int newElement = 60;
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        newArr[arr.length] = newElement;

        System.out.println("Array after insertion:");
        for (int num : newArr) {
            System.out.print(num + " ");
        }
    }
}
