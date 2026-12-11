public class String7
{
    public static void main(String[] args)
    {
       /* String str = "programming";
        
        

        for(int i = 0; i < str.length(); i++)
        {
            for(int j = i + 1; j < str.length(); j++)
            {
                if(str.charAt(i) == str.charAt(j))
                {
                  
                  System.out.println( "First repeated character = " + str.charAt(i));
                  
                  return;

                  
                }
               
                
            }
        }*/

       //same problem but solving another method using boolean data type 

       String str = "programing";

       boolean found = false;

       for(int i = 0; i < str.length(); i++)
       {
        for(int j = i + 1; j < str.length(); j++)
        {
            if(str.charAt(i) == str.charAt(j))
            {
                System.out.println("First repeated character = " + str.charAt(i));
                found = true;
                break;
            }
        }
        if(found)
        {
            break;
        }
       }
        
    }
}