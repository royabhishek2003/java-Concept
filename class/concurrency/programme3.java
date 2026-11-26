// understanding of main Thread 
public class programme3 {
    public static void main(String args[]){
        Thread t= Thread.currentThread();
        System.out.println("Thread name is : "+ t.getName());
        System.out.println("Thread id is : "+ t.threadId());
    }
}
