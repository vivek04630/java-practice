public class String9
{
    public static void main(String[] args)
    {
        String str = "banana";

        int maxcount = 0;
        
        char maxchar = '\0';

        for(int i = 0; i < str.length(); i++)
        {
            int count = 0;

            for(int j = 0; j < str.length(); j++)
            {
                if(str.charAt(i) == str.charAt(j))
                {
                    
                    count++;
                    
                }
            }
        
        if(count > maxcount)
        {
            maxcount = count;
            
            maxchar = str.charAt(i);
        }
        System.out.println(str.charAt(i) + " " + count + " times ");
        
        }
        
    }
}