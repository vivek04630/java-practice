public class Array12
{
    public static void main(String[] args)
    {
        int[] arr = { 5, 10, 15, 10, 20, 5};

        int firstduplicate = 0;

       

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < i; j++)
            {
                if(arr[i] == arr[j])
                {
                    firstduplicate = arr[i];
                     
                    
                     System.out.println(firstduplicate);
                     return;
                    
                }
            }
          
        }
       
    }
}