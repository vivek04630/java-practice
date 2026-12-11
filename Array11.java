public class Array11
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 20, 30, 20, 40};

        int appear = 0;

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < i; j++)
            {
                if(arr[i] == arr[j])
                {
                    appear = arr[i];
                    break;
                }
            }
        }
        System.out.println(appear);
    }
}