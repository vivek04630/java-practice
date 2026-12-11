
//count positive and negative numbers
public class Array4
{
    public static void main(String[] args)
    {
        int[] arr = { 10, -5, 8, -2, 0, 7, -3};

      //  int positive = 0;

       // int negative = 0;

        int count1 = 0;

        int count2 = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > 0)
            {
                count1++;
                
            }
            else if(arr[i] < 0)
            {
                count2++;
                

            }
        }
        System.out.println("positive count number = " + count1);
        System.out.println("negative count number = " + count2);

    }
}