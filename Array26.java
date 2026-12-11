//find the first pair of numbers whosse sum is 30

public class Array26
{
    public static void main(String[] args)
    {
        int[] arr = { 10, 15, 7, 20, 5, 25};

        int firstpair = 0;
        int firstpair1 = 0;

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr.length; j++)
            {
                if(arr[i] + arr[j] == 30)
                {
                  firstpair = arr[i];   

                   firstpair1 = arr[j];

                   System.out.println("first pair of  numbers is = " + firstpair + " and " + firstpair1);
                   return;

                }
            }
        }
    }
}