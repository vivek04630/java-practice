import java.util.Scanner; 

public class v1 {

    // 1 - Function getSum to get Sum of numbers
    static int getSum(int number1, int number2)
    {
        int sum = number1 + number2;
        return sum;
	System.out.println("Sum of two numbers is = " + sum);

    }

    static void invoke_getSum()
    {
        int result = getSum(10, 20);
        System.out.println("Sum of two numbers is = " + result);
    }
    
	public static void main(String[] args)
{
	invoke_getSum();
}

}