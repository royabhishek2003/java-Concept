
import java.util.concurrent.*;

class X implements Callable<Integer> {

    public Integer call() {
        int a = 10;
        int b = 20;
        return a + b;
    }
}

class Main {
    public static void main(String args[]) throws Exception {

        X obj = new X();

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(obj);

        Integer result = future.get();

        System.out.println("Sum: " + result);

        executor.shutdown();
    }
}
