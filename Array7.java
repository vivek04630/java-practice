// find the average

public class Array7
{
    public static void main(String[] args)
    {
        int[] arr = { 64, 34, 56, 23, 87, 60};

        int sum = 0;
        
        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];

        }
        int average = sum / arr.length;

        System.out.println(average);
    }
}
// out put is = 54