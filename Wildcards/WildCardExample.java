package oop.Wildcards;
import java.util.*;

public class WildCardExample{
    //unbounded wildcard - only reading allowed
    public static void printAnything(List<?>list){
        System.out.println("Unbounded list");
        for(Object obj:list){
            System.out.println(obj);
        }
    }
    //upper bounded wildcard - read numbers safely
    public static void printNumbers(List<? extends Number> list){
        System.out.println("Numbers:");
        for(Number n:list){
            System.out.println(n);
        }
    }
    //lower bounded wildcard - writing integer values allowed
    public static void addIntegers(List<? super Integer>list){
        list.add(100);
        list.add(200);
        System.out.println("After adding Integers:"+list);
    }
    public static void main(String[] args) {
        List<Integer> inList = Arrays.asList(10,20,30);
        List<Number>numList=new ArrayList<>(Arrays.asList(1,5.5));
        List<Object>objList = new ArrayList<>();
        //umbounded wildcard
        printAnything(inList);
        //upper bounded wildcard
        printAnything(inList);
        //lower bounded wildcard
        addIntegers(objList);
    }
}

