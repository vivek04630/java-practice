public class Relationaloperater
{
    //public static void main(String[] args)
    //{
      //  int result = 34;

        //if(result > 25 && result < 35)
        //{
         //   System.out.println("pass");
        //}
        //else
        //{
          //  System.out.println("fail");
        //}
    //}


     //...............................................................................................

    //using function and practicing Relational operater

    //public static int passorfaile(int result)
   // {
    //    if(result >= 35)
     //   {
      //      System.out.println("pass");
       // }
        //else
        //{
          //  System.out.println("fail");
        //}
        //return result;
    //}

    //public static void nivedita_passorfaile()
    //{
      // int result1 = passorfaile(34);

       // System.out.println(result1);
    //}

    //public static void main (String[] args)
    //{
      //  nivedita_passorfaile();
    //}

    //...........................................................................................................

    //Using oops solving to Relational operater

    //int result;

    //Relationaloperater(int result)
    //{
      //  this.result = result;
    //}

    //int passorfail()
    //{
      //  if(result >= 35)
        //{
          //  System.out.println("pass");
        //}
        //else
        //{
          //  System.out.println("fail");
        //}
        //return result;
    //}

    //public static void main(String[] args)
    //{
      //  Relationaloperater nivu = new Relationaloperater(28);

        //System.out.println( nivu.passorfail());
    //}


   //.....................................................................................................

    //using Static keyword and solve the relational operater problems

    static int passorfail(int result)
    {
        if(result >= 35)
        {
            System.out.println("pass");
        }
        else
        {
            System.out.println("fail");
        }
        return result;
    }

    public static void main (String[] args)
    {
       int result1 = Relationaloperater.passorfail(35); 
    }
}


