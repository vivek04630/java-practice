public class v2
{ 

// 2 - Function swapNumbers to Swap two variable values

    // This code doesn't work, it is written here to demonstrate that 
    // Java is using pass by value 
    static void swap(int number1, int number2)
    {
        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println(" number1 = " + number1 + " number2 = "+ number2);
    }

    // pass by ref example using the array
    static void swap_v2(int[] numbers)
    {
        int temp = numbers[0];
        numbers[0] = numbers[1];
        numbers[1] = temp;
    }



    static void invoke_swap()
    {
        int input1 = 10;
        int input2 = 20;
        System.out.println("BEFORE Input1 = " + input1 + " input2 = "+ input2);
        swap(input1, input2);
        System.out.println("AFTER Input1 = " + input1 + " input2 = "+ input2);

        int[] input3 = {10,20};
        swap_v2(input3);

        System.out.println("AFTER input3[0] = " + input3[0] + " input3[1] = "+ input3[1]);
    }
	public static void main(String[] args)
	{
		invoke_swap();
	}

}