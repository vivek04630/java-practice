public class v26
{
    

    //this is normal method get the total sum

       // int num1 = 65;
        //int num2 = 75;

        //int sum = num1 * num2;

        //System.out.println(sum);


 //...........................................................
        //using to function get the total sum 

         // static int sumnumber(int number1, int number2)
         // {
         //   int sum = number1 + number2;

         //   return sum;
         // }

         //static void invoke_sumnumber()
         //{
        

         //int answer1 = sumnumber(23, 45);

         //System.out.println(answer1);
         //}

         //public static void main(String[] args)
         //{
         //     invoke_sumnumber();
         //}

         //...................................................................
    
       //using oops and get the total sum

     //int number1;
     //int number2;

     //v26(int number1, int number2)
     //{
       // this.number1 = number1;
        //this.number2 = number2;
     //}
    
       
       

       // int getsumnumber()
       //{
        // return  number1 + number2;
        
       //}

        
       
       //public static void main(String[] args)
       //{

         //  v26 sum1 = new v26(25, 65);

        //System.out.println(sum1.getsumnumber());
       //}

       //.........................................................................

       //this is using another method get the sum
       //and using static keyword no constructer and object needed 

//class v26 {

    static int getsumnumber(int number1, int number2) {
        int sum = number1 + number2;
        return sum;
    }

    public static void main(String[] args) {

        int result = v26.getsumnumber(25, 65);

        System.out.println(result);
    }
//}

    
}