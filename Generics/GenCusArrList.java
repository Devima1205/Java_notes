package oop.Generics;
class CustomArrayList<T>{
    private Object[] data;
    private int size = 0;
    public CustomArrayList(){
        data = new Object[10];//default capacity
    }
    //Add element
    public void add(T value){
        if(size==data.length){
            resize();
        }
        data[size++] = value;
    }
    //Get element
    @SuppressWarnings("unchecked")
    public T get(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Invalid index");
        }
        return (T) data[index];
    }
    //size
    public int size(){
        return size;
    }
    //Resize when full
    private void resize(){
        Object[] newData = new Object[data.length+2];
        for(int i=0;i<data.length;i++){
            newData[i] = data[i];
        }
        data = newData;
    }
    //Remove element
    @SuppressWarnings("unchecked")
    public T remove(int index){
        if(index<0 || index>=size){
            throw new IndexOutOfBoundsException("Invalid index");
        }
        T removed = (T) data[index];
        for(int i = index;i<size-1;i++){
            data[i] = data[i+1];
        }
        data[size -1] = null;
        size--;
        return removed;
    }

}
public class GenCusArrList {
    public static void main(String[] args) {
        CustomArrayList<Integer> list = new CustomArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list.get(0));//10
        System.out.println(list.get(1));//20
        System.out.println("size:"+list.size());
        list.remove(1);
        System.out.println("After remove:"+list.get(1));
        System.out.println("Size:"+list.size());
    }
}
