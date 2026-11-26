class A implements Runnable
{
    public void run()
    {
        for(int i = 1; i <= 50; i++)
        {
            System.out.println(i);
        }
    }
}

class B implements Runnable
{
    public void run()
    {
        for(char ch = 'a'; ch <= 'z'; ch++)
        {
            System.out.println(ch);
        }
    }
}

class programme1
{
    public static void main(String args[])
    {
        A obj1 = new A();
        B obj2 = new B();

        // Constructor of Thread -> Thread(Runnable r)

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}