//find the most appearing value in an array

public class Array22
{
    public static void main(String[] args)
    {
        int[] arr = { 5, 2, 5, 3, 2, 5, 4, };

       int maxcount = 0;

       int appear = 0;

        for(int i = 0; i < arr.length; i++)
        {
            int count = 0;

            for(int j = 0; j < arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    count++;
                }
            }
            if(count > maxcount)
            {
                maxcount = count;

                appear = arr[i];
                
            }
            
        }
         System.out.println("count = " + maxcount);
        System.out.println("most appearing value = " + appear);
    }
}