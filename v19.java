public class v19 
{
    public static void main(String[] args)
    {

    int[] arr = {3, 7, 3, 9, 2, 7, 3};

    int appears = 3;
    int times = 0;

     for(int  i = 0; i < arr.length; i++)
     {
        if(arr[i] == appears)
        {

        times++;
        }
     }

     System.out.println(" 3 apperas times = " + times + " times ");
    }
}