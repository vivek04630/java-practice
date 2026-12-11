//count number greater than 20

public class Array8
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 25, 15, 30, 8, 40};

        int count = 0;


        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > 20)
            {
                count++;
            }
        }
        System.out.println(" count = " + count);
    }
}