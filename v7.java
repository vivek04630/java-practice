 // 7 Function to getStrlength to get string length

public class v7
{
    static int getStringLength(String input)
    {
        int length = 0;

        for (char c : input.toCharArray()) {
            length++;
        }

        return length;
    }

    static void invoke_stringlength()
    {
        String input = "ab";
        int result = getStringLength(input);

        System.out.println("Length of the string is " + result);
    }

	public static void main(String[] args)
	{
		invoke_stringlength();
	}
}
