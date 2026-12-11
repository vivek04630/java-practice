// 8 - Function to Count vowels  getCountOfOvewel for a given string

public class v8
{

static int getCountOfOvewels(String input)
    {
        int count = 0;

        for (int index=0; index < input.length(); index++)
        {
            char character  = input.charAt(index);

            if (character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u')
                count++;
        }

        return count;
    }

    static void invoke_getCountOfVowels()
    {
        String input = "mahesh";

        int count = getCountOfOvewels(input);
        System.out.println("Number of vowels in string " + input + "   " + count);
    }

	public static void main(String[] args)
	{
		invoke_getCountOfVowels();
	}
}