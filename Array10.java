//find the first odd number

public class Array10
{
    public static void main(String[] args)
    {
        int[] arr = { 12, 18, 24, 35, 42, 51};
        int first = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 != 0)
            {
                first = arr[i];
                break;
            }
        }
        System.out.println(first);
    }
}