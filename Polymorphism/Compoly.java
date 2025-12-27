package oop.Polymorphism;

class Add{
    int sum(int a,int b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b+c;
    }
}
public class Compoly {
    public static void main(String[] args) {
        Add a = new Add();
        int val =a.sum(5, 8);
        int val2=a.sum(5,8,5);
        System.out.println(val);
        System.out.println(val2);
    }
}
