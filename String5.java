public class String5
{
    public static void main(String[] args)
    {
       /* String str = "madam";
        boolean palindrome = true;

        for(int i = 0; i < str.length() / 2; i++ )
        {
            int j = str.length() - 1 - i;   
            
                if(str.charAt(i) != str.charAt(j))
                {
                    palindrome = false;
                    break;
                }
               
        }
        if(palindrome)
        {
            System.out.println("String is palindrome");
        }
        else
        {
            System.out.println("String is not palindrome");
        }*/

       //same problem but another mathod solving this question

       String str = "madam";
       String rev ="";

       for(int i = str.length()-1; i >= 0; i--)
       {
        rev = rev + str.charAt(i);

       }
       
       if(str.equals(rev))
       {
        System.out.println("String is palindrome");
       }
       else
       {
        System.out.println("String is not palindrome");
       }
    }
}