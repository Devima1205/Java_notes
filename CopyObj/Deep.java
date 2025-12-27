class Address{
    String city;
    Address(String city){
        this.city=city;
    }
}
class Student{
    int id;
    Address add;
    Student(int id,Address add){
        this.id=id;
        this.add=add;
    }
}
public class Deep {
    public static void main(String[] args){
       Address ad = new Address("chennai");
       Student s1 = new Student(1,ad);
       Student s2 = new Student(0, ad);
    }
}
