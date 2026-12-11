public class Array6
{
    public static void main(String[] args)
    {
        int[] arr = {10, 25, 5, 40, 15};

        int smallest = arr[0];
        int secondsmallest = 0;

        

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < smallest)
            {
                secondsmallest = smallest;
                smallest = arr[i];
            }
            else if(arr[i] <  secondsmallest && arr[i] != smallest)
            {
                secondsmallest = arr[i];
            }
            
        }
        System.out.println(secondsmallest);

          
        
    }
}