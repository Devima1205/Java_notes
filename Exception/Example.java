public class Example{
    public static void main(String[] args) {
        System.out.println("Program started");
        try{
            int a =10/0;//This line causes ArithmeticException
            System.out.println("Result:"+a);
        }
        catch(ArithmeticException e){
            //System.out.println("cannot divide by zero");
            //e.getMessage();//shows error message
            //e.printStackTrac();//shows full error details
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Finally block executed");
        }
        System.out.println("Program ended");

    }
}
/*
 * ArithemeticException - type of exception
 * e - object that hold error details
 */