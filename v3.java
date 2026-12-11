public class v3
{

static boolean isEven(int number)
    {
        if (number % 2 == 0)
        {
            System.out.println( number + " Number is even");
            return true;
        }
        else
        {
            System.out.println(number + " Number is odd");
            return false;
        }
    }

    static void invoke_isEven()
    {
        isEven(10);
        isEven(11);
        System.out.println(isEven(10));
	System.out.println(isEven(11));
    }
    public static void main(String[] args)
	{
		invoke_isEven();
	}
}