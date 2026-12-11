/*public class String10
{
    public static void main(String[] args)
    {
      /  String str1 = "listen"; 
        String str2 = "silent";

        int count = 0;

        if(str1.length() != str2.length())
        {
           System.out.println("not anagram");
        }


        else
        {
        for(int i = 0; i < str1.length(); i++)
        {
            for(int j = 0; j < str2.length(); j++)
            {
                if(str1.charAt(i) == str2.charAt(j))
                {
                  count++;
                  break;  
                }
            
                
            }

            
        }
               if( count == str1.length())
                {
                    System.out.println("anagram");
                }
                else
                {
                    System.out.println("not anagram");
                }
        }
    }
}*/

//another method solving

public class String10 {

    public static void main(String[] args) {

        String str1 = "listen";
        String str2 = "silent";

        int count = 0;

        for (int i = 0; i < str1.length(); i++) {

            int count1 = 0;
            int count2 = 0;

            for (int j = 0; j < str1.length(); j++) {

                if (str1.charAt(i) == str1.charAt(j)) {
                    count1++;
                }
            }

            for (int j = 0; j < str2.length(); j++) {

                if (str1.charAt(i) == str2.charAt(j)) {
                    count2++;
                }
            }

            if (count1 == count2) {
                count++;
            }
        }

        if (count == str1.length()) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not anagram");
        }
    }
}