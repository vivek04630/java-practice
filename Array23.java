//find the first number that appears exactly twice

public class Array23
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 20, 30, 20, 40, 10, 50};

        int firstappear = 0;

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < i; j++)
            {
                if(arr[i] == arr[j])
                {
                    firstappear = arr[i];
                     System.out.println(firstappear);
                    return;
                }
            }
        }
        
    }
}