// 10) Function to get sum of all elements in the integer array getSum

public class v10
{

    static int getSum(int[] numbers)
    {
        int sum = 0 ;

        for (int index =0; index < numbers.length; index++)
        {
            sum = sum + numbers[index];
        }
        return sum;
    }

    static void invoke_getSumArray()
    {
        int[] input1 = {1,2,3};

        int sumOfElements = getSum(input1);

        System.out.println("Sum of elements = " + sumOfElements);

    }
	public static void main(String[] args)
	{
		invoke_getSumArray();
	}
}