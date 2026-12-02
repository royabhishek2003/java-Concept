
import java.util.*;
import java.util.concurrent.*;

class concurrency implements Callable<String>
{
    String name;

    concurrency(String n)
    {
        name = n;
    }

    public String call()
    {
        String rev = "";

        for(int i = name.length()-1; i >= 0; i--)
        {
            rev = rev + name.charAt(i);
        }

        return rev;
    }
}

class Main
{
    public static void main(String arg[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Future<String>> results = new ArrayList<>();

        for(int i = 1; i <= 5; i++)
        {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            Future<String> f = executor.submit(new concurrency(name));
            results.add(f);
        }

        for(Future<String> f : results)
        {
            System.out.println("Reversed Name: " + f.get());
        }

        executor.shutdown();
    }
}
