package oop.Lambda;
public class LamdaThread {
    public static void main(String[] args) {
        Runnable r = () -> {
            System.out.println("Thread is running using lamda");
        };
        Thread t = new Thread(r);
        t.start();
    }
}

/*
 * Runnable is a functional interface
 * it hase only one abstract method:
 * public interface Runnable{
 *    void run();
 * }
 * what does start() do?
 * t.start();
 * A new thread is created
 * JVM calls the run() method
 * That run() comes from the Runnable we passed
 * so internally it is like:
 * r.run();
 * 
 * Final flow:
 * Runnable(interface)
 *      |
 * Lamda implements run()
 *      |
 * Thread object created
 *      |
 * start() called
 *      |
 * run() executed in new thread
 * 
 * if we call direclty t.run() - no new thread,runs lie a normal method,Executes in main thread.
 * correct way: t.start() - creates a new thread,Executes run() in parallel
 */