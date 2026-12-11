public class Array18
{
    public static void main(String[] args)
    {
        int[] arr = { 25, 18, 12, 8, 20, 5};

        
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < 10)
            {
              System.out.println(arr[i]);
              break;
            }
        }
    }
}