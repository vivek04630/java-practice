public class v22
{
    public static void main(String[] args)
    {
        int[] arr = { 3, 4, 5, 4, 4, 6};

        int same = 0;

        int times = 0;

        for(int i = 0; i < arr.length; i++)
        {
            int repeated = 0;
            for(int j = 0; j < arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    repeated++;
                    times = times + 1;
                }
            }
            if(repeated > 1)
            {
                System.out.println(arr[i]);
            }
            same = repeated;

            
        }
        System.out.println("how many numbers are same =" + same);

        System.out.println("appears =" + times);

    }
}