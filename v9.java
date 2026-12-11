public class v9
{

static String reveseString(String input)
    {
        StringBuilder output = new StringBuilder();

        for (int index = input.length()-1 ; index >= 0; index--)
        {
            output.append(input.charAt(index));
        }

        return output.toString();
    }

    static String reveseStringV2(String input)
    {
        char[] inputArray = input.toCharArray();
        
        int leftIndex = 0;
        int rightIndex = input.length()-1;
        
        while(leftIndex < rightIndex)
        {
            char temp = inputArray[leftIndex];
            inputArray[leftIndex] = inputArray[rightIndex];
            inputArray[rightIndex] = temp;

            leftIndex++;
            rightIndex--;
        }

        String output = new String(inputArray);
        System.out.println(output);

        return output;
    }

    static void invoke_reverseString()
    {
        String input1 = "abcd";

        //String output1 = reveseString(input1);

        String output1 = reveseStringV2(input1);

        System.out.println("Input " + input1 + " Output " + output1);
    }

	public static void main(String[] args)
	{
		invoke_reverseString();
	}
}

//main()
// |
//|
//v
//input1 = "abcd"
//|
//|
// v
//reveseStringV2(input1)
//|
//|
//v
//input = "abcd"
//|
//|
// v
//Reverse characters
// |
// |
// v
//return "dcba"
// |
// |
// v
//output1 = "dcba"


//(For any string or array:)

//(Number of elements = length
//Last index = length - 1
//First index = 0)
