class programme2
{
    static void task1()
    {
        for(int i = 1; i <= 50; i++)
        {
            System.out.println(i);
        }
    }

    static void task2()
    {
        for(char ch = 'a'; ch <= 'z'; ch++)
        {
            System.out.println(ch);
        }
    }

    public static void main(String args[])
    {
        Thread t1 = new Thread(() -> task1());
        // using lamda expression because Thread class is a functional interface (having only one abstract method -> Run )
        Thread t2 = new Thread(() -> task2());

        t1.start();
        t2.start();
    }
}