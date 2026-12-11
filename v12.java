// 12 - Function to print max and min value from an integer array ,  //printMaxMin.

public class v12
{

    static void printMaxMin(int[] numbers)
    {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int index=0; index < numbers.length; index++)
        {
            if (numbers[index] > max)
                max = numbers[index];

            if (numbers[index] < min)
                min = numbers[index];
                
        }
        System.out.println("Max value = " + max + " Min value = " + min);
    }

    static void printMaxMinV2(int[] numbers)
    {
        if (numbers.length == 0)
            return;
        
        int max = numbers[0] ;
        int min = numbers[0];

        for (int index=1; index < numbers.length; index++)
        {
            if (numbers[index] > max)
                max = numbers[index];

            if (numbers[index] < min)
                min = numbers[index];
                
        }
        System.out.println("Max value = " + max + " Min value = " + min);
    }

    static void invoke_printMaxMin()
    {
        //int[] input1 = {5,2,-3,4,5,-6,999};

        //int[] input1 = {-1,-2,-3};
        int[] input1 = {-1};

        printMaxMin(input1);
    }
	public static void main(String[] args)
	{
		invoke_printMaxMin();
	}
	
}