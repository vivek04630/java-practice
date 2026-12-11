//find the missing number

public class Array13
{
    public static void main(String[] args)
    {
        int[] arr = { 1, 2, 3, 4, 5, 7};

        int missingnumber = 1;

         
        

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = i + 1; j < arr.length; j++)
            {
                if(arr[i] < arr[j]  && arr[i] + 1 != arr[j])
                {
                   missingnumber = arr[j] - 1;

                    
                }
            }
           
        }
        
        
          System.out.println(missingnumber);
        
        
    }
}