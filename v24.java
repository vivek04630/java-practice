public class v24
{
    public static void main(String[] args)
    {
        int[] arr = { 3, 4, 1, 5, 2, 8};

        int smallest = arr[0];
        int SecondSmallest = arr[1];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] < smallest)
            {
                SecondSmallest = smallest;
                smallest = arr[i];
            }

            else if(arr[i] < SecondSmallest && arr[i] != smallest)
            {
                SecondSmallest = arr[i];
            }

            
        }

        System.out.println("Second Samllest = " + SecondSmallest);
    }
}