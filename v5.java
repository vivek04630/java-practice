import java.util.Scanner; 

public class v5
{

static void simpleInputAndGreet()
    {
        String Name;
        Scanner reader = new Scanner(System.in);

	    System.out.println("Enter your name: ");
        //String Name;

        Name = reader.nextLine();
        reader.close();
        
        System.out.println("Namaskara " + Name);
    }
	public static void main(String[] args)
	{
		simpleInputAndGreet();
	}
}