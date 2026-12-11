public class Array16
{
    public static void main(String[] args)
    {
        int[] arr = { 15, 8, 25, 3, 12, 20};

        int smallest = arr[0];

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < smallest && arr[i] > 0)
            {
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }
}