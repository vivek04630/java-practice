//find the pair of numbers with the largest sum

public class Array27
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 25, 15, 40, 5};

        int largest = arr[0];

        int secondlargest = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > largest)
            {
                secondlargest = largest;
                largest = arr[i];

                
            }
        }
        int largestsum = largest + secondlargest;
        System.out.println(largestsum);
    }
   
}