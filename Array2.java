public class Array2
{
    public static void main(String[] args)
    {
        int[] arr = { 45, 26, 17, 87, 90};
        int sum = 0;

        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];
           
        }
        System.out.println(sum);
    }
}