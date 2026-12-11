//find the first number that appers more than twice

public class Array21
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 20, 30, 20, 20, 40, 10, 10, 30, 60, 30};
         
         int appear = 0;

         int maxcount = 0;        

         for(int i = 0; i < arr.length; i++)
         {
             int count = 0;

            for(int j = 0; j < i; j++)
            {
                if(arr[i] == arr[j])
                {
                    count++;
                }
            }
            if(count >= 2)
            {
                
                appear = arr[i];
                System.out.println(appear);
                return;
            }
         }
        
    }
}