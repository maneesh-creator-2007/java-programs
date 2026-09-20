class Add
{
    void sum(int a, float b)
    {
        System.out.println("Sum of 2 numbers: " + (a + b));
    }

    void sum(float a, int b)
    {
        System.out.println("Sum of 2 numbers: " + (a + b));
    }
}

class sum
{
    public static void main(String[] args)
    {
        Add a = new Add();

        a.sum(45, 8.6f);
        a.sum(3.56f, 47);
    }
}