// 16 - Function to print unique elements in an integer array   //printUniqueElements.

public class v16
{

    static void printUniqueElements(int[] numbers)
    {
        for (int readIndex=0 ; readIndex < numbers.length; readIndex++)
        {
            boolean isDuplicate = false;
            
            // Check if the number has any duplicates in the array
            for (int compareIndex=0; compareIndex< numbers.length; compareIndex++)
            {
                if (readIndex == compareIndex)
                    continue;

                if (numbers[readIndex] == numbers[compareIndex])
                {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate)
                System.out.println(numbers[readIndex]);
        }
    }

    static void invoke_printUniqueElements()
    {
        int[] intput1 = {6,1,2,3,4,2,6,4};
        printUniqueElements(intput1);
    }

	public static void main(String[] args)
	{
		invoke_printUniqueElements();
	}
}