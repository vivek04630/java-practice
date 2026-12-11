public class inanddecrement
{
    public static void main(String[] args)
    {
        int a = 6;

        int b = 9;

        //a++; //or it is increment value but value is 6 then increase the value is 7 a= 6+1 a = 7;

        //++a;  // it is increment value but first value increase then finaly value is first increase value is 7, a = 7 the finally  value is 7.

        //b--; //or it is decrement value but value is 9 then decrease the value is 8, b = 9 -1, b = 8; 

        //--b; //it is decrement the value but value decrease then finaly value is first decrease value is 8, b = 8, the finally value is 8. 

       // System.out.println(a);
       // System.out.println(b);

      
      //using increment ++ operater

      if(a++ > 6 && ++a < 10)
      {
           System.out.println("true");
      }
      else
      {
        System.out.println("false");
      }

      //using decrement --operater

      //if(a-- > 6 && --a < 10)
     // {
       //    System.out.println("true");
      //}
      //else
      //{
       // System.out.println("false");
      //}
    }
}