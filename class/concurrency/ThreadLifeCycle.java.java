// class ThreadLifeCycle extends Thread {
//     public void run(){
//         try{
//             System.out.println("Thread is running.. ");
//             Thread.sleep(2000);
//             System.out.println("Thread completed");
//         }catch(Exception e){
//             System.out.println(e.getMessage());
//         }
        
//     }
// }
// class Main{
//     public static void main(String args[]){
//         try {
//             ThreadLifeCycle t = new ThreadLifeCycle();
//             System.out.println(t.getState()); // NEW
//             t.start();
//             System.out.println(t.getState()); // RUNNABLE
//             Thread.sleep(1000);
//             System.out.println(t.getState());  
//             t.join();
//             System.out.println(t.getState());
//         } catch (InterruptedException e) {
//             System.out.println(e.getMessage());
//         }
        
//     }
// }




//Runnable represents a task that doesnot return a result 
// public interface Runnable
// {
// 	public void run();       //start()
// } 
// //Callable reprsents a task that can return a result 
// public interface Callable<V> 
// {
// 	V call() throws Exception;    //get()
// }



