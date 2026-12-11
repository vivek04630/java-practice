//find the first number greater than the average.

public class Array15
{
    public static void main(String[] args)
    {
        int arr[] = { 10, 20, 30, 40, 50};
        
        int sum = 0;

        int firstnumber = 0;

      int average = 0;

        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];

             average = sum / arr.length;
        

        }
        for(int j = 0; j < arr.length; j++)
        {

        
         if(arr[j] > average)
        {
            firstnumber = arr[j];
           System.out.println("first number = " +  firstnumber);
            break;
        }
        }
       
    //    System.out.println("first number = " +  firstnumber);
       
    }
}