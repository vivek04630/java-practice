//Find the first pair of number whose Difference is 10 

public class Array28
{
    public static void main(String[] args)
    {
        
        int[] arr = {5, 15, 20, 30, 8};
        
        int firstpair = 0;

         int firstpair1 = 0;

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < i; j++)
            {
                if(Math.abs(arr[i] - arr[j]) == 10)
                {
                    firstpair = arr[i];

                     firstpair1 = arr[j];
                     
                    System.out.println("first pair = " + firstpair + " and " + firstpair1);
                    return;
                }
            }
           
        }
       
    }
}