public class Assignmentoperater
{
    //public static void main (String[] args)
    //{
    //    int a = 10;

        //int b = a+= 5; this is another method but same output

    //     a+= 5;

    //    System.out.println(a);
    //}

 //.....................................................................................................................

    //usig functions 

    //public static int findnumber(int a)
    //{
        //a+= 15;
      //  return a;

       
    //}

    //public static void findthenumber()
    //{
      //  int b = findnumber(10);
      //   System.out.println(b);
    //}

    //public static void main(String[] args)
    //{
     //   findthenumber();
    //}



//.........................................................................................................................


    //using oops same problem

    //int a;

    //Assignmentoperater(int a)
    //{
    //    this.a = a;
    //}

    //int findnumber()
    //{
    //    a%= 10;
    //    return a;
    //}

    //public static void main (String[] args)
    //{
    //    Assignmentoperater b = new Assignmentoperater(20);

    //    System.out.println(b.findnumber());
    //}

    //using static keyword

    static int findnumber(int a)
    {
        a%= 50;

        return a;
    }

    public static void main(String[] args)
    {
        int b = Assignmentoperater.findnumber(20);

        System.out.println(b);
    }



}
