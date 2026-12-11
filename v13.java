 // 13 - Function to search in an sorted integer array.

public class v13
{
    static boolean binarySearch(int[] numbers, int key)
    {
        boolean isFound = false;

        int leftIndex = 0;
        int rightIndex = numbers.length - 1;
        int midIndex = (rightIndex - leftIndex) / 2;
        
        while (leftIndex <= rightIndex)
        {
            if (key == numbers[midIndex])
            {
                isFound = true;
                break;
            }
            else if (key > numbers[midIndex])
            {
                leftIndex = midIndex+1;
            }
            else if (key < numbers[midIndex])
            {
                rightIndex = midIndex - 1;
            }

            midIndex = leftIndex + (rightIndex - leftIndex)/2; 
        }

        return isFound;
    }

    static void invoke_binarySearch()
    {
        int[] input1 = { 1,2,3,4,5,6,7,8,9,10};
        int key = 10;

        boolean result = binarySearch(input1, key);

        if (result)
        {
            System.out.println("number is found");
        }
        else
        {
            System.out.println("number is NOT found");
        }

    }

	public static void main(String[] args)
	{
		invoke_binarySearch();
	}
}