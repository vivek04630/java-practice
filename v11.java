// 11 - Function to find given string is Palindrome, function //isPalidrome returns true if string is palindrome.

public class v11
{

    static boolean isPalidrome(String input)
    {
        boolean result = true;

        int leftIndex = 0;
        int rightIndex = input.length()-1;

        while(leftIndex < rightIndex)
        {
            if (input.charAt(leftIndex) != input.charAt(rightIndex))
            {
                result = false;
                break;
            }
            leftIndex++;
            rightIndex--;
        }

        return result;
    }
    
    static void invoke_isPalidrome()
    {
        String input1 = "abba"; // abcba


        boolean result = isPalidrome(input1);

        if (result == true)
        {
            System.out.println("String is palindrome");
        }
        else
        {
            System.out.println("String is NOT palindrome");
        }
    
    }
	public static void main(String[] args)
	{
		invoke_isPalidrome();
	}
	
}