//Using Multiple Callable tasks

class Lpu implements Callable<Integer>
{
	int number;
	lpu(int n)
	{
		number=n;
	}
	public Integer call()
	{
		int fact=1;
		for(int i=1;i<=number;i++)
		{
			fact=fact*i;
		}
		return fact;
	}
}
class Main
{
	public static void main(String arg[]) throws Exception
	{
		ExecutorService executor=Executors.newFixedThreadPool(3);

		List<Future<Integer>> results=new ArrayList<>();
		for(int i=1;i<=5;i++)
		{
			Future<Integer> f=executor.submit(new lpu(i));
			results.add(f);
		}
		for(Future<Integer> f:results)
		{
			System.out.println("Result "+f.get());
		} 
		executor.shutdown();
	}
}