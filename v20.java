public class v20
{
    public static void main(String[] args)
    {
        int[] arr = { 4, 2, 9, 15, 7};

        int max = arr[0];

        

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }

           
        }
         System.out.println("max number = " + max );
    }
    
}