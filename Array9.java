//find the first element greater than 50

/*public class Array9
{
    public static void main(String[] args)
    {
        int[] arr = { 20, 35, 60, 45, 75, 90};
        int first = 0;
        int second = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > 50)
            {
                first = arr[i];
                break;
            }
             else if(arr[i] > first)
            {
                second = arr[i];
                
            }
        }

        for(int j = 0; j < arr.length; j++)
        {
             if(arr[j] > first)
            {
                second = arr[j];
                break;
            }
        }
        System.out.println(second);
    }
}*/

//this is anoher method problem solving

public class Array9
{
    public static void main(String[] args)
    {
        int[] arr = { 20, 35, 60, 45, 75, 90};
        
        int count = 0;
        int second = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > 50)
            {
                count++;
            }
            if(count == 2)
            {
               
                second = arr[i];
                break;
            }
        }
        System.out.println(second);
    }
}