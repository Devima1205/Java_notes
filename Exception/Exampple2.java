public class Exampple2 {
    public static void main(String[] args) {
        System.out.println("Program started");
        try{
            int arr[] = {1,2,3};
            System.out.println(arr[5]);//causes ArrayIndexOutOfException
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Error");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index error");
        }
        finally{
            System.out.println("Finally block executed");
        }
        System.out.println("Program ended");
    }
}
