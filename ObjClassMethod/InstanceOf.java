package oop.ObjClassMethod;

class In{
    int id;
    In(int id){
        this.id=id;
    }
    @Override
    public boolean equals(Object obj){
        if(this==obj)//check for same reference
          return true;
        if(obj==null)//check for null
          return false;
        if(!(obj instanceof In))//check if obj is In class
          return false;
        In i = (In)obj;//safe to cast
        return this.id==i.id;
    }
}
public class InstanceOf {
    public static void main(String[] args) {
        In in1=new In(10);
        In in2=new In(10);
        System.out.println(in1.equals(in2));
    }
}

/*
 * why do we use instanceof inside equals()?
 * Because equals(Object obj)receives an argument o type Object.We must check whether the incoming object is actually a Student before we cast it.
 * if we don't check,a ClassCastException can happen.
 */