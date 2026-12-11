public class Main
{
    public static void main(String[] args)
    {
        System.out.println(X:"Namaste");

        printArguments(args);
    }

    // Function to print command line arguments 
    public static void printArguments(String[] args)
    {
        System.out.println("Number of arguments: "+ args.length);

        for (int i = 0; i< args.length; i++)
        {
            System.out.println("args[" + 1 +"]: " + args[1]);
        }
    }
}