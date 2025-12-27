package oop.Lamda;
interface Add{
    int sum(int a,int b);
}
public class LamdaExample{
    public static void main(String[] args){
         //lamda expression
         Add add = (a,b) -> a+b;
         //calling the method
         System.out.println("sum="+add.sum(10,20));
    }
}