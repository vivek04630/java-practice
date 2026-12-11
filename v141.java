// 14 - Function to merge two arrays and return combined output in first array.

public class v141
{

    // Assume that master array has memory allocated to have all elements from data 
    static void mergeArrays(int[] masterArray, int[] data)
    {
        int countData = data.length;

        int startIndex =  masterArray.length - countData ; 

        for (int dataIndex =0 ; startIndex < masterArray.length ; startIndex++, dataIndex++)
        {
            masterArray[startIndex] = data[dataIndex];
        }
    }

    static void printArray(int[] numbers)
    {
        for (int index=0; index < numbers.length; index++)
        {
            System.out.println(numbers[index]);
        }
    }

    static void invoke_mergeArrays()
    {
        int[] masterArray = { 1,2,3,0,0,0,0,0};
        //int[] masterArray = { 1,2,3};
        int[] data = {5,9,20,24,30};

        mergeArrays(masterArray, data);

        printArray(masterArray);
    }

	public static void main(String[] args)
	{
		invoke_mergeArrays();
	}

}