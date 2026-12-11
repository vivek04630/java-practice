public class v4
{ 

// 4 - Function isNumber to return true if it is a digit

    static boolean isNumber(String input)
    {
        boolean result = true;

        for (int index=0; index < input.length(); index++)
        {
            char character = input.charAt(index);
            if (character < '0' || character > '9')
            {
                result = false;
                break;
            }
        }
        return result;
    }

    static void invoke_inNumber()
    {
        boolean result = isNumber("12");
        if (result)
            System.out.println("It is a proper number");
        else
            System.out.println("It is a invalid number");
    }
	public static void main(String[] args)
{
	invoke_inNumber();
}

}
