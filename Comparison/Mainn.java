package oop.Comparison;
import java.util.*;
class Stu implements Comparable<Stu>{
    int id;
    String name;
    int marks;
    Stu(int id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    //equals() - content comparison
    @Override
    public boolean equals(Object obj){
        Stu s = (Stu)obj;
        return this.id == s.id && this.name.equals(s.name);
    }
    //comparteTo() - sorting by marks
    @Override
    public int compareTo(Stu s){
        return this.marks - s.marks;
    }
    void display(){
        System.out.println(id+" "+name+" "+marks);
    }
}
public class Mainn{
    public static void main(String[] args) {
        Stu s1 = new Stu(1,"Devi", 85);
        Stu s2 = new Stu(1, "Devi", 85);
        Stu s3 = new Stu(2,"Anu",90);
        //Reference comparison
        System.out.println("==operator");
        System.out.println(s1 == s2);
        //content comparison
        System.out.println("\nequals() method:");
        System.out.println(s1.equals(2));
        //compareTo() method
        System.out.println("\ncompareTo() method:");
        System.out.println(s1.equals(s3));
        //comparator (sorting by name)
        List<Stu> list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        Comparator<Stu> nameComparator = (a,b) -> a.name.compareTo(b.name);
        Collections.sort(list,nameComparator);
        System.out.println("\nSorted by Name:");
        for(Stu s:list){
            s.display();
        }
        }
}