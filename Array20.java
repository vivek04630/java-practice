//find the most appear in the array value

public class Array20
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 2, 3, 4, 3, 5, 3, 2, 3, 2};

        int appear = 0;

        int maxcount = 0;       
         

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
        System.out.println( " most appear = " + appear + " count = " + maxcount);
    }
}