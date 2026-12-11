public class Array1
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 12, 13, 17, 4, 25 };
        int count = 0;
        int count1 = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                count++;
                System.out.println(arr[i] + " = even" );
            }
            else
            {
                count1++;
            System.out.println(arr[i] + " = odd ");
            }

        }
        System.out.println("even = " + count);
        System.out.println("odd = " + count1);
        
    }
}