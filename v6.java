public class v6
{


// Function to Print ASCII  values of string input

    static void printASCII(String input)
    {
        char character;

        for (int index=0; index < input.length(); index++)
        {
            character = input.charAt(index);//charAt it converts the char value to index value
            int asciiValue = character;//it works like it converts the character to integer value and it's automatically convert the char to integer in java

            System.out.println("Asccii value of the char  " + character + "  " +  asciiValue);
        }
    }

   // static void invoke_printAscii()
   // {
   //     printASCII("abc");
   // }

	public static void main(String[] args)
	{
		printASCII("abc");
	}
}
