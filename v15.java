// 15 - Function get second largest element in an integer array  getSecondLargest

public class v15
{

    static int getSecondLargest(int[] numbers)
    {
        if (numbers.length == 0)
            return -1;
        
        int largest = numbers[0];
        int secondLargest = numbers[0];

        for( int index=1; index < numbers.length; index++)
        {
            if (numbers[index] > largest)
            {
                secondLargest = largest;
                largest = numbers[index];
            }
            else if (numbers[index] > secondLargest)
            {
                secondLargest = numbers[index];
            }
        }

        return secondLargest;
    }

    static void invoke_getSecondLargest()
    {
        int[] input1 = {1,2,7,8,5,6};
        //int[] input1 = {5,1};
        //int[] input1 = {1};

        int result = getSecondLargest(input1);

        System.out.print("Second largest element is " + result);
    }

	public static void main(String[] args)
	{
		invoke_getSecondLargest();
	}
}