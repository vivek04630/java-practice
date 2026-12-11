//count how many numbers are divisible by 3

public class Array19
{
    public static void main(String[] args)
    {
        int[] arr = { 9, 10, 15, 22, 30, 7, 18};

        int count = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 3 == 0)
            {
                count++;
            }
        }
        System.out.println(" divisible by 3 = " + count);
    }
}

//output = 4